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


// ==================================================
// SINIR DEGER ANALIZI (BVA) - PARA YATIRMA
// ==================================================

// BVA-01 - R-2.2
// 0 TL para yatirma reddedilmelidir.
// Daha once bulunan H-01 hatasini tekrar dogrular.
    @Tag("hata")
    @Test
    void deposit_sifirTL_sinirDegeri() {
    var hesap = accountService.createAccount(
            "BVA 01", "STANDARD", 1000.0);

    assertThrows(RuntimeException.class,
            () -> accountService.deposit(
                    hesap.getAccountNumber(), 0.0));

    var guncelHesap = accountService.getAccount(
            hesap.getAccountNumber());

    assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    assertEquals("ACTIVE", guncelHesap.getStatus().toString());
}

// BVA-02 - R-2.2, R-2.5
// Sinirin hemen ustu: 0.01 TL
    @Test
    void deposit_birKurus_minimumGecerli() {
    var hesap = accountService.createAccount(
            "BVA 02", "STANDARD", 1000.0);

    var sonuc = accountService.deposit(
            hesap.getAccountNumber(), 0.01);

    assertEquals(1000.01, sonuc.getBalance(), 0.001);
    assertEquals("ACTIVE", sonuc.getStatus().toString());
}

// BVA-03 - R-2.2, G-4
// Sinirin hemen alti: -0.01 TL
    @Test
    void deposit_bva03_negatifBirKurus_reddedilmeli() {
    var hesap = accountService.createAccount(
            "BVA 03", "STANDARD", 1000.0);

    assertThrows(RuntimeException.class,
            () -> accountService.deposit(
                    hesap.getAccountNumber(), -0.01));

    var guncelHesap = accountService.getAccount(
            hesap.getAccountNumber());

    assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    assertEquals("ACTIVE", guncelHesap.getStatus().toString());
}

// BVA-04 - R-2.4, R-2.5
// STANDARD limitinin hemen alti: 9999.99 TL
    @Test
    void deposit_bva04_standardLimitAlti_basarili() {
    var hesap = accountService.createAccount(
            "BVA 04", "STANDARD", 1000.0);

    var sonuc = accountService.deposit(
            hesap.getAccountNumber(), 9999.99);

    assertEquals(10999.99, sonuc.getBalance(), 0.001);
    assertEquals("ACTIVE", sonuc.getStatus().toString());
}

// BVA-05 - R-2.4, R-2.5
// STANDARD limitinin tam siniri: 10000 TL
    @Test
    void deposit_standartMaksimum_10000TL() {
    var hesap = accountService.createAccount(
            "BVA 05", "STANDARD", 1000.0);

    var sonuc = accountService.deposit(
            hesap.getAccountNumber(), 10000.0);

    assertEquals(11000.0, sonuc.getBalance(), 0.001);
    assertEquals("ACTIVE", sonuc.getStatus().toString());
}

// BVA-06 - R-2.4, G-4
// STANDARD limitinin hemen ustu: 10000.01 TL
    @Test
    void deposit_bva06_standardLimitUstu_reddedilmeli() {
    var hesap = accountService.createAccount(
            "BVA 06", "STANDARD", 1000.0);

    assertThrows(RuntimeException.class,
            () -> accountService.deposit(
                    hesap.getAccountNumber(), 10000.01));

    var guncelHesap = accountService.getAccount(
            hesap.getAccountNumber());

    assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    assertEquals("ACTIVE", guncelHesap.getStatus().toString());
}

// BVA-07 - R-2.4, R-2.5
// PREMIUM limitinin hemen alti: 49999.99 TL
    @Test
    void deposit_bva07_premiumLimitAlti_basarili() {
    var hesap = accountService.createAccount(
            "BVA 07", "PREMIUM", 1000.0);

    var sonuc = accountService.deposit(
            hesap.getAccountNumber(), 49999.99);

    assertEquals(50999.99, sonuc.getBalance(), 0.001);
    assertEquals("ACTIVE", sonuc.getStatus().toString());
}

// BVA-08 - R-2.4, R-2.5
// PREMIUM limitinin tam siniri: 50000 TL
    @Test
    void deposit_bva08_premiumMaksimum_50000TL() {
    var hesap = accountService.createAccount(
            "BVA 08", "PREMIUM", 1000.0);

    var sonuc = accountService.deposit(
            hesap.getAccountNumber(), 50000.0);

    assertEquals(51000.0, sonuc.getBalance(), 0.001);
    assertEquals("ACTIVE", sonuc.getStatus().toString());
}

