package tr.edu.sakarya.bil002.bdd;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.springframework.beans.factory.annotation.Autowired;

import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.service.AccountService;
import tr.edu.sakarya.bil002.exception.InvalidAccountStateException;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class HesapDurumuAdimlari {

    @Autowired
    private AccountService accountService;

    private String hesapNo;
    private String ilkDurum;
    private double ilkBakiye;
    private int ilkIslemSayisi;

    private RuntimeException hata;

    @Given("durum testi için {int} TL bakiyeli {string} hesap mevcut")
    public void durumTestiHesabiMevcut(int bakiye, String durum) {

        Account hesap = accountService.createAccount(
                "Durum Testi Musterisi",
                "STANDARD",
                (double) bakiye);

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

        Account guncelHesap = accountService.getAccount(hesapNo);

        assertEquals(durum, guncelHesap.getStatus().toString());
        assertEquals((double) bakiye, guncelHesap.getBalance(), 0.001);

        ilkDurum = durum;
        ilkBakiye = bakiye;

        ilkIslemSayisi = accountService
                .getTransactionHistory(hesapNo).size();

        hata = null;
    }

    @When("hesap üzerinde {string} islemi denenir")
    public void hesapDurumuIslemiDenenir(String islem) {

        try {
            switch (islem) {
                case "dondurma":
                    accountService.freezeAccount(hesapNo);
                    break;

                case "aktiflestirme":
                    accountService.unfreezeAccount(hesapNo);
                    break;

                case "kapatma":
                    accountService.closeAccount(hesapNo);
                    break;

                default:
                    throw new AssertionError(
                            "Bilinmeyen islem: " + islem);
            }
        } catch (RuntimeException e) {
            hata = e;
        }
    }

    @Then("hesap durumu islemi basarili olmalidir")
    public void hesapDurumuIslemiBasariliOlmali() {

        assertNull(hata, "Durum islemi reddedilmemeliydi.");
    }

    @Then("hesabin son durumu {string} olmalidir")
    public void hesabinSonDurumuDogrulanir(String beklenenDurum) {

        Account guncelHesap = accountService.getAccount(hesapNo);

        assertEquals(
                beklenenDurum,
                guncelHesap.getStatus().toString());
    }

    @Then("durum islemi sonrasinda bakiye degismemelidir")
    public void durumIslemiBakiyeyiDegistirmemeli() {

        Account guncelHesap = accountService.getAccount(hesapNo);

        assertEquals(
                ilkBakiye,
                guncelHesap.getBalance(),
                0.001);
    }

    @Then("durum islemi yeni islem kaydi olusturmamalidir")
    public void durumIslemiKayitOlusturmamali() {

        int sonIslemSayisi = accountService
                .getTransactionHistory(hesapNo).size();

        assertEquals(ilkIslemSayisi, sonIslemSayisi);
    }

    @Then("hesap durumu islemi reddedilmeli ve hesap bilgileri korunmalidir")
    public void hesapDurumuIslemiReddedilmeli() {

        assertAll(
                () -> assertInstanceOf(
                        InvalidAccountStateException.class, hata),

                () -> hesabinSonDurumuDogrulanir(ilkDurum),

                () -> durumIslemiBakiyeyiDegistirmemeli(),

                () -> durumIslemiKayitOlusturmamali()
        );
    }
}