# BIL 002 Dönem Projesi Test Raporu

**Öğrenci Adı:** Tuğba Demirci

**Öğrenci No:** 25010903020

**Tarih:** 12.12.2026

**Kısım 1 Repo URL (BankAccount):** https://github.com/Tugbademirci/bil002-bankaccount-25010903020

**Kısım 2 Repo URL (Selenium + Cucumber):** Henüz oluşturulmadı.

---

## KISIM 1 — BankAccount API Testleri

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


<p align="center">
  <img src="img/Checkstyle-sonucu.png" alt="Checkstyle analiz sonucu" width="750">
</p>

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


<p align="center">
  <img src="img/EP-test-sonuclari.png" alt="EP test sonuçları" width="750">
</p>

Hata kanıtları:

- [EP-02 - Sıfır tutar hatası](img/EP-02-H-01.png)
- [EP-14 - Negatif başlangıç bakiyesi hatası](img/EP-14-H-02.png)



### 2.2 Sınır Değer Analizi Tablosu

Sınır Değer Analizi (Boundary Value Analysis - BVA)
tekniği kullanılarak uygulamanın parasal sınır
değerlerindeki davranışları incelenmiştir.

Testler, Gereksinimler belgesindeki G-1, G-2, G-4,
R-2.2, R-2.4, R-2.5, R-3.4, R-3.5 ve R-3.6
kuralları esas alınarak hazırlanmıştır.

Türk Lirasının en küçük birimi 0,01 TL olduğundan
her sınır için sınırın hemen altındaki, tam sınırdaki
ve sınırın hemen üstündeki değerler test edilmiştir.

Her test için bağımsız bir hesap oluşturulmuş ve
ondalıklı sayı karşılaştırmalarında 0,001 tolerans
kullanılmıştır.

#### 2.2.1 Para Yatırma Sınır Değerleri

Her testte başlangıç bakiyesi 1.000 TL olan
yeni ve ACTIVE durumunda bir hesap oluşturulmuştur.

| Test ID | Değişken | Sınır (TL) | Test Değeri (TL) | Beklenen | Gerçekleşen | Sonuç |
|---|---|---:|---:|---|---|---|
| BVA-01 | Yatırma alt sınırı | 0 | 0 | Reddedilmeli | İstisna fırlatılmadı (H-01) | ✘ |
| BVA-02 | Yatırma alt sınırı | 0 | 0,01 | Bakiye 1.000,01 TL | Bakiye 1.000,01 TL | ✔ |
| BVA-03 | Yatırma alt sınırı | 0 | -0,01 | Ret, bakiye 1.000 TL | Ret, bakiye 1.000 TL | ✔ |
| BVA-04 | STANDARD yatırma limiti | 10.000 | 9.999,99 | Bakiye 10.999,99 TL | Bakiye 10.999,99 TL | ✔ |
| BVA-05 | STANDARD yatırma limiti | 10.000 | 10.000 | Bakiye 11.000 TL | Bakiye 11.000 TL | ✔ |
| BVA-06 | STANDARD yatırma limiti | 10.000 | 10.000,01 | Ret, bakiye 1.000 TL | Ret, bakiye 1.000 TL | ✔ |
| BVA-07 | PREMIUM yatırma limiti | 50.000 | 49.999,99 | Bakiye 50.999,99 TL | Bakiye 50.999,99 TL | ✔ |
| BVA-08 | PREMIUM yatırma limiti | 50.000 | 50.000 | Bakiye 51.000 TL | Bakiye 51.000 TL | ✔ |
| BVA-09 | PREMIUM yatırma limiti | 50.000 | 50.000,01 | Ret, bakiye 1.000 TL | Ret, bakiye 1.000 TL | ✔ |

**Para yatırma testlerinin sonuçları:**

- Toplam test: 9
- Başarılı test: 8
- Başarısız test: 1
- Başarı oranı: %88,89
- Bulgu: H-01

<p align="center">
  <img src="img/BVA-Para-Yatirma-Sonuclari.png" alt="Para yatırma BVA test sonuçları" width="750">
</p>

#### 2.2.2 Para Çekme Sınır Değerleri

