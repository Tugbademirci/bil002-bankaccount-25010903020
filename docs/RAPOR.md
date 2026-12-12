# BIL 002 Dönem Projesi Test Raporu

**Öğrenci Adı:** Tuğba Demirci
**Öğrenci No:** 25010903020
**Tarih:** 12.12.2026
**Kısım 1 Repo URL (BankAccount):** https://github.com/Tugbademirci/bil002-bankaccount-25010903020

---

## 1. Statik Test Sonuçları
(SonarQube / Checkstyle bulguları)

### 1.1 Checkstyle Analizi

Projenin kodlama standartlarına uygunluğunu incelemek
amacıyla Checkstyle aracı kullanılmıştır. Denetim,
proje içerisinde bulunan checkstyle.xml yapılandırma
dosyasındaki kurallar esas alınarak gerçekleştirilmiştir.

Analiz için aşağıdaki Maven komutu kullanılmıştır:

`mvn checkstyle:check`

| # | Araç | Dosya:Satır | Kural / Bulgu | Önem | Yorum |
|---|------|-------------|---------------|------|-------|
| - | Checkstyle | - | Kural ihlali tespit edilmedi | - | Denetlenen kodlarda 0 ihlal bulundu. |

#### Checkstyle Analiz Sonuçları

- Analiz tarihi: 12.12.2026
- Checkstyle sürümü: 10.17.0
- Maven Checkstyle Plugin sürümü: 3.4.0
- Tespit edilen ihlal sayısı: 0
- Toplam işlem süresi: 36.191 saniye
- Maven sonucu: BUILD SUCCESS

#### Değerlendirme

Checkstyle denetimi başarıyla tamamlanmış ve mevcut
yapılandırma kapsamında herhangi bir kural ihlali
tespit edilmemiştir.

Bu sonuç, denetlenen kodların belirlenen kodlama
standartlarına uygun olduğunu göstermektedir.
Ancak uygulamanın işlevsel olarak hatasız olduğunu
göstermemektedir.

![Checkstyle analiz sonucu](img/Checkstyle-sonucu.png)

---

## 2. Kara Kutu Test Vakaları


### 2.1 Denklik Sınıfı Tablosu

Denklik sınıfı bölümleme tekniği kapsamında sistemin
girdi değerleri geçerli ve geçersiz sınıflara ayrılmıştır.
Test vakaları GEREKSINIMLER.md belgesi esas alınarak,
uygulamanın kaynak kodu incelenmeden tasarlanmıştır.

Para yatırma tutarı, hesap durumu, hesap türü, hesap
sahibi adı ve başlangıç bakiyesi için toplam 16 test
senaryosu hazırlanmıştır.

