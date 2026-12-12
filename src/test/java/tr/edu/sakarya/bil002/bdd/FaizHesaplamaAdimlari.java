package tr.edu.sakarya.bil002.bdd;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.springframework.beans.factory.annotation.Autowired;

import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.model.Transaction;
import tr.edu.sakarya.bil002.model.TransactionType;
import tr.edu.sakarya.bil002.model.TransactionStatus;
import tr.edu.sakarya.bil002.service.AccountService;
import tr.edu.sakarya.bil002.exception.InvalidAccountStateException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class FaizHesaplamaAdimlari {

    @Autowired
    private AccountService accountService;

    private String hesapNo;
    private String ilkDurum;
    private double ilkBakiye;
    private int ilkIslemSayisi;

    private RuntimeException hata;

    @Given("faiz testi için {string} türünde {double} TL bakiyeli {string} hesap mevcut")
    public void faizTestiHesabiMevcut(
            String tur, double bakiye, String durum) {

        Account hesap = accountService.createAccount(
                "Faiz Testi Musterisi",
                tur,
                bakiye);

        hesapNo = hesap.getAccountNumber();

        switch (durum) {
            case "ACTIVE":
                break;

            case "FROZEN":
                accountService.freezeAccount(hesapNo);
                break;

            case "CLOSED":
                accountService.closeAccount(hesapNo);
                break;

            default:
                throw new AssertionError(
                        "Bilinmeyen hesap durumu: " + durum);
        }

        Account guncelHesap =
                accountService.getAccount(hesapNo);

        assertEquals(
                durum,
                guncelHesap.getStatus().toString());

        assertEquals(
                bakiye,
                guncelHesap.getBalance(),
                0.001);

        ilkDurum = durum;
        ilkBakiye = bakiye;

        ilkIslemSayisi = accountService
                .getTransactionHistory(hesapNo).size();

        hata = null;
    }

    @When("hesaba aylik faiz uygulanmak istenir")
    public void aylikFaizUygulanir() {

        try {
            accountService.calculateInterest(hesapNo);

        } catch (RuntimeException e) {
            hata = e;
        }
    }

    @Then("faiz islemi basarili olmalidir")
    public void faizIslemiBasariliOlmali() {

        assertNull(
                hata,
                "Faiz islemi reddedilmemeliydi.");
    }

    @Then("faiz sonrasi hesap bakiyesi {double} TL olmalidir")
    public void faizSonrasiBakiyeDogrulanir(
            double beklenenBakiye) {

        Account guncelHesap =
                accountService.getAccount(hesapNo);

        assertEquals(
                beklenenBakiye,
                guncelHesap.getBalance(),
                0.001);
    }

    @Then("{double} TL tutarinda basarili faiz kaydi olusturulmalidir")
    public void faizKaydiDogrulanir(double beklenenFaiz) {

        List<Transaction> gecmis =
                accountService.getTransactionHistory(hesapNo);

        assertEquals(
                ilkIslemSayisi + 1,
                gecmis.size());

        Transaction sonIslem = gecmis.get(0);

        assertAll(
                () -> assertEquals(
                        TransactionType.INTEREST,
                        sonIslem.getType()),

                () -> assertEquals(
                        TransactionStatus.SUCCESS,
                        sonIslem.getStatus()),

                () -> assertEquals(
                        beklenenFaiz,
                        sonIslem.getAmount(),
                        0.001)
        );
    }

    @Then("faiz sonrasi hesap durumu degismemelidir")
    public void faizSonrasiDurumDegismemeli() {

        Account guncelHesap =
                accountService.getAccount(hesapNo);

        assertEquals(
                ilkDurum,
                guncelHesap.getStatus().toString());
    }

    @Then("faiz islemi reddedilmeli ve hesap bilgileri korunmalidir")
    public void faizIslemiReddedilmeli() {

        assertAll(
                () -> assertInstanceOf(
                        InvalidAccountStateException.class,
                        hata),

                () -> faizSonrasiBakiyeDogrulanir(
                        ilkBakiye),

                () -> faizSonrasiDurumDegismemeli(),

                () -> assertEquals(
                        ilkIslemSayisi,
                        accountService
                                .getTransactionHistory(hesapNo)
                                .size())
        );
    }
}