Tam bakiye testlerinde 1.000 TL başlangıç bakiyesi
kullanılmıştır. Günlük çekim limiti testlerinde
yetersiz bakiye koşulunun sonucu etkilememesi için
STANDARD hesaplarda 10.000 TL, PREMIUM hesaplarda
30.000 TL başlangıç bakiyesi kullanılmıştır.

STANDARD günlük limit testlerinde önce 1.000 TL,
PREMIUM günlük limit testlerinde önce 5.000 TL
çekilmiştir. İkinci çekim tutarı, günlük toplamı
belirlenen sınır değerine getirecek şekilde seçilmiştir.

| Test ID | Değişken | Sınır (TL) | Test Değeri (TL) | Beklenen | Gerçekleşen | Sonuç |
|---|---|---:|---:|---|---|---|
| BVA-10 | Tam bakiye | 1.000 | 999,99 | Bakiye 0,01 TL | Bakiye 0,01 TL | ✔ |
| BVA-11 | Tam bakiye | 1.000 | 1.000 | Bakiye 0 TL | Yetersiz bakiye hatası (H-03) | ✘ |
| BVA-12 | Tam bakiye | 1.000 | 1.000,01 | Ret, bakiye 1.000 TL | Ret, bakiye 1.000 TL | ✔ |
| BVA-13 | STANDARD günlük toplam | 5.000 | 4.999,99 | Bakiye 5.000,01 TL | Bakiye 5.000,01 TL | ✔ |
| BVA-14 | STANDARD günlük toplam | 5.000 | 5.000 | Bakiye 5.000 TL | Bakiye 5.000 TL | ✔ |
| BVA-15 | STANDARD günlük toplam | 5.000 | 5.000,01 | Ret, bakiye 9.000 TL | Ret, bakiye 9.000 TL | ✔ |
| BVA-16 | PREMIUM günlük toplam | 20.000 | 19.999,99 | Bakiye 10.000,01 TL | Bakiye 10.000,01 TL | ✔ |
| BVA-17 | PREMIUM günlük toplam | 20.000 | 20.000 | Bakiye 10.000 TL | Limit aşımı hatası (H-04) | ✘ |
| BVA-18 | PREMIUM günlük toplam | 20.000 | 20.000,01 | Ret, bakiye 25.000 TL | Ret, bakiye 25.000 TL | ✔ |

**Para çekme testlerinin sonuçları:**

- Toplam test: 9
- Başarılı test: 7
- Assertion başarısızlığı (Failures): 0
- Beklenmeyen istisna (Errors): 2
- Başarı oranı: %77,78
- Bulgular: H-03 ve H-04

<p align="center">
  <img src="img/BVA-Para-Cekme-Sonuclari.png" alt="Para çekme BVA test sonuçları" width="750">
</p>

#### 2.2.3 Test ID ve Test Metodu Eşleştirmesi

Testlerin tamamı AccountServiceBlackBoxTest.java
sınıfında gerçekleştirilmiştir.

| Test ID | Test Metodu | Gereksinim |
|---|---|---|
| BVA-01 | deposit_sifirTL_sinirDegeri | R-2.2 |
| BVA-02 | deposit_birKurus_minimumGecerli | R-2.2, R-2.5 |
| BVA-03 | deposit_bva03_negatifBirKurus_reddedilmeli | R-2.2, G-4 |
| BVA-04 | deposit_bva04_standardLimitAlti_basarili | R-2.4, R-2.5 |
| BVA-05 | deposit_standartMaksimum_10000TL | R-2.4, R-2.5 |
| BVA-06 | deposit_bva06_standardLimitUstu_reddedilmeli | R-2.4, G-4 |
| BVA-07 | deposit_bva07_premiumLimitAlti_basarili | R-2.4, R-2.5 |
| BVA-08 | deposit_bva08_premiumMaksimum_50000TL | R-2.4, R-2.5 |
| BVA-09 | deposit_bva09_premiumLimitUstu_reddedilmeli | R-2.4, G-4 |
| BVA-10 | withdraw_bva10_bakiyeAlti_basarili | R-3.4, R-3.6 |
| BVA-11 | withdraw_tamBakiye_cekilebilmeli | R-3.4, R-3.6 |
| BVA-12 | withdraw_bakiyedenFazla_reddedilmeli | R-3.4, G-4 |
| BVA-13 | withdraw_bva13_standardGunlukLimitAlti | R-3.5, R-3.6 |
| BVA-14 | withdraw_bva14_standardGunlukLimitTam | R-3.5, R-3.6 |
| BVA-15 | withdraw_bva15_standardGunlukLimitUstu | R-3.5, G-4 |
| BVA-16 | withdraw_bva16_premiumGunlukLimitAlti | R-3.5, R-3.6 |
| BVA-17 | withdraw_bva17_premiumGunlukLimitTam | R-3.5, R-3.6 |
| BVA-18 | withdraw_bva18_premiumGunlukLimitUstu | R-3.5, G-4 |