| Test ID | Giriş | Beklenen | Gerçekleşen | Sonuç |
|---------|-------|----------|-------------|-------|
| EP-01 | STANDARD, ACTIVE, bakiye 1000 TL, yatırma 250 TL | R-2.5: Bakiye 1250 TL olmalı | Bakiye 1250 TL oldu | ✔ |
| EP-02 | STANDARD, ACTIVE, bakiye 1000 TL, yatırma 0 TL | R-2.2: İşlem reddedilmeli | İstisna fırlatılmadı | ✘ (H-01) |
| EP-03 | ACTIVE, bakiye 1000 TL, yatırma -150 TL | R-2.2, G-4: İşlem reddedilmeli, bakiye ve durum korunmalı | İstisna fırlatıldı, bakiye 1000 TL ve durum ACTIVE kaldı | ✔ |
| EP-04 | FROZEN, bakiye 1000 TL, yatırma 250 TL | R-2.3, G-4: İşlem reddedilmeli, bakiye ve durum korunmalı | İstisna fırlatıldı, bakiye 1000 TL ve durum FROZEN kaldı | ✔ |
| EP-05 | CLOSED, bakiye 0 TL, yatırma 250 TL | R-2.3, G-4: İşlem reddedilmeli, bakiye ve durum korunmalı | İstisna fırlatıldı, bakiye 0 TL ve durum CLOSED kaldı | ✔ |
| EP-06 | STANDARD hesap türü, bakiye 1000 TL | R-1.2, R-1.6: STANDARD ve ACTIVE hesap oluşturulmalı | Beklenen tür, bakiye ve durum doğrulandı | ✔ |
| EP-07 | PREMIUM hesap türü, bakiye 1000 TL | R-1.2, R-1.6: PREMIUM ve ACTIVE hesap oluşturulmalı | Beklenen tür, bakiye ve durum doğrulandı | ✔ |
| EP-08 | GOLD hesap türü | R-1.2: İşlem reddedilmeli | İstisna fırlatıldı | ✔ |
| EP-09 | standard hesap türü | R-1.2: İşlem reddedilmeli | İstisna fırlatıldı | ✔ |
| EP-10 | null hesap türü | R-1.2: İşlem reddedilmeli | İstisna fırlatıldı | ✔ |
| EP-11 | Boş hesap sahibi adı | R-1.1: İşlem reddedilmeli | İstisna fırlatıldı | ✔ |
| EP-12 | null hesap sahibi adı | R-1.1: İşlem reddedilmeli | İstisna fırlatıldı | ✔ |
| EP-13 | Yalnızca boşluk içeren hesap sahibi adı | R-1.1: İşlem reddedilmeli | İstisna fırlatıldı | ✔ |
| EP-14 | STANDARD, başlangıç bakiyesi -500 TL | R-1.4: İşlem reddedilmeli | İstisna fırlatılmadı | ✘ (H-02) |
| EP-15 | STANDARD, başlangıç bakiyesi null | R-1.3, R-1.6: Bakiye 0 TL ve durum ACTIVE olmalı | Bakiye 0 TL ve durum ACTIVE oldu | ✔ |
| EP-16 | STANDARD, başlangıç bakiyesi 0 TL | R-1.4, R-1.6: Hesap oluşturulmalı ve ACTIVE olmalı | Bakiye 0 TL ve durum ACTIVE oldu | ✔ |

#### Test ID ve Test Metodu Eşleştirmesi

Test sınıfı: `AccountServiceBlackBoxTest.java`

| Test ID | Test Metodu | Gereksinim |
|---------|-------------|------------|
| EP-01 | `deposit_gecerliMiktar_basarili` | R-2.5 |
| EP-02 | `deposit_sifirMiktar_reddedilmeli` | R-2.2 |
| EP-03 | `deposit_negatifMiktar_reddedilmeli` | R-2.2, G-4 |
| EP-04 | `deposit_dondurulmusHesap_reddedilmeli` | R-2.3, G-4 |
| EP-05 | `deposit_kapaliHesap_reddedilmeli` | R-2.3, G-4 |
| EP-06 | `createAccount_ep06_standard_basarili` | R-1.2, R-1.6 |
| EP-07 | `createAccount_ep07_premium_basarili` | R-1.2, R-1.6 |
| EP-08 | `createAccount_ep08_gecersizTur_reddedilmeli` | R-1.2 |
| EP-09 | `createAccount_ep09_kucukHarf_reddedilmeli` | R-1.2 |
| EP-10 | `createAccount_ep10_nullTur_reddedilmeli` | R-1.2 |
| EP-11 | `createAccount_ep11_bosAd_reddedilmeli` | R-1.1 |
| EP-12 | `createAccount_ep12_nullAd_reddedilmeli` | R-1.1 |
| EP-13 | `createAccount_ep13_boslukluAd_reddedilmeli` | R-1.1 |
| EP-14 | `createAccount_ep14_negatifBakiye_reddedilmeli` | R-1.4 |
| EP-15 | `createAccount_ep15_nullBakiye_sifirOlmali` | R-1.3, R-1.6 |
| EP-16 | `createAccount_ep16_sifirBakiye_basarili` | R-1.4, R-1.6 |