// BVA-09 - R-2.4, G-4
// PREMIUM limitinin hemen ustu: 50000.01 TL
    @Test
    void deposit_bva09_premiumLimitUstu_reddedilmeli() {
    var hesap = accountService.createAccount(
            "BVA 09", "PREMIUM", 1000.0);

    assertThrows(RuntimeException.class,
            () -> accountService.deposit(
                    hesap.getAccountNumber(), 50000.01));

    var guncelHesap = accountService.getAccount(
            hesap.getAccountNumber());

    assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    assertEquals("ACTIVE", guncelHesap.getStatus().toString());
}




    // ==================================================
    // SINIR DEGER ANALIZI (BVA) - PARA CEKME
    // ==================================================

    // BVA-10 - R-3.4, R-3.6
    // Bakiyenin hemen altinda para cekme
    @Test
    void withdraw_bva10_bakiyeAlti_basarili() {
        var hesap = accountService.createAccount(
                "BVA 10", "STANDARD", 1000.0);

        var sonuc = accountService.withdraw(
                hesap.getAccountNumber(), 999.99);

        assertEquals(0.01, sonuc.getBalance(), 0.001);
        assertEquals("ACTIVE", sonuc.getStatus().toString());
    }

    // BVA-11 - R-3.4, R-3.6
    // Bakiyenin tamami cekilebilmelidir.
    @Tag("hata")
    @Test
    void withdraw_tamBakiye_cekilebilmeli() {
        var hesap = accountService.createAccount(
                "BVA 11", "STANDARD", 1000.0);

        var sonuc = accountService.withdraw(
                hesap.getAccountNumber(), 1000.0);

        assertEquals(0.0, sonuc.getBalance(), 0.001);
        assertEquals("ACTIVE", sonuc.getStatus().toString());
    }

    // BVA-12 - R-3.4, G-4
    // Bakiyenin hemen ustundeki tutar reddedilmelidir.
    @Test
    void withdraw_bakiyedenFazla_reddedilmeli() {
        var hesap = accountService.createAccount(
                "BVA 12", "STANDARD", 1000.0);

        assertThrows(RuntimeException.class,
                () -> accountService.withdraw(
                        hesap.getAccountNumber(), 1000.01));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
        assertEquals("ACTIVE", guncelHesap.getStatus().toString());
    }

    // BVA-13 - R-3.5, R-3.6
    // STANDARD gunluk limitinin hemen alti
    @Test
    void withdraw_bva13_standardGunlukLimitAlti() {
        var hesap = accountService.createAccount(
                "BVA 13", "STANDARD", 10000.0);

        var ilkSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 1000.0);

        assertEquals(9000.0, ilkSonuc.getBalance(), 0.001);

        var sonuc = accountService.withdraw(
                hesap.getAccountNumber(), 3999.99);

        assertEquals(5000.01, sonuc.getBalance(), 0.001);
        assertEquals("ACTIVE", sonuc.getStatus().toString());
    }

    // BVA-14 - R-3.5, R-3.6
    // STANDARD gunluk limitinin tam siniri
    @Test
    void withdraw_bva14_standardGunlukLimitTam() {
        var hesap = accountService.createAccount(
                "BVA 14", "STANDARD", 10000.0);

        var ilkSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 1000.0);

        assertEquals(9000.0, ilkSonuc.getBalance(), 0.001);

        var sonuc = accountService.withdraw(
                hesap.getAccountNumber(), 4000.0);

        assertEquals(5000.0, sonuc.getBalance(), 0.001);
        assertEquals("ACTIVE", sonuc.getStatus().toString());
    }

    // BVA-15 - R-3.5, G-4
    // STANDARD gunluk limitinin hemen ustu
    @Test
    void withdraw_bva15_standardGunlukLimitUstu() {
        var hesap = accountService.createAccount(
                "BVA 15", "STANDARD", 10000.0);

        var ilkSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 1000.0);

        assertEquals(9000.0, ilkSonuc.getBalance(), 0.001);

        assertThrows(RuntimeException.class,
                () -> accountService.withdraw(
                        hesap.getAccountNumber(), 4000.01));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(9000.0, guncelHesap.getBalance(), 0.001);
        assertEquals("ACTIVE", guncelHesap.getStatus().toString());
    }

    // BVA-16 - R-3.5, R-3.6
    // PREMIUM gunluk limitinin hemen alti
    @Test
    void withdraw_bva16_premiumGunlukLimitAlti() {
        var hesap = accountService.createAccount(
                "BVA 16", "PREMIUM", 30000.0);

        var ilkSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 5000.0);

        assertEquals(25000.0, ilkSonuc.getBalance(), 0.001);

        var sonuc = accountService.withdraw(
                hesap.getAccountNumber(), 14999.99);

        assertEquals(10000.01, sonuc.getBalance(), 0.001);
        assertEquals("ACTIVE", sonuc.getStatus().toString());
    }

    // BVA-17 - R-3.5, R-3.6
    // PREMIUM gunluk limitinin tam siniri
    @Tag("hata")
    @Test
    void withdraw_bva17_premiumGunlukLimitTam() {
        var hesap = accountService.createAccount(
                "BVA 17", "PREMIUM", 30000.0);

        var ilkSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 5000.0);

        assertEquals(25000.0, ilkSonuc.getBalance(), 0.001);

        var sonuc = accountService.withdraw(
                hesap.getAccountNumber(), 15000.0);

        assertEquals(10000.0, sonuc.getBalance(), 0.001);
        assertEquals("ACTIVE", sonuc.getStatus().toString());
    }

    // BVA-18 - R-3.5, G-4
    // PREMIUM gunluk limitinin hemen ustu
    @Test
    void withdraw_bva18_premiumGunlukLimitUstu() {
        var hesap = accountService.createAccount(
                "BVA 18", "PREMIUM", 30000.0);

        var ilkSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 5000.0);

        assertEquals(25000.0, ilkSonuc.getBalance(), 0.001);

        assertThrows(RuntimeException.class,
                () -> accountService.withdraw(
                        hesap.getAccountNumber(), 15000.01));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(25000.0, guncelHesap.getBalance(), 0.001);
        assertEquals("ACTIVE", guncelHesap.getStatus().toString());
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