#### 2.2.4 Genel BVA Test Sonuçları

| Ölçüt | Sonuç |
|---|---|
| Test tarihi | 12.12.2026 |
| Toplam test sayısı | 18 |
| Başarılı test | 15 |
| Assertion başarısızlığı (Failures) | 1 |
| Beklenmeyen istisna (Errors) | 2 |
| Atlanan test (Skipped) | 0 |
| Başarı oranı | %83,33 |
| Maven sonucu | BUILD FAILURE |

<p align="center">
  <img src="img/BVA-Genel-Test-Sonuclari.png" alt="18 BVA testinin genel sonuçları" width="750">
</p>

#### 2.2.5 Hata Etiketli Testler Hariç Test Sonuçları

Uygulamadaki gereksinim ihlallerini tespit eden
BVA-01, BVA-11 ve BVA-17 testleri @Tag("hata")
ile işaretlenmiştir.

Bu testler excludedGroups=hata parametresi ile
hariç tutulmuş ve diğer BVA testleri yeniden
çalıştırılmıştır.

| Ölçüt | Sonuç |
|---|---|
| Çalıştırılan test | 15 |
| Başarılı test | 15 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Başarı oranı | %100 |
| Toplam çalışma süresi | 15,531 saniye |
| Maven sonucu | BUILD SUCCESS |

<p align="center">
  <img src="img/BVA-Basarili-Test-Sonuclari.png" alt="Hata etiketleri hariç BVA test sonuçları" width="750">
</p>

#### 2.2.6 Değerlendirme

Sınır Değer Analizi sonucunda üç farklı gereksinim
ihlali gözlemlenmiştir. EP tekniğiyle daha önce
tespit edilen H-01 numaralı hata BVA tekniğiyle
yeniden doğrulanmıştır.

H-03 ve H-04 numaralı iki yeni hata tespit edilmiştir.
Bakiyenin tamamının çekilemediği ve PREMIUM
hesaplarda günlük çekim limitinin tam sınırında
işlemin hatalı biçimde reddedildiği görülmüştür.

Hata etiketli testler hariç tutulduğunda kalan
15 BVA testinin tamamı başarılı olmuştur.

Bu testlerde parasal sınırlar, bakiye ve hesap
durumu doğrulanmıştır. İşlem geçmişi kayıtları ve
HTTP durum kodları ayrı testlerde ele alınacaktır.

Uygulamanın mevcut kaynak kodunda herhangi bir
değişiklik yapılmamıştır.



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

### 8.1 Pipeline Çalışma Sonuçları

Projede sürekli entegrasyon işlemleri GitHub Actions
üzerinden gerçekleştirilmektedir. Pipeline yapılandırması
.github/workflows/ci.yml dosyasında bulunmaktadır.

Denklik sınıfı testleri ve Checkstyle analizinin
tamamlanmasının ardından yapılan push işlemi ile
pipeline otomatik olarak çalıştırılmıştır.

| Özellik | Değer |
|---|---|
| Çalışma adı | BIL002 CI Pipeline #2 |
| Commit | bae7e9a |
| Dal | main |
| Çalışma tarihi | 12.12.2026 |
| Tetikleyici | Push |
| Toplam çalışma süresi | 47 saniye |
| Checkstyle ihlal sayısı | 0 |
| Genel pipeline sonucu | Success |

<p align="center">
<img src="img/CI-Pipeline-Success.png" alt="Başarılı CI/CD Pipeline" width="750">
</p>

### 8.2 Hata Etiketli Testlerin Sonuçları

Kasıtlı hataları tespit eden testler @Tag("hata")
etiketi ile işaretlenmiştir.