#### Denklik Sınıfı Test Sonuçlarının Değerlendirilmesi

- Toplam test senaryosu: 16
- Başarılı test sayısı: 14
- Başarısız test sayısı: 2
- Test başarı oranı: %87,5

EP-02 ve EP-14 testleri uygulamadaki gereksinim
ihlallerini ortaya çıkarmıştır. Bu testler `@Tag("hata")`
ile etiketlenmiş ve uygulamanın mevcut kaynak koduna
müdahale edilmemiştir.

Hata etiketli iki test hariç tutularak gerçekleştirilen
son çalıştırmada 14 testin tamamı başarıyla geçmiştir.

![EP test sonuçları](img/EP-test-sonuclari.png)

Hata kanıtları:

- [EP-02 - Sıfır tutar hatası](img/EP-02-H-01.png)
- [EP-14 - Negatif başlangıç bakiyesi hatası](img/EP-14-H-02.png)

### 2.2 Sınır Değer Analizi Tablosu

| Test ID | Değişken | Sınır | Test Değeri | Beklenen | Gerçekleşen | Sonuç |
|---------|----------|-------|-------------|----------|-------------|-------|
| BVA-01 | | | | | | ✔ / ✘ |

### 2.3 Karar Tablosu

| Koşul / Eylem | K1 | K2 | K3 | K4 | ... |
|---------------|----|----|----|----|-----|
| **Koşul:** | | | | | |
| **Eylem:** | | | | | |
| Test ID | | | | | |
| Sonuç | | | | | |

### 2.4 Durum Geçiş Tablosu

| Test ID | Başlangıç Durumu | Olay | Beklenen Durum | Gerçekleşen Durum | Sonuç |
|---------|------------------|------|----------------|-------------------|-------|
| ST-01 | | | | | ✔ / ✘ |

---

## 3. Beyaz Kutu Test Sonuçları
(JaCoCo ekran görüntüsü ve açıklama)

- Branch Coverage: %
- Statement Coverage: %

| Metot | Dal (koşul) | Test Metodu | Kapsandı mı? |
|-------|-------------|-------------|--------------|
| | | | |

---

## 4. TDD Uygulaması
(Hangi özellik için, nasıl uygulandı)

- **Özellik:**
- **Kırmızı (Red):** Yazılan başarısız test ve hata çıktısı
- **Yeşil (Green):** Testi geçiren en küçük kod değişikliği
- **Yeniden düzenleme (Refactor):** Yapılan iyileştirme
- **İlgili commit'ler:**

---

## 5. BDD Senaryoları
(Feature dosyalarının listesi ve açıklamaları)

| Feature Dosyası | Senaryo Sayısı | Açıklama | Sonuç |
|-----------------|----------------|----------|-------|
| | | | |

---

## 6. Entegrasyon ve API Testleri
(Postman koleksiyonu özeti)

| Test ID | Metot | Endpoint | Beklenen Kod | Gerçekleşen Kod | Sonuç |
|---------|-------|----------|--------------|-----------------|-------|
| API-01 | | | | | ✔ / ✘ |

---

## 7. Performans Testi Sonuçları
(JMeter raporu özeti, grafik)

| Senaryo | Kullanıcı Sayısı | Ort. Yanıt Süresi (ms) | 90p (ms) | Throughput (istek/sn) | Hata % |
|---------|------------------|------------------------|----------|-----------------------|--------|
| | | | | | |

---

## 8. CI/CD Pipeline
(GitHub Actions ekran görüntüsü)

---

## 9. Bulunan Hatalar

| Hata No | Açıklama | Hangi Teknikle Bulundu | Etki Seviyesi |
|---------|----------|------------------------|---------------|
| H-01 | Sıfır TL para yatırma işleminin reddedilmemesi | EP | Orta |
| H-02 | Negatif başlangıç bakiyesiyle hesap açma işleminin reddedilmemesi | EP | Yüksek |

