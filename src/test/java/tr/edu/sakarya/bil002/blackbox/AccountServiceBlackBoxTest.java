package tr.edu.sakarya.bil002.blackbox;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import tr.edu.sakarya.bil002.service.AccountService;

/**
 * Kara kutu testleri: yalnızca docs/GEREKSINIMLER.md belgesine bakarak yazılmalıdır.
 * Kaynak kodu okumadan, girdi/çıktı davranışını test edin.
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest
class AccountServiceBlackBoxTest {

    @Autowired
    private AccountService accountService;

    // ===================== EP TESTLERİ — Denklik Sınıfı Bölümleme =====================

    @Test
    void deposit_gecerliMiktar_basarili() {
    // EP-01: R-2.5 - Gecerli para yatirma islemi

    // Arrange
    var hesap = accountService.createAccount(
            "Deniz Kaya", "STANDARD", 1000.0);

    // Act
    var sonuc = accountService.deposit(
            hesap.getAccountNumber(), 250.0);

    // Assert
    assertEquals(1250.0, sonuc.getBalance(), 0.001);
}

    @Tag("hata")
    @Test
    void deposit_sifirMiktar_reddedilmeli() {
    // EP-02: R-2.2 - Sifir tutar reddedilmeli
    // Rapor: H-01

    // Arrange
    var hesap = accountService.createAccount(
            "Ece Yilmaz", "STANDARD", 1000.0);

    // Act ve Assert
    assertThrows(RuntimeException.class,
            () -> accountService.deposit(
                    hesap.getAccountNumber(), 0.0));
}
    @Test
    void deposit_negatifMiktar_reddedilmeli() {
    // EP-03: R-2.2, G-4

    // Arrange
    var hesap = accountService.createAccount(
            "Burak Demir", "STANDARD", 1000.0);

    // Act ve Assert
    assertThrows(RuntimeException.class,
            () -> accountService.deposit(
                    hesap.getAccountNumber(), -150.0));

    var guncelHesap = accountService.getAccount(
            hesap.getAccountNumber());

    assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    assertEquals("ACTIVE", guncelHesap.getStatus().toString());
}

    @Test
    void deposit_dondurulmusHesap_reddedilmeli() {
    // EP-04: R-2.3, G-4

    // Arrange
    var hesap = accountService.createAccount(
            "Selin Aydin", "STANDARD", 1000.0);

    accountService.freezeAccount(
            hesap.getAccountNumber());

    // Act ve Assert
    assertThrows(RuntimeException.class,
            () -> accountService.deposit(
                    hesap.getAccountNumber(), 250.0));

    var guncelHesap = accountService.getAccount(
            hesap.getAccountNumber());

    assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    assertEquals("FROZEN", guncelHesap.getStatus().toString());
}

    @Test
    void deposit_kapaliHesap_reddedilmeli() {
    // EP-05: R-2.3, G-4

    // Arrange
    var hesap = accountService.createAccount(
            "Mert Kaya", "STANDARD", 0.0);

    accountService.closeAccount(
            hesap.getAccountNumber());

    // Act ve Assert
    assertThrows(RuntimeException.class,
            () -> accountService.deposit(
                    hesap.getAccountNumber(), 250.0));

    var guncelHesap = accountService.getAccount(
            hesap.getAccountNumber());

    assertEquals(0.0, guncelHesap.getBalance(), 0.001);
    assertEquals("CLOSED", guncelHesap.getStatus().toString());
}

        @Test
    void createAccount_ep06_standard_basarili() {
        // EP-06: R-1.2, R-1.6

        var hesap = accountService.createAccount(
                "Ayse Demir", "STANDARD", 1000.0);

        assertEquals("STANDARD", hesap.getAccountType());
        assertEquals(1000.0, hesap.getBalance(), 0.001);
        assertEquals("ACTIVE", hesap.getStatus().toString());
    }

    @Test
    void createAccount_ep07_premium_basarili() {
        // EP-07: R-1.2, R-1.6

        var hesap = accountService.createAccount(
                "Ali Kaya", "PREMIUM", 1000.0);

        assertEquals("PREMIUM", hesap.getAccountType());
        assertEquals(1000.0, hesap.getBalance(), 0.001);
        assertEquals("ACTIVE", hesap.getStatus().toString());
    }

    @Test
    void createAccount_ep08_gecersizTur_reddedilmeli() {
        // EP-08: R-1.2

        assertThrows(RuntimeException.class,
                () -> accountService.createAccount(
                        "Elif Yilmaz", "GOLD", 1000.0));
    }

    @Test
    void createAccount_ep09_kucukHarf_reddedilmeli() {
        // EP-09: R-1.2

        assertThrows(RuntimeException.class,
                () -> accountService.createAccount(
                        "Can Demir", "standard", 1000.0));
    }

    @Test
    void createAccount_ep10_nullTur_reddedilmeli() {
        // EP-10: R-1.2

        assertThrows(RuntimeException.class,
                () -> accountService.createAccount(
                        "Zeynep Kaya", null, 1000.0));
    }
        @Test
    void createAccount_ep11_bosAd_reddedilmeli() {
        // EP-11: R-1.1

        assertThrows(RuntimeException.class,
                () -> accountService.createAccount(
                        "", "STANDARD", 1000.0));
    }

    @Test
    void createAccount_ep12_nullAd_reddedilmeli() {
        // EP-12: R-1.1

        assertThrows(RuntimeException.class,
                () -> accountService.createAccount(
                        null, "STANDARD", 1000.0));
    }

    @Test
    void createAccount_ep13_boslukluAd_reddedilmeli() {
        // EP-13: R-1.1

        assertThrows(RuntimeException.class,
                () -> accountService.createAccount(
                        "   ", "STANDARD", 1000.0));
    }

    @Tag("hata")
    @Test
    void createAccount_ep14_negatifBakiye_reddedilmeli() {
        // EP-14: R-1.4
        // Rapor: H-02

        assertThrows(RuntimeException.class,
                () -> accountService.createAccount(
                        "Deniz Kaya", "STANDARD", -500.0));
    }

    @Test
    void createAccount_ep15_nullBakiye_sifirOlmali() {
        // EP-15: R-1.3

        var hesap = accountService.createAccount(
                "Elif Kaya", "STANDARD", null);

        assertEquals(0.0, hesap.getBalance(), 0.001);
        assertEquals("ACTIVE", hesap.getStatus().toString());
    }

    @Test
    void createAccount_ep16_sifirBakiye_basarili() {
        // EP-16: R-1.4

        var hesap = accountService.createAccount(
                "Mert Demir", "STANDARD", 0.0);

        assertEquals(0.0, hesap.getBalance(), 0.001);
        assertEquals("ACTIVE", hesap.getStatus().toString());
    }

    // ===================== BVA TESTLERİ — Sınır Değer Analizi =====================

    @Test
    void deposit_sifirTL_sinirDegeri() {
        // TODO
    }

    @Test
    void deposit_birKurus_minimumGecerli() {
        // TODO
    }

    @Test
    void deposit_standartMaksimum_10000TL() {
        // TODO
    }

    @Test
    void deposit_standartMaksimumuAsan_10001TL() {
        // TODO
    }

    @Test
    void withdraw_tamBakiye_cekilebilmeli() {
        // TODO
    }

    @Test
    void withdraw_bakiyedenFazla_reddedilmeli() {
        // TODO
    }

    // ===================== DURUM GEÇİŞ TESTLERİ =====================

    @Test
    void hesap_aktiftenDonduruldu() {
        // TODO
    }

    @Test
    void hesap_donduruldutanAktife() {
        // TODO
    }

    @Test
    void hesap_aktiftenKapali() {
        // TODO
    }

    @Test
    void hesap_kapaliHesapYenidenAcilamaz() {
        // TODO
    }

    @Test
    void hesap_dondurulmusHesapKapatma_bakiyeSifirsa() {
        // TODO
    }

    // ===================== KARAR TABLOSU — Transfer kuralları =====================

    @Test
    void transfer_ikisiDeAktif_basarili() {
        // TODO
    }

    @Test
    void transfer_kaynakDondurulmus_reddedilmeli() {
        // TODO
    }

    @Test
    void transfer_hedefDondurulmus_reddedilmeli() {
        // TODO
    }

    @Test
    void transfer_ayniHesap_reddedilmeli() {
        // TODO
    }
}
