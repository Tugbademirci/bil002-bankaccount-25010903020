package tr.edu.sakarya.bil002.bdd;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.springframework.beans.factory.annotation.Autowired;

import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.model.TransactionType;
import tr.edu.sakarya.bil002.model.TransactionStatus;
import tr.edu.sakarya.bil002.service.AccountService;

import tr.edu.sakarya.bil002.exception.InsufficientBalanceException;
import tr.edu.sakarya.bil002.exception.LimitExceededException;
import tr.edu.sakarya.bil002.exception.InvalidAccountStateException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class ParaCekmeAdimlari {

    @Autowired
    private AccountService accountService;

    private Account hesap;
    private Account sonuc;
    private RuntimeException hata;

    @Given("para çekmek için {string} türünde {int} TL bakiyeli aktif hesap mevcut")
    public void aktifHesapMevcut(String tur, int bakiye) {
        hesap = accountService.createAccount(
                "Deniz Kaya", tur, (double) bakiye);

        sonuc = null;
        hata = null;
    }

    @Given("para çekmek için {int} TL bakiyeli dondurulmus hesap mevcut")
    public void dondurulmusHesapMevcut(int bakiye) {
        hesap = accountService.createAccount(
                "Selin Demir", "STANDARD", (double) bakiye);

        accountService.freezeAccount(hesap.getAccountNumber());

        sonuc = null;
        hata = null;
    }

    @When("hesaptan {int} TL çekilmek istenir")
    public void hesaptanParaCekilmekIstenir(int tutar) {
        try {
            sonuc = accountService.withdraw(
                    hesap.getAccountNumber(), (double) tutar);
        } catch (RuntimeException e) {
            hata = e;
        }
    }

    @Then("para çekme islemi basarili olmalidir")
    public void paraCekmeBasariliOlmali() {
        assertNull(hata, "Para çekme islemi reddedilmemeliydi.");
        assertNotNull(sonuc);
    }

    @Then("çekim sonrasinda hesap bakiyesi {int} TL olmalidir")
    public void cekimSonrasiBakiyeOlmali(int bakiye) {
        Account guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals((double) bakiye,
                guncelHesap.getBalance(), 0.001);
    }

    @Then("{int} TL tutarinda basarili çekim kaydi bulunmalidir")
    public void basariliCekimKaydiBulunmali(int tutar) {
        var gecmis = accountService.getTransactionHistory(
                hesap.getAccountNumber());

        assertEquals(1, gecmis.size());

        var islem = gecmis.get(0);

        assertEquals(TransactionType.WITHDRAWAL,
                islem.getType());

        assertEquals(TransactionStatus.SUCCESS,
                islem.getStatus());

        assertEquals((double) tutar,
                islem.getAmount(), 0.001);
    }

    @Then("para çekme islemi {string} nedeniyle reddedilmelidir")
    public void paraCekmeReddedilmeli(String neden) {
        switch (neden) {
            case "geçersiz tutar":
                assertInstanceOf(IllegalArgumentException.class, hata);
                break;

            case "yetersiz bakiye":
                assertInstanceOf(InsufficientBalanceException.class, hata);
                break;

            case "limit asimi":
                assertInstanceOf(LimitExceededException.class, hata);
                break;

            case "geçersiz hesap durumu":
                assertInstanceOf(InvalidAccountStateException.class, hata);
                break;

            default:
                throw new AssertionError("Bilinmeyen ret nedeni: " + neden);
        }

        assertNull(sonuc);
    }
}