### 9.1 H-01 — Sıfır Tutar Kontrolü Hatası

| Alan | Açıklama |
|------|----------|
| Hata No | H-01 |
| İhlal edilen gereksinim | R-2.2 |
| Test ID | EP-02 |
| Test tekniği | Denklik sınıfı bölümleme (EP) |
| Etki seviyesi | Orta |
| Yakalayan test | `AccountServiceBlackBoxTest.deposit_sifirMiktar_reddedilmeli` |
| Beklenen davranış | Sıfır TL para yatırma işlemi reddedilmelidir. |
| Gerçekleşen davranış | İşlem sırasında herhangi bir istisna fırlatılmamıştır. |
| Test sonucu | Başarısız (FAILURE) |

#### Yeniden Üretme Adımları

1. STANDARD türünde, başlangıç bakiyesi 1000 TL olan bir hesap oluşturulur.
2. Hesap ACTIVE durumundayken deposit metodu 0.0 TL tutarıyla çağrılır.
3. İşlemin reddedilip reddedilmediği kontrol edilir.
4. Beklenen istisnanın fırlatılmadığı gözlemlenir.

#### Hata Mesajı

`Expected java.lang.RuntimeException to be thrown, but nothing was thrown.`

#### Değerlendirme

R-2.2 gereksinimine göre para yatırma tutarı kesinlikle
sıfırdan büyük olmalıdır. Uygulama sıfır tutar için
beklenen reddetme davranışını göstermemektedir.

Sınır değerde yanlış davranış görülmesi nedeniyle
hata Orta seviyede sınıflandırılmıştır.

İlgili test `@Tag("hata")` ile etiketlenmiştir.
Uygulamanın kaynak koduna müdahale edilmemiştir.

![H-01 hata kanıtı](img/EP-02-H-01.png)

### 9.2 H-02 — Negatif Başlangıç Bakiyesi Kontrolü Hatası

| Alan | Açıklama |
|------|----------|
| Hata No | H-02 |
| İhlal edilen gereksinim | R-1.4 |
| Test ID | EP-14 |
| Test tekniği | Denklik sınıfı bölümleme (EP) |
| Etki seviyesi | Yüksek |
| Yakalayan test | `AccountServiceBlackBoxTest.createAccount_ep14_negatifBakiye_reddedilmeli` |
| Beklenen davranış | Negatif başlangıç bakiyesiyle hesap oluşturma işlemi reddedilmelidir. |
| Gerçekleşen davranış | Negatif başlangıç bakiyesiyle yapılan hesap oluşturma çağrısında istisna fırlatılmamıştır. |
| Test sonucu | Başarısız (FAILURE) |

#### Yeniden Üretme Adımları

1. Geçerli bir hesap sahibi adı belirlenir.
2. Hesap türü STANDARD olarak seçilir.
3. Başlangıç bakiyesi -500.0 TL olarak belirlenir.
4. createAccount metodu belirtilen değerlerle çağrılır.
5. Beklenen istisnanın fırlatılmadığı gözlemlenir.

#### Hata Mesajı

`Expected java.lang.RuntimeException to be thrown, but nothing was thrown.`

#### Değerlendirme

R-1.4 gereksinimine göre negatif başlangıç bakiyesi
reddedilmelidir. Uygulama bu giriş için beklenen
reddetme davranışını göstermemektedir.

Bir iş kuralının atlanması nedeniyle hata Yüksek
seviyede sınıflandırılmıştır.

İlgili test `@Tag("hata")` ile etiketlenmiştir.
Uygulamanın kaynak koduna müdahale edilmemiştir.

![H-02 hata kanıtı](img/EP-14-H-02.png)

---

## 10. Sonuç ve Değerlendirme
