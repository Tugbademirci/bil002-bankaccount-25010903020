package tr.edu.sakarya.bil002.bdd;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.springframework.beans.factory.annotation.Autowired;

import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.service.AccountService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class HesapAcmaAdimlari {

    @Autowired
    private AccountService accountService;

    private Account olusturulanHesap;
    private RuntimeException hata;
    private int oncekiHesapSayisi;

    @Given("yeni hesap basvurusu hazir")
    public void yeniHesapBasvurusuHazir() {
        olusturulanHesap = null;
        hata = null;
        oncekiHesapSayisi = accountService.getAllAccounts().size();
    }

    @When("{string} adina {string} türünde {int} TL ile hesap açilmak istenir")
    public void hesapAcilmakIstenir(String sahip, String tur, int bakiye) {
        try {
            olusturulanHesap = accountService.createAccount(
                    sahip, tur, (double) bakiye);
        } catch (RuntimeException e) {
            hata = e;
        }
    }

    @Then("yeni hesap {string} türünde ACTIVE durumda olmalidir")
    public void yeniHesapAktifOlmali(String tur) {
        assertNull(hata);
        assertNotNull(olusturulanHesap);

        Account hesap = accountService.getAccount(
                olusturulanHesap.getAccountNumber());

        assertEquals(tur, hesap.getAccountType());
        assertEquals("ACTIVE", hesap.getStatus().toString());
    }

    @Then("yeni hesabin bakiyesi {int} TL olmalidir")
    public void yeniHesabinBakiyesiOlmali(int bakiye) {
        Account hesap = accountService.getAccount(
                olusturulanHesap.getAccountNumber());

        assertEquals((double) bakiye, hesap.getBalance(), 0.001);
    }

    @Then("yeni hesabin islem geçmisi bos olmalidir")
    public void yeniHesabinIslemGecmisiBosOlmali() {
        assertTrue(accountService.getTransactionHistory(
                olusturulanHesap.getAccountNumber()).isEmpty());
    }

    @Then("hesap açma basvurusu reddedilmelidir")
    public void hesapAcmaBasvurusuReddedilmeli() {
        assertInstanceOf(IllegalArgumentException.class, hata);
        assertNull(olusturulanHesap);
    }

    @Then("yeni bir banka hesabi olusturulmamali")
    public void yeniBankaHesabiOlusturulmamali() {
        assertEquals(oncekiHesapSayisi,
                accountService.getAllAccounts().size());
    }
}