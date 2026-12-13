package tr.edu.sakarya.bil002.integration;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.junit.jupiter.api.Tag;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.test.web.servlet.ResultActions;

/**
 * Entegrasyon testleri: HTTP katmanindan veritabanina
 * kadar tüm uygulama akisinin dogrulanmasi.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class AccountControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // Yardimci metot: HTTP istegi ile yeni hesap olusturur.
    private String hesapOlustur(String tur, double bakiye) throws Exception {
        String istek = """
                {
                    "ownerName": "Entegrasyon Testi",
                    "accountType": "%s",
                    "initialBalance": %s
                }
                """.formatted(tur, bakiye);

        String yanit = mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(istek))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountNumber").isNotEmpty())
                .andReturn()
                .getResponse()
                .getContentAsString();

        return objectMapper.readTree(yanit)
                .get("accountNumber").asText();
    }

    // IT-01: R-10.2 - Bulunamayan hesap
    @Tag("hata")
    @Test
    void getAccount_bulunamayan_404Donmeli() throws Exception {
        mockMvc.perform(get("/api/accounts/0000000000"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

    // IT-02: Gecerli hesap acma
    @Test
    void createAccount_gecerliIstek_201Donmeli() throws Exception {
        String istek = """
                {
                    "ownerName": "Deniz Kaya",
                    "accountType": "STANDARD",
                    "initialBalance": 1000.0
                }
                """;

        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(istek))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountNumber").isNotEmpty())
                .andExpect(jsonPath("$.ownerName").value("Deniz Kaya"))
                .andExpect(jsonPath("$.accountType").value("STANDARD"))
                .andExpect(jsonPath("$.balance").value(1000.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    // IT-03: Aktif hesaba para yatirma
    @Test
    void deposit_aktifHesap_200Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        mockMvc.perform(post("/api/accounts/{no}/deposit", hesapNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 500.0}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(hesapNo))
                .andExpect(jsonPath("$.balance").value(1500.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        mockMvc.perform(get("/api/accounts/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1500.0));
    }

    // IT-04: Gecersiz hesap türü
    @Test
    void createAccount_gecersizTur_400Donmeli() throws Exception {
        String istek = """
                {
                    "ownerName": "Selin Kaya",
                    "accountType": "GOLD",
                    "initialBalance": 1000.0
                }
                """;

        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(istek))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

    // IT-05: Negatif baslangic bakiyesi
    @Tag("hata")
    @Test
    void createAccount_negatifBakiye_400Donmeli() throws Exception {
        String istek = """
                {
                    "ownerName": "Ece Demir",
                    "accountType": "STANDARD",
                    "initialBalance": -500.0
                }
                """;

        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(istek))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

    // IT-06: Mevcut hesabin sorgulanmasi
    @Test
    void getAccount_mevcutHesap_200Donmeli() throws Exception {
        String hesapNo = hesapOlustur("PREMIUM", 2000.0);

        mockMvc.perform(get("/api/accounts/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(hesapNo))
                .andExpect(jsonPath("$.accountType").value("PREMIUM"))
                .andExpect(jsonPath("$.balance").value(2000.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    // IT-07: Hesaplarin listelenmesi
    @Test
    void getAllAccounts_200Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 750.0);

        mockMvc.perform(get("/api/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[*].accountNumber",
                        hasItem(hesapNo)));
    }

    // IT-08: Dondurulmus hesaba para yatirma
    @Test
    void deposit_dondurulmusHesap_409Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        mockMvc.perform(post("/api/accounts/{no}/freeze", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FROZEN"));

        mockMvc.perform(post("/api/accounts/{no}/deposit", hesapNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 250.0}
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.message").isNotEmpty());

        mockMvc.perform(get("/api/accounts/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1000.0))
                .andExpect(jsonPath("$.status").value("FROZEN"));
    }

    // IT-09: Para yatirma limitinin asilmasi
    @Test
    void deposit_limitAsimi_422Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        mockMvc.perform(post("/api/accounts/{no}/deposit", hesapNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 10001.0}
                                """))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.status").value(422))
                .andExpect(jsonPath("$.message").isNotEmpty());

        mockMvc.perform(get("/api/accounts/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1000.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    // IT-10: Bulunamayan hesaba para yatirma
    @Test
    void deposit_bulunamayanHesap_404Donmeli() throws Exception {
        mockMvc.perform(post("/api/accounts/0000000000/deposit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 250.0}
                                """))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

        // IT-11: Gecerli para cekme - R-3.6, R-3.7
    @Test
    void withdraw_aktifHesap_200Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        mockMvc.perform(post("/api/accounts/{no}/withdraw", hesapNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 200.0}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(hesapNo))
                .andExpect(jsonPath("$.balance").value(800.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        mockMvc.perform(get("/api/accounts/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(800.0));

        mockMvc.perform(get("/api/accounts/{no}/transactions", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].type").value("WITHDRAWAL"))
                .andExpect(jsonPath("$[0].amount").value(200.0))
                .andExpect(jsonPath("$[0].balanceAfter").value(800.0))
                .andExpect(jsonPath("$[0].status").value("SUCCESS"));
    }

    // IT-12: Tam bakiye cekimi - R-3.4
    @Tag("hata")
    @Test
    void withdraw_tamBakiye_200Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        mockMvc.perform(post("/api/accounts/{no}/withdraw", hesapNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 1000.0}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(0.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    // IT-13: Yetersiz bakiye - R-3.4
    @Test
    void withdraw_yetersizBakiye_422Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        mockMvc.perform(post("/api/accounts/{no}/withdraw", hesapNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 1500.0}
                                """))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.status").value(422))
                .andExpect(jsonPath("$.message").isNotEmpty());

        mockMvc.perform(get("/api/accounts/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1000.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    // IT-14: Gunluk cekim limitinin asilmasi - R-3.5
    @Test
    void withdraw_gunlukLimitAsimi_422Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 10000.0);

        mockMvc.perform(post("/api/accounts/{no}/withdraw", hesapNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 6000.0}
                                """))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.status").value(422))
                .andExpect(jsonPath("$.message").isNotEmpty());

        mockMvc.perform(get("/api/accounts/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(10000.0));
    }

    // IT-15: Dondurulmus hesaptan cekim - R-3.3
    @Tag("hata")
    @Test
    void withdraw_dondurulmusHesap_409Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        mockMvc.perform(post("/api/accounts/{no}/freeze", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FROZEN"));

        mockMvc.perform(post("/api/accounts/{no}/withdraw", hesapNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 100.0}
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.message").isNotEmpty());

        mockMvc.perform(get("/api/accounts/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1000.0))
                .andExpect(jsonPath("$.status").value("FROZEN"));
    }

    // IT-16: Kapali hesaptan cekim - R-3.3
    @Tag("hata")
    @Test
    void withdraw_kapaliHesap_409Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 0.0);

        mockMvc.perform(post("/api/accounts/{no}/close", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CLOSED"));

        mockMvc.perform(post("/api/accounts/{no}/withdraw", hesapNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 100.0}
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.message").isNotEmpty());

        mockMvc.perform(get("/api/accounts/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(0.0))
                .andExpect(jsonPath("$.status").value("CLOSED"));
    }

    // IT-17: Bulunamayan hesaptan cekim - R-3.1
    @Test
    void withdraw_bulunamayanHesap_404Donmeli() throws Exception {
        mockMvc.perform(post("/api/accounts/0000000000/withdraw")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 100.0}
                                """))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

    // IT-18: Negatif cekim tutari - R-3.2
    @Test
    void withdraw_negatifTutar_400Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        mockMvc.perform(post("/api/accounts/{no}/withdraw", hesapNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": -100.0}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").isNotEmpty());

        mockMvc.perform(get("/api/accounts/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1000.0));
    }

    // IT-19: PREMIUM gunluk limitinin tam kullanimi - R-3.5
    @Tag("hata")
    @Test
    void withdraw_premiumTamGunlukLimit_200Donmeli() throws Exception {
        String hesapNo = hesapOlustur("PREMIUM", 30000.0);

        mockMvc.perform(post("/api/accounts/{no}/withdraw", hesapNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 5000.0}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(25000.0));

        mockMvc.perform(post("/api/accounts/{no}/withdraw", hesapNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 15000.0}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(10000.0));
    }

        // Yardimci metot: Hesabin kaydedilmis durumunu dogrular.
    private void hesapDurumunuDogrula(String hesapNo,
                                     String durum,
                                     double bakiye) throws Exception {
        mockMvc.perform(get("/api/accounts/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(hesapNo))
                .andExpect(jsonPath("$.status").value(durum))
                .andExpect(jsonPath("$.balance").value(bakiye));
    }

    // Yardimci metot: Basarili durum gecisini dogrular.
    private void durumIslemiBasarili(String hesapNo,
                                     String islem,
                                     String yeniDurum,
                                     double bakiye) throws Exception {
        mockMvc.perform(post("/api/accounts/{no}/{islem}", hesapNo, islem))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(hesapNo))
                .andExpect(jsonPath("$.status").value(yeniDurum))
                .andExpect(jsonPath("$.balance").value(bakiye));

        hesapDurumunuDogrula(hesapNo, yeniDurum, bakiye);

        mockMvc.perform(get("/api/accounts/{no}/transactions", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    // Yardimci metot: Gecersiz durum gecisini dogrular.
    private void durumIslemiReddedilmeli(String hesapNo,
                                        String islem,
                                        String mevcutDurum,
                                        double bakiye) throws Exception {
        mockMvc.perform(post("/api/accounts/{no}/{islem}", hesapNo, islem))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.message").isNotEmpty());

        hesapDurumunuDogrula(hesapNo, mevcutDurum, bakiye);

        mockMvc.perform(get("/api/accounts/{no}/transactions", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    // Yardimci metot: Mevcut olmayan hesap kontrolu.
    private void durumIslemiBulunamayanHesap(String islem)
            throws Exception {
        mockMvc.perform(post("/api/accounts/{no}/{islem}",
                        "0000000000", islem))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

    // IT-20: Aktif hesabin dondurulmasi - R-5.1, R-5.2
    @Test
    void freeze_aktifHesap_200Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        durumIslemiBasarili(hesapNo, "freeze", "FROZEN", 1000.0);
    }

    // IT-21: Dondurulmus hesabin yeniden dondurulmasi - R-5.1
    @Tag("hata")
    @Test
    void freeze_dondurulmusHesap_409Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        durumIslemiBasarili(hesapNo, "freeze", "FROZEN", 1000.0);

        durumIslemiReddedilmeli(hesapNo, "freeze", "FROZEN", 1000.0);
    }

    // IT-22: Kapali hesabin dondurulmasi - R-5.1
    @Test
    void freeze_kapaliHesap_409Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 0.0);

        durumIslemiBasarili(hesapNo, "close", "CLOSED", 0.0);

        durumIslemiReddedilmeli(hesapNo, "freeze", "CLOSED", 0.0);
    }

    // IT-23: Bulunamayan hesabin dondurulmasi
    @Test
    void freeze_bulunamayanHesap_404Donmeli() throws Exception {
        durumIslemiBulunamayanHesap("freeze");
    }

    // IT-24: Dondurulmus hesabin aktiflestirilmesi - R-6.1, R-6.2
    @Test
    void unfreeze_dondurulmusHesap_200Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        durumIslemiBasarili(hesapNo, "freeze", "FROZEN", 1000.0);

        durumIslemiBasarili(hesapNo, "unfreeze", "ACTIVE", 1000.0);
    }

    // IT-25: Aktif hesabin yeniden aktiflestirilmesi - R-6.1
    @Test
    void unfreeze_aktifHesap_409Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        durumIslemiReddedilmeli(hesapNo, "unfreeze", "ACTIVE", 1000.0);
    }

    // IT-26: Kapali hesabin aktiflestirilmesi - R-6.1, R-7.4
    @Test
    void unfreeze_kapaliHesap_409Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 0.0);

        durumIslemiBasarili(hesapNo, "close", "CLOSED", 0.0);

        durumIslemiReddedilmeli(hesapNo, "unfreeze", "CLOSED", 0.0);
    }

    // IT-27: Bulunamayan hesabin aktiflestirilmesi
    @Test
    void unfreeze_bulunamayanHesap_404Donmeli() throws Exception {
        durumIslemiBulunamayanHesap("unfreeze");
    }

    // IT-28: Sifir bakiyeli aktif hesabin kapatilmasi - R-7.1, R-7.3
    @Test
    void close_aktifSifirBakiyeliHesap_200Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 0.0);

        durumIslemiBasarili(hesapNo, "close", "CLOSED", 0.0);
    }

    // IT-29: Bakiyeli aktif hesabin kapatilmasi - R-7.2
    @Tag("hata")
    @Test
    void close_aktifBakiyeliHesap_409Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        durumIslemiReddedilmeli(hesapNo, "close", "ACTIVE", 1000.0);
    }

    // IT-30: Sifir bakiyeli dondurulmus hesabin kapatilmasi
    @Test
    void close_dondurulmusSifirBakiyeliHesap_200Donmeli()
            throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 0.0);

        durumIslemiBasarili(hesapNo, "freeze", "FROZEN", 0.0);

        durumIslemiBasarili(hesapNo, "close", "CLOSED", 0.0);
    }

    // IT-31: Bakiyeli dondurulmus hesabin kapatilmasi - R-7.2
    @Tag("hata")
    @Test
    void close_dondurulmusBakiyeliHesap_409Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        durumIslemiBasarili(hesapNo, "freeze", "FROZEN", 1000.0);

        durumIslemiReddedilmeli(hesapNo, "close", "FROZEN", 1000.0);
    }

    // IT-32: Kapali hesabin yeniden kapatilmasi - R-7.1
    @Test
    void close_kapaliHesap_409Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 0.0);

        durumIslemiBasarili(hesapNo, "close", "CLOSED", 0.0);

        durumIslemiReddedilmeli(hesapNo, "close", "CLOSED", 0.0);
    }

    // IT-33: Bulunamayan hesabin kapatilmasi
    @Test
    void close_bulunamayanHesap_404Donmeli() throws Exception {
        durumIslemiBulunamayanHesap("close");
    }

        // Yardimci metot: Faiz tutarini, bakiyeyi ve islem kaydini dogrular.
    private void faizHesaplamasiniDogrula(String tur,
                                         double ilkBakiye,
                                         double beklenenFaiz,
                                         double beklenenBakiye)
            throws Exception {
        String hesapNo = hesapOlustur(tur, ilkBakiye);

        mockMvc.perform(post("/api/accounts/{no}/interest", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(hesapNo))
                .andExpect(jsonPath("$.accountType").value(tur))
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.balance").value(beklenenBakiye));

        hesapDurumunuDogrula(hesapNo, "ACTIVE", beklenenBakiye);

        mockMvc.perform(get("/api/accounts/{no}/transactions", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].accountNumber").value(hesapNo))
                .andExpect(jsonPath("$[0].type").value("INTEREST"))
                .andExpect(jsonPath("$[0].amount").value(beklenenFaiz))
                .andExpect(jsonPath("$[0].balanceAfter").value(beklenenBakiye))
                .andExpect(jsonPath("$[0].status").value("SUCCESS"));
    }

    // IT-34: STANDARD hesap faiz hesaplamasi - R-8.2, R-8.3, R-8.4, R-8.5
    @Tag("hata")
    @Test
    void interest_standardHesap_200Donmeli() throws Exception {
        faizHesaplamasiniDogrula(
                "STANDARD", 1000.0, 2.50, 1002.50);
    }

    // IT-35: PREMIUM hesap faiz hesaplamasi - R-8.2, R-8.3, R-8.4, R-8.5
    @Tag("hata")
    @Test
    void interest_premiumHesap_200Donmeli() throws Exception {
        faizHesaplamasiniDogrula(
                "PREMIUM", 1000.0, 4.17, 1004.17);
    }

    // IT-36: Tam sayi sonuc veren faiz hesaplamasi
    @Test
    void interest_standardTamSayiFaiz_200Donmeli() throws Exception {
        faizHesaplamasiniDogrula(
                "STANDARD", 12000.0, 30.0, 12030.0);
    }

    // IT-37: Ondalik bakiyeli PREMIUM hesapta faiz hesaplamasi
    @Tag("hata")
    @Test
    void interest_premiumOndalikBakiye_200Donmeli() throws Exception {
        faizHesaplamasiniDogrula(
                "PREMIUM", 2500.50, 10.42, 2510.92);
    }

    // IT-38: Sifir bakiyeli hesapta faiz hesaplamasi
    @Test
    void interest_sifirBakiye_200Donmeli() throws Exception {
        faizHesaplamasiniDogrula(
                "STANDARD", 0.0, 0.0, 0.0);
    }

    // IT-39: Dondurulmus hesaba faiz uygulanmamali - R-8.1
    @Test
    void interest_dondurulmusHesap_409Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        durumIslemiBasarili(hesapNo, "freeze", "FROZEN", 1000.0);

        mockMvc.perform(post("/api/accounts/{no}/interest", hesapNo))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.message").isNotEmpty());

        hesapDurumunuDogrula(hesapNo, "FROZEN", 1000.0);
    }

    // IT-40: Kapali hesaba faiz uygulanmamali - R-8.1
    @Test
    void interest_kapaliHesap_409Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 0.0);

        durumIslemiBasarili(hesapNo, "close", "CLOSED", 0.0);

        mockMvc.perform(post("/api/accounts/{no}/interest", hesapNo))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.message").isNotEmpty());

        hesapDurumunuDogrula(hesapNo, "CLOSED", 0.0);
    }

    // IT-41: Bulunamayan hesaba faiz uygulanmamali
    @Test
    void interest_bulunamayanHesap_404Donmeli() throws Exception {
        mockMvc.perform(post("/api/accounts/0000000000/interest"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

        // Yardimci metot: Transfer istegini olusturur.
    private ResultActions transferIstegi(String kaynakNo,
                                        String hedefNo,
                                        double tutar) throws Exception {
        String istek = """
                {
                    "fromAccount": "%s",
                    "toAccount": "%s",
                    "amount": %s
                }
                """.formatted(kaynakNo, hedefNo, tutar);

        return mockMvc.perform(post("/api/transactions/transfer")
                .contentType(MediaType.APPLICATION_JSON)
                .content(istek));
    }

    // Yardimci metot: Basarili transfer yanitini dogrular.
    private void transferBasarili(String kaynakNo,
                                   String hedefNo,
                                   double tutar) throws Exception {
        transferIstegi(kaynakNo, hedefNo, tutar)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").isNotEmpty())
                .andExpect(jsonPath("$.fromAccount").value(kaynakNo))
                .andExpect(jsonPath("$.toAccount").value(hedefNo))
                .andExpect(jsonPath("$.amount").value(tutar));
    }

    // Yardimci metot: Transferin reddedildigini dogrular.
    private void transferReddedilmeli(String kaynakNo,
                                       String hedefNo,
                                       double tutar,
                                       int httpKodu) throws Exception {
        transferIstegi(kaynakNo, hedefNo, tutar)
                .andExpect(status().is(httpKodu))
                .andExpect(jsonPath("$.status").value(httpKodu))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

    // Yardimci metot: Transfer islem kaydini dogrular.
    private void transferKaydiniDogrula(String hesapNo,
                                        double tutar,
                                        double sonBakiye) throws Exception {
        mockMvc.perform(get("/api/accounts/{no}/transactions", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].accountNumber").value(hesapNo))
                .andExpect(jsonPath("$[0].type").value("TRANSFER"))
                .andExpect(jsonPath("$[0].amount").value(tutar))
                .andExpect(jsonPath("$[0].balanceAfter").value(sonBakiye))
                .andExpect(jsonPath("$[0].status").value("SUCCESS"));
    }

    // IT-42: Basarili transfer - R-4.6, R-4.7
    @Test
    void transfer_aktifHesaplar_200Donmeli() throws Exception {
        String kaynakNo = hesapOlustur("STANDARD", 1000.0);
        String hedefNo = hesapOlustur("STANDARD", 500.0);

        transferBasarili(kaynakNo, hedefNo, 250.0);

        hesapDurumunuDogrula(kaynakNo, "ACTIVE", 750.0);
        hesapDurumunuDogrula(hedefNo, "ACTIVE", 750.0);

        transferKaydiniDogrula(kaynakNo, 250.0, 750.0);
        transferKaydiniDogrula(hedefNo, 250.0, 750.0);
    }

    // IT-43: Tam bakiye transferi - R-4.5
    @Test
    void transfer_tamBakiye_200Donmeli() throws Exception {
        String kaynakNo = hesapOlustur("STANDARD", 1000.0);
        String hedefNo = hesapOlustur("PREMIUM", 500.0);

        transferBasarili(kaynakNo, hedefNo, 1000.0);

        hesapDurumunuDogrula(kaynakNo, "ACTIVE", 0.0);
        hesapDurumunuDogrula(hedefNo, "ACTIVE", 1500.0);

        transferKaydiniDogrula(kaynakNo, 1000.0, 0.0);
        transferKaydiniDogrula(hedefNo, 1000.0, 1500.0);
    }

    // IT-44: Dondurulmus kaynak hesap - R-4.3
    @Test
    void transfer_kaynakDondurulmus_409Donmeli() throws Exception {
        String kaynakNo = hesapOlustur("STANDARD", 1000.0);
        String hedefNo = hesapOlustur("STANDARD", 500.0);

        durumIslemiBasarili(kaynakNo, "freeze", "FROZEN", 1000.0);

        transferReddedilmeli(kaynakNo, hedefNo, 250.0, 409);

        hesapDurumunuDogrula(kaynakNo, "FROZEN", 1000.0);
        hesapDurumunuDogrula(hedefNo, "ACTIVE", 500.0);
    }

    // IT-45: Kapali kaynak hesap - R-4.3
    @Test
    void transfer_kaynakKapali_409Donmeli() throws Exception {
        String kaynakNo = hesapOlustur("STANDARD", 0.0);
        String hedefNo = hesapOlustur("STANDARD", 500.0);

        durumIslemiBasarili(kaynakNo, "close", "CLOSED", 0.0);

        transferReddedilmeli(kaynakNo, hedefNo, 250.0, 409);

        hesapDurumunuDogrula(kaynakNo, "CLOSED", 0.0);
        hesapDurumunuDogrula(hedefNo, "ACTIVE", 500.0);
    }

    // IT-46: Dondurulmus hedef hesap - R-4.3
    @Tag("hata")
    @Test
    void transfer_hedefDondurulmus_409Donmeli() throws Exception {
        String kaynakNo = hesapOlustur("STANDARD", 1000.0);
        String hedefNo = hesapOlustur("STANDARD", 500.0);

        durumIslemiBasarili(hedefNo, "freeze", "FROZEN", 500.0);

        transferReddedilmeli(kaynakNo, hedefNo, 250.0, 409);

        hesapDurumunuDogrula(kaynakNo, "ACTIVE", 1000.0);
        hesapDurumunuDogrula(hedefNo, "FROZEN", 500.0);
    }

    // IT-47: Kapali hedef hesap - R-4.3
    @Tag("hata")
    @Test
    void transfer_hedefKapali_409Donmeli() throws Exception {
        String kaynakNo = hesapOlustur("STANDARD", 1000.0);
        String hedefNo = hesapOlustur("STANDARD", 0.0);

        durumIslemiBasarili(hedefNo, "close", "CLOSED", 0.0);

        transferReddedilmeli(kaynakNo, hedefNo, 250.0, 409);

        hesapDurumunuDogrula(kaynakNo, "ACTIVE", 1000.0);
        hesapDurumunuDogrula(hedefNo, "CLOSED", 0.0);
    }

    // IT-48: Ayni hesaba transfer - R-4.4
    @Tag("hata")
    @Test
    void transfer_ayniHesap_400Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        transferReddedilmeli(hesapNo, hesapNo, 250.0, 400);

        hesapDurumunuDogrula(hesapNo, "ACTIVE", 1000.0);
    }

    // IT-49: Yetersiz bakiye - R-4.5
    @Test
    void transfer_yetersizBakiye_422Donmeli() throws Exception {
        String kaynakNo = hesapOlustur("STANDARD", 1000.0);
        String hedefNo = hesapOlustur("STANDARD", 500.0);

        transferReddedilmeli(kaynakNo, hedefNo, 1500.0, 422);

        hesapDurumunuDogrula(kaynakNo, "ACTIVE", 1000.0);
        hesapDurumunuDogrula(hedefNo, "ACTIVE", 500.0);
    }

    // IT-50: Bulunamayan kaynak hesap - R-4.2
    @Test
    void transfer_kaynakBulunamadi_404Donmeli() throws Exception {
        String hedefNo = hesapOlustur("STANDARD", 500.0);

        transferReddedilmeli("0000000000", hedefNo, 250.0, 404);

        hesapDurumunuDogrula(hedefNo, "ACTIVE", 500.0);
    }

    // IT-51: Bulunamayan hedef hesap - R-4.2
    @Test
    void transfer_hedefBulunamadi_404Donmeli() throws Exception {
        String kaynakNo = hesapOlustur("STANDARD", 1000.0);

        transferReddedilmeli(kaynakNo, "0000000000", 250.0, 404);

        hesapDurumunuDogrula(kaynakNo, "ACTIVE", 1000.0);
    }

    // IT-52: Negatif transfer tutari - R-4.1
    @Test
    void transfer_negatifTutar_400Donmeli() throws Exception {
        String kaynakNo = hesapOlustur("STANDARD", 1000.0);
        String hedefNo = hesapOlustur("STANDARD", 500.0);

        transferReddedilmeli(kaynakNo, hedefNo, -250.0, 400);

        hesapDurumunuDogrula(kaynakNo, "ACTIVE", 1000.0);
        hesapDurumunuDogrula(hedefNo, "ACTIVE", 500.0);
    }

    // IT-53: Sifir transfer tutari - R-4.1
    @Test
    void transfer_sifirTutar_400Donmeli() throws Exception {
        String kaynakNo = hesapOlustur("STANDARD", 1000.0);
        String hedefNo = hesapOlustur("STANDARD", 500.0);

        transferReddedilmeli(kaynakNo, hedefNo, 0.0, 400);

        hesapDurumunuDogrula(kaynakNo, "ACTIVE", 1000.0);
        hesapDurumunuDogrula(hedefNo, "ACTIVE", 500.0);
    }

    // IT-54: Eksik hedef hesap alani
    @Test
    void transfer_eksikAlan_400Donmeli() throws Exception {
        String kaynakNo = hesapOlustur("STANDARD", 1000.0);

        String istek = """
                {
                    "fromAccount": "%s",
                    "amount": 250.0
                }
                """.formatted(kaynakNo);

        mockMvc.perform(post("/api/transactions/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(istek))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").isNotEmpty());

        hesapDurumunuDogrula(kaynakNo, "ACTIVE", 1000.0);
    }

    // IT-55: Transfer gunluk cekim limitinden bagimsizdir - R-4.8
    @Test
    void transfer_gunlukLimittenBagimsiz_200Donmeli() throws Exception {
        String kaynakNo = hesapOlustur("STANDARD", 15000.0);
        String hedefNo = hesapOlustur("STANDARD", 500.0);

        mockMvc.perform(post("/api/accounts/{no}/withdraw", kaynakNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 4000.0}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(11000.0));

        transferBasarili(kaynakNo, hedefNo, 6000.0);

        hesapDurumunuDogrula(kaynakNo, "ACTIVE", 5000.0);
        hesapDurumunuDogrula(hedefNo, "ACTIVE", 6500.0);

        mockMvc.perform(post("/api/accounts/{no}/withdraw", kaynakNo)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount": 1000.0}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(4000.0));

        hesapDurumunuDogrula(kaynakNo, "ACTIVE", 4000.0);
        hesapDurumunuDogrula(hedefNo, "ACTIVE", 6500.0);
    }

        // Yardimci metot: Belirtilen tutarla parasal islem yapar.
    private ResultActions parasalIslemIstegi(String hesapNo,
                                            String islem,
                                            double tutar) throws Exception {
        String istek = """
                {"amount": %s}
                """.formatted(tutar);

        return mockMvc.perform(
                        post("/api/accounts/{no}/{islem}", hesapNo, islem)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(istek));
    }

    // IT-56: Bos islem gecmisi - R-9.4
    @Test
    void history_bosIslemGecmisi_200Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        mockMvc.perform(get("/api/accounts/{no}/transactions", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));

        mockMvc.perform(get("/api/transactions/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));
    }

    // IT-57: Islem siralamasi ve hesap izolasyonu - R-9.2, R-9.3
    @Test
    void history_islemlerDogruSiralanmali() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);
        String digerNo = hesapOlustur("STANDARD", 500.0);

        parasalIslemIstegi(hesapNo, "deposit", 500.0)
                .andExpect(status().isOk());

        parasalIslemIstegi(hesapNo, "withdraw", 200.0)
                .andExpect(status().isOk());

        parasalIslemIstegi(digerNo, "deposit", 100.0)
                .andExpect(status().isOk());

        String[] yollar = {
            "/api/accounts/{no}/transactions",
            "/api/transactions/{no}"
        };

        for (String yol : yollar) {
            mockMvc.perform(get(yol, hesapNo))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.length()").value(2))
                    .andExpect(jsonPath("$[0].accountNumber").value(hesapNo))
                    .andExpect(jsonPath("$[0].type").value("WITHDRAWAL"))
                    .andExpect(jsonPath("$[0].amount").value(200.0))
                    .andExpect(jsonPath("$[0].balanceAfter").value(1300.0))
                    .andExpect(jsonPath("$[0].status").value("SUCCESS"))
                    .andExpect(jsonPath("$[0].timestamp").isNotEmpty())
                    .andExpect(jsonPath("$[1].accountNumber").value(hesapNo))
                    .andExpect(jsonPath("$[1].type").value("DEPOSIT"))
                    .andExpect(jsonPath("$[1].amount").value(500.0))
                    .andExpect(jsonPath("$[1].balanceAfter").value(1500.0))
                    .andExpect(jsonPath("$[1].status").value("SUCCESS"))
                    .andExpect(jsonPath("$[1].timestamp").isNotEmpty());
        }
    }

    // IT-58: Dondurulmus hesabin islem gecmisi - R-9.4
    @Test
    void history_dondurulmusHesap_200Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        parasalIslemIstegi(hesapNo, "deposit", 250.0)
                .andExpect(status().isOk());

        mockMvc.perform(post("/api/accounts/{no}/freeze", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FROZEN"));

        mockMvc.perform(get("/api/accounts/{no}/transactions", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].type").value("DEPOSIT"))
                .andExpect(jsonPath("$[0].amount").value(250.0))
                .andExpect(jsonPath("$[0].status").value("SUCCESS"));
    }

    // IT-59: Kapali hesabin islem gecmisi - R-9.4
    @Test
    void history_kapaliHesap_200Donmeli() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 0.0);

        durumIslemiBasarili(hesapNo, "close", "CLOSED", 0.0);

        mockMvc.perform(get("/api/accounts/{no}/transactions", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));

        mockMvc.perform(get("/api/transactions/{no}", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    // IT-60: Bulunamayan hesabin islem gecmisi
    @Test
    void history_bulunamayanHesap_404Donmeli() throws Exception {
        mockMvc.perform(get("/api/accounts/0000000000/transactions"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

    // IT-61: Alternatif islem gecmisi endpointi
    @Test
    void history_alternatifEndpointBulunamayan_404Donmeli()
            throws Exception {
        mockMvc.perform(get("/api/transactions/0000000000"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

    // IT-62: Reddedilen para yatirma isleminin kaydi
    @Tag("hata")
    @Test
    void history_basarisizDepositKaydi_olmali() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        parasalIslemIstegi(hesapNo, "deposit", 10001.0)
                .andExpect(status().isUnprocessableEntity());

        hesapDurumunuDogrula(hesapNo, "ACTIVE", 1000.0);

        mockMvc.perform(get("/api/accounts/{no}/transactions", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].accountNumber").value(hesapNo))
                .andExpect(jsonPath("$[0].type").value("DEPOSIT"))
                .andExpect(jsonPath("$[0].amount").value(10001.0))
                .andExpect(jsonPath("$[0].balanceAfter").value(1000.0))
                .andExpect(jsonPath("$[0].status").value("FAILED"));
    }

    // IT-63: Reddedilen para cekme isleminin kaydi
    @Tag("hata")
    @Test
    void history_basarisizWithdrawalKaydi_olmali() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        parasalIslemIstegi(hesapNo, "withdraw", 1500.0)
                .andExpect(status().isUnprocessableEntity());

        hesapDurumunuDogrula(hesapNo, "ACTIVE", 1000.0);

        mockMvc.perform(get("/api/accounts/{no}/transactions", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].accountNumber").value(hesapNo))
                .andExpect(jsonPath("$[0].type").value("WITHDRAWAL"))
                .andExpect(jsonPath("$[0].amount").value(1500.0))
                .andExpect(jsonPath("$[0].balanceAfter").value(1000.0))
                .andExpect(jsonPath("$[0].status").value("FAILED"));
    }

    // IT-64: TDD ile eklenen hesap ozeti ozelliginin kontrolu
    @Test
    void summary_islemToplamlariDogruOlmali() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);
        String hedefNo = hesapOlustur("STANDARD", 500.0);

        parasalIslemIstegi(hesapNo, "deposit", 500.0)
                .andExpect(status().isOk());

        parasalIslemIstegi(hesapNo, "deposit", 250.0)
                .andExpect(status().isOk());

        parasalIslemIstegi(hesapNo, "withdraw", 200.0)
                .andExpect(status().isOk());

        transferBasarili(hesapNo, hedefNo, 100.0);

        parasalIslemIstegi(hedefNo, "deposit", 300.0)
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/accounts/{no}/summary", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalDeposited").value(750.0))
                .andExpect(jsonPath("$.totalWithdrawn").value(200.0))
                .andExpect(jsonPath("$.transactionCount").value(4));

        hesapDurumunuDogrula(hesapNo, "ACTIVE", 1450.0);
    }

    // IT-65: Islemsiz hesabin ozeti
    @Test
    void summary_islemYoksaSifirOlmali() throws Exception {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        mockMvc.perform(get("/api/accounts/{no}/summary", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalDeposited").value(0.0))
                .andExpect(jsonPath("$.totalWithdrawn").value(0.0))
                .andExpect(jsonPath("$.transactionCount").value(0));
    }

    // IT-66: Bulunamayan hesabin ozeti
    @Test
    void summary_bulunamayanHesap_404Donmeli() throws Exception {
        mockMvc.perform(get("/api/accounts/0000000000/summary"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }
    @Test
    void getAllAccounts_desteklenmeyenFormat_406Donmeli() throws Exception {
        mockMvc.perform(get("/api/accounts")
                .accept("application/xml"))
                .andExpect(status().isNotAcceptable());
    }

}