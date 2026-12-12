package tr.edu.sakarya.bil002.whitebox;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import tr.edu.sakarya.bil002.service.AccountService;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertAll;

import tr.edu.sakarya.bil002.exception.LimitExceededException;
import tr.edu.sakarya.bil002.model.TransactionType;
import tr.edu.sakarya.bil002.model.TransactionStatus;
import org.junit.jupiter.api.Tag;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import tr.edu.sakarya.bil002.exception.AccountNotFoundException;
import tr.edu.sakarya.bil002.exception.InvalidAccountStateException;
import tr.edu.sakarya.bil002.exception.InsufficientBalanceException;
import tr.edu.sakarya.bil002.model.AccountStatus;
import tr.edu.sakarya.bil002.model.Transaction;
import tr.edu.sakarya.bil002.repository.AccountRepository;
import tr.edu.sakarya.bil002.repository.TransactionRepository;

/**
 * Beyaz kutu testleri: kaynak kodu inceleyerek dal kapsama (branch coverage) hedefleyin.
 * Her if-else dalı için en az bir test olmalı. Kapsama raporu: mvn test → target/site/jacoco/index.html
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest
class AccountServiceWhiteBoxTest {

    @Autowired
    private AccountService accountService;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;

    // WB-01 - STANDARD hesap faiz hesaplamasi
    // R-8.2, R-8.3, R-8.4, R-8.5
    @Tag("hata")
    @Test
    void calculateInterest_standartHesap_dogruFaiz() {
        var hesap = accountService.createAccount(
                "WB Standard Faiz", "STANDARD", 1000.0);

        var sonuc = accountService.calculateInterest(
                hesap.getAccountNumber());

        var islemler = accountService.getTransactionHistory(
                hesap.getAccountNumber());

        assertEquals(1, islemler.size());

        var islem = islemler.get(0);

        assertAll(
                () -> assertEquals(1002.50, sonuc.getBalance(), 0.001),
                () -> assertEquals(TransactionType.INTEREST, islem.getType()),
                () -> assertEquals(TransactionStatus.SUCCESS, islem.getStatus()),
                () -> assertEquals(2.50, islem.getAmount(), 0.001),
                () -> assertEquals(1002.50, islem.getBalanceAfter(), 0.001)
        );
    }

    // WB-02 - PREMIUM hesap faiz hesaplamasi
    // R-8.2, R-8.3, R-8.4, R-8.5
    @Tag("hata")
    @Test
    void calculateInterest_premiumHesap_dogruFaiz() {
        var hesap = accountService.createAccount(
                "WB Premium Faiz", "PREMIUM", 1000.0);

        var sonuc = accountService.calculateInterest(
                hesap.getAccountNumber());

        var islemler = accountService.getTransactionHistory(
                hesap.getAccountNumber());

        assertEquals(1, islemler.size());

        var islem = islemler.get(0);

        assertAll(
                () -> assertEquals(1004.17, sonuc.getBalance(), 0.001),
                () -> assertEquals(TransactionType.INTEREST, islem.getType()),
                () -> assertEquals(TransactionStatus.SUCCESS, islem.getStatus()),
                () -> assertEquals(4.17, islem.getAmount(), 0.001),
                () -> assertEquals(1004.17, islem.getBalanceAfter(), 0.001)
        );
    }

    // WB-03 - STANDARD hesap gunluk cekim limiti
    // R-3.5, R-3.6
    @Test
    void withdraw_gunlukLimitKontrol_standart() {
        var hesap = accountService.createAccount(
                "WB Standard Limit", "STANDARD", 10000.0);

        accountService.withdraw(hesap.getAccountNumber(), 4000.0);

        var sonuc = accountService.withdraw(
                hesap.getAccountNumber(), 1000.0);

        assertEquals(5000.0, sonuc.getBalance(), 0.001);

        assertThrows(LimitExceededException.class,
                () -> accountService.withdraw(
                        hesap.getAccountNumber(), 0.01));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(5000.0, guncelHesap.getBalance(), 0.001);
    }

    // WB-04 - PREMIUM hesap gunluk cekim limiti
    // R-3.5, R-3.6
    @Test
    void withdraw_gunlukLimitKontrol_premium() {
        var hesap = accountService.createAccount(
                "WB Premium Limit", "PREMIUM", 30000.0);

        var sonuc = accountService.withdraw(
                hesap.getAccountNumber(), 19000.0);

        assertEquals(11000.0, sonuc.getBalance(), 0.001);

        assertThrows(LimitExceededException.class,
                () -> accountService.withdraw(
                        hesap.getAccountNumber(), 1000.01));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(11000.0, guncelHesap.getBalance(), 0.001);
    }
        // WB-05 - deposit null tutar dali
    // R-2.2
    @Test
    void deposit_nullTutar_reddedilmeli() {
        var hesap = accountService.createAccount(
                "WB Deposit Null", "STANDARD", 1000.0);

        assertThrows(IllegalArgumentException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), null));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    }

    // WB-06 - withdraw null tutar dali
    // R-3.2
    @Test
    void withdraw_nullTutar_reddedilmeli() {
        var hesap = accountService.createAccount(
                "WB Withdraw Null", "STANDARD", 1000.0);

        assertThrows(IllegalArgumentException.class,
                () -> accountService.withdraw(
                        hesap.getAccountNumber(), null));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    }

    // WB-07 - withdraw sifir ve negatif tutar dali
    // R-3.2
    @Test
    void withdraw_gecersizTutar_reddedilmeli() {
        var hesap = accountService.createAccount(
                "WB Withdraw Gecersiz", "STANDARD", 1000.0);

        assertThrows(IllegalArgumentException.class,
                () -> accountService.withdraw(
                        hesap.getAccountNumber(), 0.0));

        assertThrows(IllegalArgumentException.class,
                () -> accountService.withdraw(
                        hesap.getAccountNumber(), -0.01));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    }

    // WB-08 - transfer null tutar dali
    // R-4.1
    @Test
    void transfer_nullTutar_reddedilmeli() {
        var kaynak = accountService.createAccount(
                "WB Kaynak Null", "STANDARD", 1000.0);

        var hedef = accountService.createAccount(
                "WB Hedef Null", "STANDARD", 500.0);

        assertThrows(IllegalArgumentException.class,
                () -> accountService.transfer(
                        kaynak.getAccountNumber(),
                        hedef.getAccountNumber(), null));

        assertEquals(1000.0, accountService.getAccount(
                kaynak.getAccountNumber()).getBalance(), 0.001);

        assertEquals(500.0, accountService.getAccount(
                hedef.getAccountNumber()).getBalance(), 0.001);
    }

    // WB-09 - transfer sifir ve negatif tutar dali
    // R-4.1
    @Test
    void transfer_gecersizTutar_reddedilmeli() {
        var kaynak = accountService.createAccount(
                "WB Kaynak Gecersiz", "STANDARD", 1000.0);

        var hedef = accountService.createAccount(
                "WB Hedef Gecersiz", "STANDARD", 500.0);

        assertThrows(IllegalArgumentException.class,
                () -> accountService.transfer(
                        kaynak.getAccountNumber(),
                        hedef.getAccountNumber(), 0.0));

        assertThrows(IllegalArgumentException.class,
                () -> accountService.transfer(
                        kaynak.getAccountNumber(),
                        hedef.getAccountNumber(), -0.01));

        assertEquals(1000.0, accountService.getAccount(
                kaynak.getAccountNumber()).getBalance(), 0.001);

        assertEquals(500.0, accountService.getAccount(
                hedef.getAccountNumber()).getBalance(), 0.001);
    }

        // WB-10 - Onceki gunun cekimi bugunun limitine dahil edilmemeli
    // R-3.5
    @Tag("hata")
    @Test
    void withdraw_oncekiGunLimitDisindaOlmali() {
        var hesap = accountService.createAccount(
                "WB Onceki Gun", "STANDARD", 10000.0);

        String no = hesap.getAccountNumber();

        accountService.withdraw(no, 4000.0);

        var islem = accountService.getTransactionHistory(no).get(0);

        islem.setTimestamp(LocalDateTime.now().minusDays(1));
        transactionRepository.saveAndFlush(islem);

        var sonuc = assertDoesNotThrow(
                () -> accountService.withdraw(no, 2000.0));

        assertEquals(4000.0, sonuc.getBalance(), 0.001);
    }

    // WB-11 - FROZEN hesaptan para cekilememeli
    // R-3.3
    @Tag("hata")
    @Test
    void withdraw_dondurulmusHesap_reddedilmeli() {
        var hesap = accountService.createAccount(
                "WB Frozen Cekim", "STANDARD", 1000.0);

        String no = hesap.getAccountNumber();

        accountService.freezeAccount(no);

        assertAll(
                () -> assertThrows(
                        InvalidAccountStateException.class,
                        () -> accountService.withdraw(no, 100.0)),

                () -> assertEquals(1000.0,
                        accountService.getAccount(no).getBalance(), 0.001),

                () -> assertEquals(AccountStatus.FROZEN,
                        accountService.getAccount(no).getStatus())
        );
    }

    // WB-12 - CLOSED hesap durum kontrolu
    // R-3.3
    @Tag("hata")
    @Test
    void withdraw_kapaliHesap_reddedilmeli() {
        var hesap = accountService.createAccount(
                "WB Closed Cekim", "STANDARD", 1000.0);

        String no = hesap.getAccountNumber();

        // Durum kontrolunu bakiye kontrolunden bagimsiz test et.
        hesap.setStatus(AccountStatus.CLOSED);
        accountRepository.saveAndFlush(hesap);

        assertAll(
                () -> assertThrows(
                        InvalidAccountStateException.class,
                        () -> accountService.withdraw(no, 100.0)),

                () -> assertEquals(1000.0,
                        accountService.getAccount(no).getBalance(), 0.001),

                () -> assertEquals(AccountStatus.CLOSED,
                        accountService.getAccount(no).getStatus())
        );
    }

        // WB-13 - Mevcut ve mevcut olmayan hesap arama
    @Test
    void findAccount_mevcutVeOlmayanHesap() {
        var hesap = accountService.createAccount(
                "WB Hesap Arama", "STANDARD", 1000.0);

        var bulunan = accountService.findAccount(
                hesap.getAccountNumber());

        assertTrue(bulunan.isPresent());

        assertEquals(hesap.getAccountNumber(),
                bulunan.get().getAccountNumber());

        assertTrue(accountService.findAccount(
                "0000000000").isEmpty());
    }

    // WB-14 - Hesaplarin listelenmesi
    @Test
    void getAllAccounts_olusturulanHesaplarListelenmeli() {
        var hesap1 = accountService.createAccount(
                "WB Liste Bir", "STANDARD", 1000.0);

        var hesap2 = accountService.createAccount(
                "WB Liste Iki", "PREMIUM", 2000.0);

        var hesaplar = accountService.getAllAccounts();

        assertTrue(hesaplar.stream().anyMatch(
                h -> h.getAccountNumber().equals(
                        hesap1.getAccountNumber())));

        assertTrue(hesaplar.stream().anyMatch(
                h -> h.getAccountNumber().equals(
                        hesap2.getAccountNumber())));
    }

    // WB-15 - Mevcut olmayan hesap
    // R-2.1, R-3.1, R-9.1
    @Test
    void getAccount_mevcutOlmayanHesap_reddedilmeli() {
        String no = "0000000000";

        assertAll(
                () -> assertThrows(
                        AccountNotFoundException.class,
                        () -> accountService.getAccount(no)),

                () -> assertThrows(
                        AccountNotFoundException.class,
                        () -> accountService.deposit(no, 100.0)),

                () -> assertThrows(
                        AccountNotFoundException.class,
                        () -> accountService.withdraw(no, 100.0)),

                () -> assertThrows(
                        AccountNotFoundException.class,
                        () -> accountService.getTransactionHistory(no))
        );
    }

    // WB-16 - Reddedilen para yatirma kaydi
    // R-2.7
    @Tag("hata")
    @Test
    void deposit_basarisizIslemKaydi_olusturulmali() {
        var hesap = accountService.createAccount(
                "WB Deposit Failed", "STANDARD", 1000.0);

        String no = hesap.getAccountNumber();

        assertThrows(IllegalArgumentException.class,
                () -> accountService.deposit(no, -100.0));

        assertEquals(1000.0,
                accountService.getAccount(no).getBalance(), 0.001);

        var islemler = accountService.getTransactionHistory(no);

        assertEquals(1, islemler.size());

        var islem = islemler.get(0);

        assertAll(
                () -> assertEquals(
                        TransactionType.DEPOSIT, islem.getType()),

                () -> assertEquals(
                        TransactionStatus.FAILED, islem.getStatus()),

                () -> assertEquals(-100.0, islem.getAmount(), 0.001),

                () -> assertEquals(1000.0,
                        islem.getBalanceAfter(), 0.001)
        );
    }

    // WB-17 - Reddedilen para cekme kaydi
    // R-3.8
    @Tag("hata")
    @Test
    void withdraw_basarisizIslemKaydi_olusturulmali() {
        var hesap = accountService.createAccount(
                "WB Withdraw Failed", "STANDARD", 1000.0);

        String no = hesap.getAccountNumber();

        assertThrows(InsufficientBalanceException.class,
                () -> accountService.withdraw(no, 1500.0));

        assertEquals(1000.0,
                accountService.getAccount(no).getBalance(), 0.001);

        var islemler = accountService.getTransactionHistory(no);

        assertEquals(1, islemler.size());

        var islem = islemler.get(0);

        assertAll(
                () -> assertEquals(
                        TransactionType.WITHDRAWAL, islem.getType()),

                () -> assertEquals(
                        TransactionStatus.FAILED, islem.getStatus()),

                () -> assertEquals(1500.0, islem.getAmount(), 0.001),

                () -> assertEquals(1000.0,
                        islem.getBalanceAfter(), 0.001)
        );
    }

        // WB-18 - STANDARD hesap tam sayi faiz sonucu
    // R-8.2, R-8.3, R-8.4, R-8.5
    @Test
    void calculateInterest_standardTamSayi_basarili() {
        var hesap = accountService.createAccount(
                "WB Standard Tam Faiz", "STANDARD", 12000.0);

        String no = hesap.getAccountNumber();

        var sonuc = accountService.calculateInterest(no);

        var islemler = accountService.getTransactionHistory(no);

        assertEquals(1, islemler.size());

        var islem = islemler.get(0);

        assertAll(
                () -> assertEquals(12030.0,
                        sonuc.getBalance(), 0.001),

                () -> assertEquals(30.0, islem.getAmount(), 0.001),

                () -> assertEquals(TransactionType.INTEREST,
                        islem.getType()),

                () -> assertEquals(TransactionStatus.SUCCESS,
                        islem.getStatus()),

                () -> assertEquals(12030.0,
                        islem.getBalanceAfter(), 0.001)
        );
    }

    // WB-19 - PREMIUM hesap tam sayi faiz sonucu
    // R-8.2, R-8.3, R-8.4, R-8.5
    @Test
    void calculateInterest_premiumTamSayi_basarili() {
        var hesap = accountService.createAccount(
                "WB Premium Tam Faiz", "PREMIUM", 12000.0);

        String no = hesap.getAccountNumber();

        var sonuc = accountService.calculateInterest(no);

        var islemler = accountService.getTransactionHistory(no);

        assertEquals(1, islemler.size());

        var islem = islemler.get(0);

        assertAll(
                () -> assertEquals(12050.0,
                        sonuc.getBalance(), 0.001),

                () -> assertEquals(50.0, islem.getAmount(), 0.001),

                () -> assertEquals(TransactionType.INTEREST,
                        islem.getType()),

                () -> assertEquals(TransactionStatus.SUCCESS,
                        islem.getStatus()),

                () -> assertEquals(12050.0,
                        islem.getBalanceAfter(), 0.001)
        );
    }

    // WB-20 - Aktif olmayan hesaplara faiz uygulanamaz
    // R-8.1
    @Test
    void calculateInterest_aktifOlmayanHesaplar_reddedilmeli() {
        var donmus = accountService.createAccount(
                "WB Frozen Faiz", "STANDARD", 1000.0);

        var kapali = accountService.createAccount(
                "WB Closed Faiz", "STANDARD", 0.0);

        accountService.freezeAccount(donmus.getAccountNumber());
        accountService.closeAccount(kapali.getAccountNumber());

        assertAll(
                () -> assertThrows(
                        InvalidAccountStateException.class,
                        () -> accountService.calculateInterest(
                                donmus.getAccountNumber())),

                () -> assertThrows(
                        InvalidAccountStateException.class,
                        () -> accountService.calculateInterest(
                                kapali.getAccountNumber())),

                () -> assertEquals(1000.0,
                        accountService.getAccount(
                                donmus.getAccountNumber()).getBalance(),
                        0.001),

                () -> assertEquals(0.0,
                        accountService.getAccount(
                                kapali.getAccountNumber()).getBalance(),
                        0.001)
        );
    }

    // WB-21 - Transfer ve FAILED cekimler limite dahil edilmemeli
    // R-3.5, R-4.8
    @Test
    void withdraw_transferVeFailedKayitlar_limitDisindaOlmali() {
        var kaynak = accountService.createAccount(
                "WB Limit Kaynak", "STANDARD", 10000.0);

        var hedef = accountService.createAccount(
                "WB Limit Hedef", "STANDARD", 1000.0);

        String no = kaynak.getAccountNumber();

        accountService.transfer(
                no, hedef.getAccountNumber(), 4000.0);

        var basarisizIslem = new Transaction(
                no,
                TransactionType.WITHDRAWAL,
                4000.0,
                6000.0,
                "WB Failed Test Verisi",
                TransactionStatus.FAILED);

        basarisizIslem.setTimestamp(LocalDateTime.now());
        transactionRepository.saveAndFlush(basarisizIslem);

        var sonuc = assertDoesNotThrow(
                () -> accountService.withdraw(no, 2000.0));

        assertEquals(4000.0, sonuc.getBalance(), 0.001);
    }

    // ... devamı öğrenciye bırakılır
}