Pipeline içerisinde bu testler aşağıdaki komut ile
ayrı olarak çalıştırılmıştır:

`mvn -B test -Dgroups=hata`

| Ölçüt | Sonuç |
|---|---|
| Çalıştırılan hata testi | 2 |
| Başarısız test (Failures) | 2 |
| Çalışma hatası (Errors) | 0 |
| Atlanan test (Skipped) | 0 |
| Maven sonucu | BUILD FAILURE |

| Hata No | Test ID | Test Metodu | Sonuç |
|---|---|---|---|
| H-01 | EP-02 | deposit_sifirMiktar_reddedilmeli | Beklenen başarısızlık |
| H-02 | EP-14 | createAccount_ep14_negatifBakiye_reddedilmeli | Beklenen başarısızlık |

<p align="center">
<img src="img/CI-Hata-Testleri.png" alt="Hata etiketli testlerin CI sonuçları" width="750">
</p>

### 8.3 Oluşturulan Pipeline Raporları

| Rapor | Durum |
|---|---|
| checkstyle-report | Oluşturuldu |
| jacoco-report | Oluşturuldu |
| surefire-reports | Oluşturuldu |

### 8.4 Değerlendirme

Yerel ortamda tespit edilen H-01 ve H-02 numaralı
hatalar GitHub Actions ortamında da doğrulanmıştır.

Hata etiketli testlerin başarısız olması beklenen
bir durumdur. Bu testlerin başarısızlığı genel
pipeline sonucunu olumsuz etkilememiştir.

Pipeline genel sonucu Success olarak tamamlanmıştır.
Mevcut uygulama kaynak kodunda ve CI/CD yapılandırmasında
herhangi bir değişiklik yapılmamıştır.

Bu sonuçlar EP testlerinin tamamlandığı ara commit'e
aittir. Nihai proje tamamlandığında CI/CD sonuçları
güncellenecektir.

---

## 9. Bulunan Hatalar

| Hata No | Açıklama | Hangi Teknikle Bulundu | Etki Seviyesi |
|---|---|---|---|
| H-01 | Sıfır TL para yatırma işleminin reddedilmemesi | EP, BVA | Orta |
| H-02 | Negatif başlangıç bakiyesiyle hesap açma işleminin reddedilmemesi | EP | Yüksek |
| H-03 | Bakiyenin tamamının çekilememesi | BVA | Orta |
| H-04 | PREMIUM günlük çekim limitinin tam sınırında işlemin reddedilmesi | BVA | Orta |

### 9.1 H-01 — Sıfır Tutar Kontrolü Hatası

| Alan | Açıklama |
|------|----------|
| Hata No | H-01 |
| İhlal edilen gereksinim | R-2.2 |
| Test ID | EP-02, BVA-01 |
| Test tekniği | Denklik sınıfı bölümleme (EP), Sınır Değer Analizi (BVA) |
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


<p align="center">
  <img src="img/EP-02-H-01.png" alt="H-01 hata kanıtı" width="750">
</p>


#### BVA ile Yeniden Doğrulama

H-01 numaralı hata, BVA-01 testi ile sınır değer
analizi kapsamında yeniden doğrulanmıştır.

Yakalayan ek test:
`AccountServiceBlackBoxTest.deposit_sifirTL_sinirDegeri`

Test, `@Tag("hata")` etiketiyle işaretlenmiştir.

[İlgili BVA test kanıtı](img/BVA-Para-Yatirma-Sonuclari.png)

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


<p align="center">
  <img src="img/EP-14-H-02.png" alt="H-02 hata kanıtı" width="550">
</p>


### 9.3 H-03 — Tam Bakiye Çekim Hatası

| Alan | Açıklama |
|---|---|
| Hata No | H-03 |
| Açıklama | Hesap bakiyesinin tamamı çekilmek istendiğinde işlem hatalı biçimde reddedilmektedir. |
| İhlal edilen gereksinim | R-3.4 |
| Test ID | BVA-11 |
| Yakalayan test | `AccountServiceBlackBoxTest.withdraw_tamBakiye_cekilebilmeli` |
| Hangi teknikle bulundu | Sınır Değer Analizi (BVA) |
| Etki seviyesi | Orta |
| Hata etiketi | @Tag("hata") |
| Beklenen davranış | 1.000 TL çekilebilmeli ve bakiye 0 TL olmalıdır. |
| Gerçekleşen davranış | Yetersiz bakiye istisnası fırlatılmış ve işlem reddedilmiştir. |

