package tr.edu.sakarya.bil002.bdd;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.springframework.beans.factory.annotation.Autowired;

import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.model.TransactionType;
import tr.edu.sakarya.bil002.model.TransactionStatus;
import tr.edu.sakarya.bil002.service.AccountService;

import tr.edu.sakarya.bil002.exception.AccountNotFoundException;
import tr.edu.sakarya.bil002.exception.InsufficientBalanceException;
import tr.edu.sakarya.bil002.exception.InvalidAccountStateException;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class TransferAdimlari {

    @Autowired
    private AccountService accountService;

    private Account kaynak;
    private Account hedef;

    private double ilkKaynakBakiye;
    private double ilkHedefBakiye;

    private String ilkKaynakDurum;
    private String ilkHedefDurum;

    private RuntimeException hata;

    @Given("transfer için {int} TL bakiyeli {string} kaynak ve {int} TL bakiyeli {string} hedef hesap mevcut")
    public void transferHesaplariMevcut(
            int kaynakBakiye, String kaynakDurum,
            int hedefBakiye, String hedefDurum) {

        kaynak = accountService.createAccount(
                "Transfer Kaynak", "STANDARD", (double) kaynakBakiye);

        hedef = accountService.createAccount(
                "Transfer Hedef", "STANDARD", (double) hedefBakiye);

        hesapDurumunuAyarla(kaynak, kaynakDurum);
        hesapDurumunuAyarla(hedef, hedefDurum);

        ilkKaynakBakiye = kaynakBakiye;
        ilkHedefBakiye = hedefBakiye;

        ilkKaynakDurum = kaynakDurum;
        ilkHedefDurum = hedefDurum;

        hata = null;
    }

    @When("kaynak hesaptan hedef hesaba {int} TL transfer edilmek istenir")
    public void hedefHesabaTransfer(int tutar) {
        transferDene(
                kaynak.getAccountNumber(),
                hedef.getAccountNumber(),
                tutar);
    }

    @When("kaynak hesaptan kendi hesabina {int} TL transfer edilmek istenir")
    public void ayniHesabaTransfer(int tutar) {
        transferDene(
                kaynak.getAccountNumber(),
                kaynak.getAccountNumber(),
                tutar);
    }

    @When("mevcut olmayan {string} hesapla {int} TL transfer denenir")
    public void mevcutOlmayanHesaplaTransfer(String taraf, int tutar) {
        String olmayanHesap = "BDD-OLMAYAN-HESAP";

        if ("kaynak".equals(taraf)) {
            transferDene(
                    olmayanHesap,
                    hedef.getAccountNumber(),
                    tutar);
        } else if ("hedef".equals(taraf)) {
            transferDene(
                    kaynak.getAccountNumber(),
                    olmayanHesap,
                    tutar);
        } else {
            throw new AssertionError("Bilinmeyen hesap tarafi: " + taraf);
        }
    }

    @Then("transfer islemi basarili olmalidir")
    public void transferBasariliOlmali() {
        assertNull(hata, "Transfer islemi reddedilmemeliydi.");
    }

    @Then("transfer sonrasi kaynak bakiyesi {int} TL ve hedef bakiyesi {int} TL olmalidir")
    public void transferSonrasiBakiyeler(int kaynakBakiye, int hedefBakiye) {
        assertAll(
                () -> hesapBilgileriniDogrula(
                        kaynak, kaynakBakiye, "ACTIVE"),
                () -> hesapBilgileriniDogrula(
                        hedef, hedefBakiye, "ACTIVE")
        );
    }

    @Then("iki hesapta da {int} TL tutarinda basarili transfer kaydi bulunmalidir")
    public void ikiHesaptaTransferKaydi(int tutar) {
        assertAll(
                () -> transferKaydiniDogrula(kaynak, tutar),
                () -> transferKaydiniDogrula(hedef, tutar)
        );
    }

    @Then("transfer islemi {string} nedeniyle reddedilmeli ve iki hesap degismemelidir")
    public void transferReddedilmeli(String neden) {
        Class<? extends RuntimeException> beklenenHata;

        switch (neden) {
            case "geçersiz tutar":
            case "ayni hesap":
                beklenenHata = IllegalArgumentException.class;
                break;

            case "geçersiz hesap durumu":
                beklenenHata = InvalidAccountStateException.class;
                break;

            case "yetersiz bakiye":
                beklenenHata = InsufficientBalanceException.class;
                break;

            case "hesap bulunamadi":
                beklenenHata = AccountNotFoundException.class;
                break;

            default:
                throw new AssertionError("Bilinmeyen ret nedeni: " + neden);
        }

        assertAll(
                () -> assertInstanceOf(beklenenHata, hata),
                () -> hesapBilgileriniDogrula(
                        kaynak, ilkKaynakBakiye, ilkKaynakDurum),
                () -> hesapBilgileriniDogrula(
                        hedef, ilkHedefBakiye, ilkHedefDurum)
        );
    }

    private void transferDene(String kaynakNo, String hedefNo, int tutar) {
        try {
            accountService.transfer(kaynakNo, hedefNo, (double) tutar);
        } catch (RuntimeException e) {
            hata = e;
        }
    }

    private void hesapDurumunuAyarla(Account hesap, String durum) {
        if ("FROZEN".equals(durum)) {
            accountService.freezeAccount(hesap.getAccountNumber());
        } else if ("CLOSED".equals(durum)) {
            accountService.closeAccount(hesap.getAccountNumber());
        } else if (!"ACTIVE".equals(durum)) {
            throw new AssertionError("Bilinmeyen hesap durumu: " + durum);
        }

        assertEquals(durum, accountService.getAccount(
                hesap.getAccountNumber()).getStatus().toString());
    }

    private void hesapBilgileriniDogrula(
            Account hesap, double bakiye, String durum) {

        Account guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertAll(
                () -> assertEquals(
                        bakiye, guncelHesap.getBalance(), 0.001),
                () -> assertEquals(
                        durum, guncelHesap.getStatus().toString())
        );
    }

    private void transferKaydiniDogrula(Account hesap, int tutar) {
        var gecmis = accountService.getTransactionHistory(
                hesap.getAccountNumber());

        assertEquals(1, gecmis.size());

        var islem = gecmis.get(0);

        assertAll(
                () -> assertEquals(
                        TransactionType.TRANSFER, islem.getType()),
                () -> assertEquals(
                        TransactionStatus.SUCCESS, islem.getStatus()),
                () -> assertEquals(
                        (double) tutar, islem.getAmount(), 0.001)
        );
    }
}