**Yeniden üretme adımları:**

1. Başlangıç bakiyesi 1.000 TL olan STANDARD hesap oluşturulur.
2. Hesaptan tam 1.000 TL çekilmek istenir.
3. İşlemin başarılı olması ve bakiyenin sıfırlanması beklenir.
4. Uygulamanın yetersiz bakiye istisnası fırlattığı gözlemlenir.

**Alınan hata mesajı:**

`InsufficientBalanceException: Yetersiz bakiye`

**Etki değerlendirmesi:**

Müşteri, hesabında yeterli bakiye bulunmasına rağmen
bakiyesinin tamamını tek işlemde çekememektedir.
Hata, bakiye sınırındaki yanlış davranış nedeniyle
Orta seviyede değerlendirilmiştir.

**Hata kanıtı:**

[Para çekme BVA test sonuçları — BVA-11](img/BVA-Para-Cekme-Sonuclari.png)

### 9.4 H-04 — PREMIUM Günlük Çekim Limiti Hatası

| Alan | Açıklama |
|---|---|
| Hata No | H-04 |
| Açıklama | PREMIUM hesabın günlük çekim toplamı tam 20.000 TL olduğunda işlem hatalı biçimde reddedilmektedir. |
| İhlal edilen gereksinim | R-3.5 ve Gereksinimler Bölüm 3 |
| Test ID | BVA-17 |
| Yakalayan test | `AccountServiceBlackBoxTest.withdraw_bva17_premiumGunlukLimitTam` |
| Hangi teknikle bulundu | Sınır Değer Analizi (BVA) |
| Etki seviyesi | Orta |
| Hata etiketi | @Tag("hata") |
| Beklenen davranış | İkinci çekim kabul edilmeli, günlük toplam 20.000 TL ve kalan bakiye 10.000 TL olmalıdır. |
| Gerçekleşen davranış | İkinci çekimde günlük limit aşımı istisnası fırlatılmıştır. |

**Yeniden üretme adımları:**

1. Başlangıç bakiyesi 30.000 TL olan PREMIUM hesap oluşturulur.
2. Hesaptan 5.000 TL çekilir.
3. Aynı gün içerisinde 15.000 TL daha çekilmek istenir.
4. Günlük çekim toplamının 20.000 TL olması beklenir.
5. Uygulamanın ikinci çekimi reddettiği gözlemlenir.

**Alınan hata mesajı:**

`LimitExceededException: Günlük çekim limiti aşıldı: 20000.0 TL`

**Etki değerlendirmesi:**

PREMIUM hesap sahibi, günlük çekim limitini aşmadığı
halde tanımlanan limitin tamamını kullanamamaktadır.
Hata, günlük limit sınırındaki yanlış davranış nedeniyle
Orta seviyede değerlendirilmiştir.

**Hata kanıtı:**

[Para çekme BVA test sonuçları — BVA-17](img/BVA-Para-Cekme-Sonuclari.png)

---



---

## 10. Sonuç ve Değerlendirme


---

## KISIM 2 — Selenium + Cucumber (Web Otomasyonu)

### K2.1 Seçilen Uygulama

- **Site / uygulama:**
- **Neden seçildi:**
- **Test edilen akışlar (en az 2):**

### K2.2 Senaryo Tablosu

| Feature Dosyası | Senaryo Sayısı | Pozitif/Negatif | Scenario Outline? | Kısa Açıklama |
|---|---|---|---|---|
| | | | | |

### K2.3 Page Object Model Yapısı

| Page Sınıfı | Sorumluluğu (hangi sayfa/eleman) |
|---|---|
| | |

### K2.4 Bekleme (Wait) Stratejisi

(Nerede WebDriverWait / ExpectedConditions kullanıldı?)

### K2.5 Karşılaşılan Sorunlar ve Çözümler

(Kırılgan locator, dinamik içerik, zamanlama vb.)

### K2.6 Çalıştırma Sonucu

(mvn test çıktısı veya Cucumber HTML raporu ekran görüntüsü)

