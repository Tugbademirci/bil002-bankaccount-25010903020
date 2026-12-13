# BIL 002 Dönem Projesi Test Raporu

**Öğrenci Adı:** Tuğba Demirci

**Öğrenci No:** 25010903020

**Tarih:** 13.12.2026

**Kısım 1 Repo URL (BankAccount):** https://github.com/Tugbademirci/bil002-bankaccount-25010903020

**Kısım 2 Repo URL (Selenium + Cucumber):** https://github.com/Tugbademirci/bil002-selenium-25010903020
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

Karar tablosu testi (Decision Table Testing - DT)
tekniği kullanılarak birden fazla koşulun birlikte
değerlendirildiği işlemler test edilmiştir.

Transfer kuralları, hesap türüne bağlı para yatırma
limitleri ve günlük para çekme limitleri için üç
ayrı karar tablosu hazırlanmıştır.

Test vakaları Gereksinimler belgesindeki iş kuralları
esas alınarak tasarlanmıştır.

#### 2.3.1 Transfer Karar Tablosu

Transfer işlemleri R-4.3, R-4.4, R-4.5, R-4.6,
G-4 ve G-5 gereksinimleri kapsamında incelenmiştir.

Bütün testlerde transfer tutarı 250 TL olarak
belirlenmiştir.

Kısaltmalar:

- A: ACTIVE
- F: FROZEN
- C: CLOSED
- E: Evet
- H: Hayır
- ✔: Başarılı test
- ✘: Başarısız test

| Koşul / Eylem | K1 | K2 | K3 | K4 | K5 | K6 | K7 |
|---|---|---|---|---|---|---|---|
| Kaynak hesap durumu | A | F | A | A | C | A | A |
| Hedef hesap durumu | A | A | F | A | A | C | A |
| Aynı hesap mı? | H | H | H | E | H | H | H |
| Kaynak bakiye yeterli mi? | E | E | E | E | H | E | H |
| Transfer kabul edilmeli | X | - | - | - | - | - | - |
| Transfer reddedilmeli | - | X | X | X | X | X | X |
| Test ID | DT-01 | DT-02 | DT-03 | DT-04 | DT-05 | DT-06 | DT-07 |
| Sonuç | ✔ | ✔ | ✘ | ✘ | ✔ | ✘ | ✔ |

**Transfer testlerinin ayrıntılı sonuçları:**

| Test ID | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|
| DT-01 | Kaynak ve hedef bakiye 750 TL olmalı | Her iki bakiye 750 TL oldu | ✔ |
| DT-02 | Dondurulmuş kaynak hesap nedeniyle ret | İşlem reddedildi, hesap bilgileri korundu | ✔ |
| DT-03 | Dondurulmuş hedef hesap nedeniyle ret | İstisna fırlatılmadı (H-05) | ✘ |
| DT-04 | Aynı hesaba transfer reddedilmeli | İstisna fırlatılmadı (H-06) | ✘ |
| DT-05 | Kapalı kaynak hesaptan transfer reddedilmeli | İşlem reddedildi, hesap bilgileri korundu | ✔ |
| DT-06 | Kapalı hedef hesaba transfer reddedilmeli | İstisna fırlatılmadı (H-05) | ✘ |
| DT-07 | Yetersiz bakiye nedeniyle ret | İşlem reddedildi, hesap bilgileri korundu | ✔ |

DT-05 senaryosunda kapalı kaynak hesabın bakiyesi
sıfır olduğundan yetersiz bakiye koşulu da mevcuttur.
Bu nedenle test, işlemin reddedildiğini doğrulamakta
ancak reddin yalnızca hesap durumundan kaynaklandığını
kanıtlamamaktadır.

**Transfer test sonuçları:**

- Toplam test: 7
- Başarılı test: 4
- Başarısız test: 3
- Başarı oranı: %57,14
- Bulgular: H-05 ve H-06

<p align="center">
  <img src="img/DT-Transfer-Test-Sonuclari.png" alt="Transfer karar tablosu test sonuçları" width="750">
</p>

Hata etiketli üç test hariç tutulduğunda kalan
dört transfer testinin tamamı başarılı olmuştur.

<p align="center">
  <img src="img/DT-Transfer-Basarili-Test-Sonuclari.png" alt="Başarılı transfer testleri" width="750">
</p>

#### 2.3.2 Para Yatırma Limitleri Karar Tablosu

R-2.4 gereksinimine göre STANDARD hesaplarda tek
seferlik para yatırma limiti 10.000 TL, PREMIUM
hesaplarda ise 50.000 TL'dir.

Her testte başlangıç bakiyesi 1.000 TL olan
yeni bir ACTIVE hesap oluşturulmuştur.

STD: STANDARD, PRE: PREMIUM.

| Koşul / Eylem | K1 | K2 | K3 | K4 | K5 | K6 |
|---|---|---|---|---|---|---|
| Hesap türü | STD | STD | STD | PRE | PRE | PRE |
| Tutar (TL) | 5.000 | 20.000 | 60.000 | 5.000 | 20.000 | 60.000 |
| İşlem kabul edilmeli | X | - | - | X | X | - |
| İşlem reddedilmeli | - | X | X | - | - | X |
| Test ID | DT-08 | DT-09 | DT-10 | DT-11 | DT-12 | DT-13 |
| Sonuç | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ |

| Test ID | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|
| DT-08 | Bakiye 6.000 TL | Bakiye 6.000 TL | ✔ |
| DT-09 | Limit aşımı, bakiye 1.000 TL | Limit aşımı, bakiye 1.000 TL | ✔ |
| DT-10 | Limit aşımı, bakiye 1.000 TL | Limit aşımı, bakiye 1.000 TL | ✔ |
| DT-11 | Bakiye 6.000 TL | Bakiye 6.000 TL | ✔ |
| DT-12 | Bakiye 21.000 TL | Bakiye 21.000 TL | ✔ |
| DT-13 | Limit aşımı, bakiye 1.000 TL | Limit aşımı, bakiye 1.000 TL | ✔ |

Reddedilen işlemlerde LimitExceededException
istisnasının fırlatıldığı, bakiyenin ve hesap
durumunun korunduğu doğrulanmıştır.

DT-09 ve DT-12 testlerinde aynı tutarın farklı
hesap türlerine uygulanmasıyla hesap türünün
işlem sonucuna etkisi doğrulanmıştır.

Altı para yatırma limit testinin tamamı başarılıdır.

#### 2.3.3 Günlük Para Çekme Limitleri Karar Tablosu

R-3.5 gereksinimine göre STANDARD hesaplarda günlük
para çekme limiti 5.000 TL, PREMIUM hesaplarda
20.000 TL'dir.

Her testte başlangıç bakiyesi 40.000 TL olan yeni
bir ACTIVE hesap oluşturulmuştur.

İlk işlemde 1.000 TL çekilmiş, ikinci işlemde ise
günlük toplamı hedeflenen değere ulaştıracak tutar
kullanılmıştır.

| Koşul / Eylem | K1 | K2 | K3 | K4 | K5 | K6 |
|---|---|---|---|---|---|---|
| Hesap türü | STD | STD | STD | PRE | PRE | PRE |
| İlk çekim (TL) | 1.000 | 1.000 | 1.000 | 1.000 | 1.000 | 1.000 |
| İkinci çekim (TL) | 2.000 | 9.000 | 24.000 | 2.000 | 9.000 | 24.000 |
| Hedeflenen günlük toplam (TL) | 3.000 | 10.000 | 25.000 | 3.000 | 10.000 | 25.000 |
| İkinci işlem kabul edilmeli | X | - | - | X | X | - |
| İkinci işlem reddedilmeli | - | X | X | - | - | X |
| Test ID | DT-14 | DT-15 | DT-16 | DT-17 | DT-18 | DT-19 |
| Sonuç | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ |

| Test ID | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|
| DT-14 | Bakiye 37.000 TL | Bakiye 37.000 TL | ✔ |
| DT-15 | Limit aşımı, bakiye 39.000 TL | Limit aşımı, bakiye 39.000 TL | ✔ |
| DT-16 | Limit aşımı, bakiye 39.000 TL | Limit aşımı, bakiye 39.000 TL | ✔ |
| DT-17 | Bakiye 37.000 TL | Bakiye 37.000 TL | ✔ |
| DT-18 | Bakiye 30.000 TL | Bakiye 30.000 TL | ✔ |
| DT-19 | Limit aşımı, bakiye 39.000 TL | Limit aşımı, bakiye 39.000 TL | ✔ |

Reddedilen ikinci çekim işlemlerinde
LimitExceededException istisnasının fırlatıldığı,
bakiyenin 39.000 TL ve hesap durumunun ACTIVE
olarak korunduğu doğrulanmıştır.

Altı günlük çekim limit testinin tamamı başarılıdır.

**Para yatırma ve günlük çekim limit testlerinin
ortak çalışma sonuçları:**

- Toplam test: 12
- Başarılı test: 12
- Failures: 0
- Errors: 0
- Skipped: 0
- Başarı oranı: %100
- Toplam çalışma süresi: 27,142 saniye
- Maven sonucu: BUILD SUCCESS

<p align="center">
  <img src="img/DT-Limit-Test-Sonuclari.png" alt="Limit karar tablosu test sonuçları" width="750">
</p>

#### 2.3.4 Test ID ve Test Metodu Eşleştirmesi

Bütün karar tablosu testleri
AccountServiceBlackBoxTest.java sınıfında
gerçekleştirilmiştir.

| Test ID | Test Metodu | Gereksinim |
|---|---|---|
| DT-01 | `transfer_ikisiDeAktif_basarili` | R-4.3, R-4.5, R-4.6 |
| DT-02 | `transfer_kaynakDondurulmus_reddedilmeli` | R-4.3, G-4 |
| DT-03 | `transfer_hedefDondurulmus_reddedilmeli` | R-4.3, G-4 |
| DT-04 | `transfer_ayniHesap_reddedilmeli` | R-4.4, G-4 |
| DT-05 | `transfer_dt05_kaynakKapali_reddedilmeli` | R-4.3, R-4.5, G-4 |
| DT-06 | `transfer_dt06_hedefKapali_reddedilmeli` | R-4.3, G-4 |
| DT-07 | `transfer_dt07_yetersizBakiye_reddedilmeli` | R-4.5, G-4 |
| DT-08 | `deposit_dt08_standard5000_basarili` | R-2.4, R-2.5 |
| DT-09 | `deposit_dt09_standard20000_reddedilmeli` | R-2.4, G-4 |
| DT-10 | `deposit_dt10_standard60000_reddedilmeli` | R-2.4, G-4 |
| DT-11 | `deposit_dt11_premium5000_basarili` | R-2.4, R-2.5 |
| DT-12 | `deposit_dt12_premium20000_basarili` | R-2.4, R-2.5 |
| DT-13 | `deposit_dt13_premium60000_reddedilmeli` | R-2.4, G-4 |
| DT-14 | `withdraw_dt14_standard3000_basarili` | R-3.5, R-3.6 |
| DT-15 | `withdraw_dt15_standard10000_reddedilmeli` | R-3.5, G-4 |
| DT-16 | `withdraw_dt16_standard25000_reddedilmeli` | R-3.5, G-4 |
| DT-17 | `withdraw_dt17_premium3000_basarili` | R-3.5, R-3.6 |
| DT-18 | `withdraw_dt18_premium10000_basarili` | R-3.5, R-3.6 |
| DT-19 | `withdraw_dt19_premium25000_reddedilmeli` | R-3.5, G-4 |

Test kodlarında tekrarları azaltmak amacıyla
aşağıdaki yardımcı metotlar kullanılmıştır:

- `hesapBilgileriniDogrula()`
- `yatirmaLimitiniDogrula()`
- `cekimLimitiniDogrula()`

Bu metotlar bağımsız test vakası olarak
sayılmamıştır.

#### 2.3.5 Genel Karar Tablosu Test Sonuçları

| Test grubu | Toplam | Başarılı | Başarısız |
|---|---:|---:|---:|
| Transfer | 7 | 4 | 3 |
| Para yatırma limitleri | 6 | 6 | 0 |
| Günlük çekim limitleri | 6 | 6 | 0 |
| Toplam | 19 | 16 | 3 |

| Ölçüt | Sonuç |
|---|---|
| Test tarihi | 12.12.2026 |
| Toplam test | 19 |
| Başarılı test | 16 |
| Failures | 3 |
| Errors | 0 |
| Skipped | 0 |
| Başarı oranı | %84,21 |
| Toplam çalışma süresi | 32,718 saniye |
| Maven sonucu | BUILD FAILURE |

<p align="center">
  <img src="img/DT-Genel-Test-Sonuclari.png" alt="Genel karar tablosu test sonuçları" width="750">
</p>

#### 2.3.6 Hata Etiketli Testler Hariç Test Sonuçları

Gereksinim ihlallerini tespit eden DT-03, DT-04
ve DT-06 testleri `@Tag("hata")` ile
işaretlenmiştir.

Bu üç test `excludedGroups=hata` parametresiyle
hariç tutularak diğer karar tablosu testleri
yeniden çalıştırılmıştır.

| Ölçüt | Sonuç |
|---|---|
| Çalıştırılan test | 16 |
| Başarılı test | 16 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Başarı oranı | %100 |
| Toplam çalışma süresi | 25,473 saniye |
| Maven sonucu | BUILD SUCCESS |

<p align="center">
  <img src="img/DT-Basarili-Test-Sonuclari.png" alt="Hata etiketleri hariç karar tablosu sonuçları" width="750">
</p>

#### 2.3.7 Değerlendirme

Karar tablosu tekniğiyle birden fazla iş kuralının
birlikte değerlendirilmesi gereken senaryolar
incelenmiştir.

Transfer testlerinde aktif olmayan hedef hesabın
reddedilmemesi ve aynı hesaba transferin
reddedilmemesi olmak üzere iki hata kaydı
oluşturulmuştur.

H-05 numaralı hata hem FROZEN hem CLOSED hedef
hesap senaryolarında gözlemlenmiştir.

Para yatırma ve günlük çekim limitlerine ilişkin
seçilen 12 karar tablosu senaryosunda yeni bir
gereksinim ihlali tespit edilmemiştir.

BVA kapsamında daha önce tespit edilen PREMIUM
günlük limit sınırı hatası (H-04) geçerliliğini
korumaktadır.

Başarılı ve reddedilen transferlerin bakiye ve
durum üzerindeki etkileri test edilmiştir.
Ancak başarısız olan üç testte beklenen istisna
fırlatılmadığından sonraki bakiye ve durum
kontrolleri çalışmamıştır.

Bu senaryolardaki olası bakiye değişiklikleri,
işlem geçmişi ve kesin hata türleri ek testlerde
incelenecektir.

Uygulamanın mevcut kaynak kodunda herhangi bir
değişiklik yapılmamıştır.




### 2.4 Durum Geçiş Tablosu

Durum geçiş testi (State Transition Testing - ST)
tekniği kullanılarak hesapların ACTIVE, FROZEN
ve CLOSED durumları arasındaki geçişler
incelenmiştir.

Test vakaları Gereksinimler belgesinin 4.2
Durum Geçiş Tablosundaki bütün satırlar esas
alınarak hazırlanmıştır.

R-5.1, R-5.2, R-6.1, R-6.2, R-7.1, R-7.2,
R-7.3, R-7.4 ve G-4 gereksinimleri
dikkate alınmıştır.

Toplam dört geçerli ve yedi geçersiz durum
geçişi için 11 bağımsız test oluşturulmuştur.

#### 2.4.1 Durum Geçiş Test Vakaları

Her test için bağımsız bir STANDARD hesap
oluşturulmuştur. Başlangıç bakiyesi, test
edilen koşula göre 0 TL veya 1.000 TL
olarak belirlenmiştir.

| Test ID | Başlangıç Durumu | Olay | Beklenen Durum | Gerçekleşen Durum | Sonuç |
|---|---|---|---|---|---|
| ST-01 | ACTIVE | Dondurma | FROZEN | FROZEN | ✔ |
| ST-02 | ACTIVE | Dondurmayı kaldırma | ACTIVE, ret | ACTIVE, ret | ✔ |
| ST-03 | ACTIVE, 0 TL | Kapatma | CLOSED | CLOSED | ✔ |
| ST-04 | ACTIVE, 1.000 TL | Kapatma | ACTIVE, ret | CLOSED, istisna yok (H-07) | ✘ |
| ST-05 | FROZEN | Tekrar dondurma | FROZEN, ret | FROZEN, istisna yok (H-08) | ✘ |
| ST-06 | FROZEN | Dondurmayı kaldırma | ACTIVE | ACTIVE | ✔ |
| ST-07 | FROZEN, 0 TL | Kapatma | CLOSED | CLOSED | ✔ |
| ST-08 | FROZEN, 1.000 TL | Kapatma | FROZEN, ret | CLOSED, istisna yok (H-07) | ✘ |
| ST-09 | CLOSED | Dondurma | CLOSED, ret | CLOSED, ret | ✔ |
| ST-10 | CLOSED | Dondurmayı kaldırma | CLOSED, ret | CLOSED, ret | ✔ |
| ST-11 | CLOSED | Tekrar kapatma | CLOSED, ret | CLOSED, ret | ✔ |

#### 2.4.2 Test ID ve Test Metodu Eşleştirmesi

Bütün durum geçiş testleri
AccountServiceBlackBoxTest.java sınıfında
gerçekleştirilmiştir.

| Test ID | Test Metodu | Gereksinim |
|---|---|---|
| ST-01 | `hesap_aktiftenDonduruldu` | R-5.1, R-5.2 |
| ST-02 | `hesap_st02_aktifHesapCozme_reddedilmeli` | R-6.1, G-4 |
| ST-03 | `hesap_aktiftenKapali` | R-7.1, R-7.2, R-7.3 |
| ST-04 | `hesap_st04_aktifBakiyeliKapatma_reddedilmeli` | R-7.2, G-4 |
| ST-05 | `hesap_st05_tekrarDondurma_reddedilmeli` | R-5.1, G-4 |
| ST-06 | `hesap_donduruldutanAktife` | R-6.1, R-6.2 |
| ST-07 | `hesap_dondurulmusHesapKapatma_bakiyeSifirsa` | R-7.1, R-7.2, R-7.3 |
| ST-08 | `hesap_st08_dondurulmusBakiyeliKapatma_reddedilmeli` | R-7.2, G-4 |
| ST-09 | `hesap_st09_kapaliHesapDondurma_reddedilmeli` | R-5.1, R-7.4, G-4 |
| ST-10 | `hesap_kapaliHesapYenidenAcilamaz` | R-6.1, R-7.4, G-4 |
| ST-11 | `hesap_st11_tekrarKapatma_reddedilmeli` | R-7.1, G-4 |

Testlerde ortak kontrollerin tekrarını azaltmak
amacıyla aşağıdaki yardımcı metotlar
kullanılmıştır:

- `hesapBilgileriniDogrula()`
- `durumGecisiReddedilmeli()`

Geçersiz durum geçişlerinin test edilmesinde
JUnit 5 assertAll metodu kullanılmıştır.

Bu sayede beklenen istisnanın fırlatılmaması
durumunda da hesabın bakiye ve durum
kontrolleri gerçekleştirilebilmiştir.

Yardımcı metotlar bağımsız test vakası
olarak sayılmamıştır.

#### 2.4.3 Genel Durum Geçiş Test Sonuçları

Testler aşağıdaki Maven komutuyla
çalıştırılmıştır:

`mvn test "-Dtest=AccountServiceBlackBoxTest#hesap_*"`

| Ölçüt | Sonuç |
|---|---|
| Test tarihi | 12.12.2026 |
| Toplam test | 11 |
| Başarılı test | 8 |
| Failures | 3 |
| Errors | 0 |
| Skipped | 0 |
| Başarı oranı | %72,73 |
| Toplam çalışma süresi | 26,066 saniye |
| Maven sonucu | BUILD FAILURE |

Üç başarısız testte toplam beş assertion
başarısızlığı raporlanmıştır.

| Test ID | Assertion başarısızlığı | Açıklama |
|---|---:|---|
| ST-04 | 2 | İstisna fırlatılmadı ve hesap CLOSED durumuna geçti. |
| ST-05 | 1 | Beklenen istisna fırlatılmadı. |
| ST-08 | 2 | İstisna fırlatılmadı ve hesap CLOSED durumuna geçti. |

<p align="center">
  <img src="img/ST-Genel-Test-Sonuclari.png" alt="Genel durum geçiş testi sonuçları" width="750">
</p>

#### 2.4.4 Hata Etiketli Testler Hariç Test Sonuçları

Gereksinim ihlallerini tespit eden ST-04,
ST-05 ve ST-08 testleri `@Tag("hata")`
ile işaretlenmiştir.

Hata etiketli testler aşağıdaki komutla
hariç tutularak diğer testler yeniden
çalıştırılmıştır:

`mvn test "-Dtest=AccountServiceBlackBoxTest#hesap_*" -DexcludedGroups=hata`

| Ölçüt | Sonuç |
|---|---|
| Çalıştırılan test | 8 |
| Başarılı test | 8 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Başarı oranı | %100 |
| Toplam çalışma süresi | 33,377 saniye |
| Maven sonucu | BUILD SUCCESS |

<p align="center">
  <img src="img/ST-Basarili-Test-Sonuclari.png" alt="Başarılı durum geçiş testleri" width="750">
</p>

#### 2.4.5 Değerlendirme

Durum geçiş testi sonucunda iki yeni
gereksinim ihlali tespit edilmiştir.

H-07 numaralı hata, hem ACTIVE hem FROZEN
durumundaki sıfır olmayan bakiyeye sahip
hesapların kapatılabilmesidir.

H-08 numaralı hata ise zaten FROZEN
durumunda olan hesabın yeniden dondurulmak
istenmesi durumunda işlemin reddedilmemesidir.

Geçerli dört durum geçişinin tamamı
başarılı olmuştur. Yedi geçersiz durum
geçişinden dördü beklenen şekilde
reddedilmiş, üçünde gereksinim ihlali
gözlemlenmiştir.

Hata etiketli testler hariç tutulduğunda
kalan sekiz testin tamamı başarılı olmuştur.

Bu testlerde servis katmanındaki istisna,
bakiye ve hesap durumu kontrolleri
gerçekleştirilmiştir. Kesin istisna türleri,
HTTP durum kodları ve işlem geçmişi
kontrolleri ayrıca ele alınacaktır.

Uygulamanın mevcut kaynak kodunda herhangi
bir değişiklik yapılmamıştır.

#### 2.5 Kara Kutu Testlerinin Genel Değerlendirmesi

| Test tekniği | Toplam test | Başarılı | Başarısız | Başarı oranı |
|---|---:|---:|---:|---:|
| Denklik sınıfı (EP) | 16 | 14 | 2 | %87,50 |
| Sınır değer analizi (BVA) | 18 | 15 | 3 | %83,33 |
| Karar tablosu (DT) | 19 | 16 | 3 | %84,21 |
| Durum geçişi (ST) | 11 | 8 | 3 | %72,73 |
| Toplam | 64 | 53 | 11 | %82,81 |

Dört kara kutu test tekniği kapsamında
toplam 64 test vakası hazırlanmış ve
çalıştırılmıştır.

Bu testlerden 53'ü başarılı olmuş,
11'i uygulamadaki gereksinim ihlallerini
ortaya çıkarmıştır.

Aynı gereksinim ihlalini tespit eden
testler ortak hata kayıtları altında
gruplandırılmış ve toplam sekiz farklı
hata kaydı oluşturulmuştur.

Hata yakalayan 11 test `@Tag("hata")`
etiketiyle işaretlenmiştir.

Test teknikleri birbirini tamamlayacak
şekilde kullanılmıştır. Denklik sınıfı
testleri girdi sınıflarını, sınır değer
analizi parasal sınırları, karar tablosu
testleri koşul kombinasyonlarını ve durum
geçiş testleri hesapların yaşam döngüsünü
incelemiştir.




---

## 3. Beyaz Kutu Test Sonuçları

### 3.1 Test Yöntemi ve Kapsamı

Beyaz kutu testleri kapsamında AccountService ve TransactionService
sınıflarının kaynak kodları incelenmiştir. Koşul ifadeleri, karar dalları,
yardımcı metotlar ve işlem kayıt mekanizmaları değerlendirilmiştir.

Testler AccountServiceWhiteBoxTest.java sınıfında JUnit 5 ve Spring Boot
kullanılarak gerçekleştirilmiştir.

Önce mevcut testlerin oluşturduğu başlangıç kapsamı ölçülmüş, ardından
kapsanmayan dallar belirlenerek yeni testler hazırlanmıştır.

### 3.2 Başlangıç Kod Kapsamı

| Ölçüt | Kapsanan | Toplam | Kapsam Oranı |
|---|---:|---:|---:|
| Instruction Coverage | 540 | 622 | %86,82 |
| Branch Coverage | 41 | 48 | %85,42 |
| Line Coverage | 108 | 121 | %89,26 |

Başlangıç ölçümünde service paketinde toplam 7 dalın ve 13 satırın
kapsanmadığı belirlenmiştir.

<p align="center">
  <img src="img/WB-Baslangic-Service-Kapsama.png" alt="Başlangıç service kapsamı" width="750">
</p>

<p align="center">
  <img src="img/WB-Baslangic-AccountService-Kapsama.png" alt="Başlangıç AccountService kapsamı" width="750">
</p>

| Metot | Başlangıç Dal Kapsamı | Eksik Dal |
|---|---:|---:|
| calculateInterest | %0 | 2 |
| withdraw | %50 | 2 |
| transfer | %66 | 2 |
| deposit | %75 | 1 |
| Toplam | - | 7 |

### 3.3 Beyaz Kutu Test Vakaları

| Test ID | Test Metodu | Test Edilen Koşul | Sonuç |
|---|---|---|---|
| WB-01 | calculateInterest_standartHesap_dogruFaiz | STANDARD faiz hesabı | ✗ H-09 |
| WB-02 | calculateInterest_premiumHesap_dogruFaiz | PREMIUM faiz hesabı | ✗ H-09 |
| WB-03 | withdraw_gunlukLimitKontrol_standart | STANDARD günlük limit | ✓ |
| WB-04 | withdraw_gunlukLimitKontrol_premium | PREMIUM günlük limit | ✓ |
| WB-05 | deposit_nullTutar_reddedilmeli | Null yatırma tutarı | ✓ |
| WB-06 | withdraw_nullTutar_reddedilmeli | Null çekim tutarı | ✓ |
| WB-07 | withdraw_gecersizTutar_reddedilmeli | Sıfır ve negatif çekim | ✓ |
| WB-08 | transfer_nullTutar_reddedilmeli | Null transfer tutarı | ✓ |
| WB-09 | transfer_gecersizTutar_reddedilmeli | Sıfır ve negatif transfer | ✓ |
| WB-10 | withdraw_oncekiGunLimitDisindaOlmali | Önceki günün çekim kaydı | ✗ H-10 |
| WB-11 | withdraw_dondurulmusHesap_reddedilmeli | FROZEN hesaptan çekim | ✗ H-11 |
| WB-12 | withdraw_kapaliHesap_reddedilmeli | CLOSED hesaptan çekim | ✗ H-11 |
| WB-13 | findAccount_mevcutVeOlmayanHesap | Hesap arama | ✓ |
| WB-14 | getAllAccounts_olusturulanHesaplarListelenmeli | Hesap listeleme | ✓ |
| WB-15 | getAccount_mevcutOlmayanHesap_reddedilmeli | Hesap bulunamadı istisnası | ✓ |
| WB-16 | deposit_basarisizIslemKaydi_olusturulmali | FAILED yatırma kaydı | ✗ H-12 |
| WB-17 | withdraw_basarisizIslemKaydi_olusturulmali | FAILED çekim kaydı | ✗ H-12 |
| WB-18 | calculateInterest_standardTamSayi_basarili | STANDARD tam sayı faiz | ✓ |
| WB-19 | calculateInterest_premiumTamSayi_basarili | PREMIUM tam sayı faiz | ✓ |
| WB-20 | calculateInterest_aktifOlmayanHesaplar_reddedilmeli | Faiz için hesap durumu | ✓ |
| WB-21 | withdraw_transferVeFailedKayitlar_limitDisindaOlmali | Günlük limit kayıt filtreleme | ✓ |

### 3.4 Metot ve Dal Kapsama Eşleştirmesi

Aşağıdaki tabloda mevcut kaynak kodundaki koşullar ile bu koşulları
çalıştıran kara kutu ve beyaz kutu testleri eşleştirilmiştir.
Kara kutu testlerinin metot adları Bölüm 2'deki ilgili tablolarda
bulunmaktadır.

| Metot | Dal (koşul) | Test Metodu / Test ID | Kapsandı mı? |
|---|---|---|---|
| createAccount | Hesap sahibi null, boş veya geçerli | EP-06, EP-11, EP-12, EP-13 | ✓ |
| createAccount | Hesap türü geçerli veya geçersiz | EP-06 – EP-10 | ✓ |
| createAccount | Başlangıç bakiyesi null veya dolu | EP-06, EP-15 | ✓ |
| deposit | Tutar null, negatif veya geçerli | WB-05, BVA-02, BVA-03 | ✓ |
| withdraw | Tutar null, sıfır, negatif veya geçerli | WB-03, WB-06, WB-07 | ✓ |
| transfer | Tutar null, sıfır, negatif veya geçerli | WB-08, WB-09, DT-01 | ✓ |
| transfer | Kaynak bakiye yeterli veya yetersiz | Bölüm 2.3 transfer testleri | ✓ |
| calculateInterest | STANDARD veya PREMIUM | WB-18, WB-19 | ✓ |
| requireActive | ACTIVE veya aktif olmayan hesap | EP-01, EP-04, EP-05, WB-20 | ✓ |
| validateTransferParties | Kaynak ACTIVE veya aktif değil | DT-01, DT-02 | ✓ |
| ensureSufficientBalance | Çekim tutarı bakiyeden küçük veya büyük/eşit | BVA-10, BVA-12 | ✓ |
| checkDepositLimit | STANDARD/PREMIUM limit seçimi ve limit kontrolü | BVA-04 – BVA-09 | ✓ |
| checkDailyWithdrawalLimit | Hesap türü ve günlük limit kontrolü | WB-03, WB-04 | ✓ |
| freezeAccount | CLOSED veya diğer durumlar | Bölüm 2.4 durum geçiş testleri | ✓ |
| unfreezeAccount | FROZEN veya diğer durumlar | Bölüm 2.4 durum geçiş testleri | ✓ |
| closeAccount | CLOSED veya diğer durumlar | Bölüm 2.4 durum geçiş testleri | ✓ |
| findAccount | Mevcut ve mevcut olmayan hesap | WB-13 | ✓ |
| getAllAccounts | Hesapların listelenmesi | WB-14 | ✓ |
| getAccount | Hesabın bulunması veya istisna oluşması | WB-13 – WB-15 ve diğer servis testleri | ✓ |
| getTransactionHistory | İşlem geçmişi sorgulama | WB-15, WB-18, WB-19 | ✓ |
| TransactionService.record | İşlem kaydının oluşturulması | WB-18, WB-19, DT-01 | ✓ |
| TransactionService.getHistory | İşlem geçmişinin alınması | WB-18, WB-19 | ✓ |
| TransactionService.getDailyWithdrawalTotal | Başarılı çekimlerin filtrelenmesi | WB-03, WB-04, WB-21 | ✓ |

TransactionService sınıfında doğrudan karar dalı bulunmadığından
JaCoCo tarafından Branch Coverage değeri n/a olarak gösterilmiştir.
Sınıfın komut ve satır kapsamı %100'dür.

### 3.5 Test Çalıştırma Sonuçları

| Çalıştırma | Test | Başarılı | Failures | Errors |
|---|---:|---:|---:|---:|
| İlk beyaz kutu çalıştırması | 9 | 7 | 2 | 0 |
| İlk hata etiketliler hariç | 7 | 7 | 0 | 0 |
| Genişletilmiş test çalıştırması | 19 | 14 | 5 | 0 |
| Nihai beyaz kutu çalıştırması (hata etiketliler hariç) | 14 | 14 | 0 | 0 |

Toplam 21 beyaz kutu test vakası hazırlanmıştır. Bunlardan 14'ü
başarılı olmuş, 7'si gereksinim ihlallerini ortaya çıkarmıştır.

Başarısız olan 7 test dört farklı hata bulgusu altında
değerlendirilmiştir.

- Toplam test senaryosu: 21
- Başarılı test: 14
- Başarısız test: 7
- Genel başarı oranı: %66,67
- Hata etiketliler hariç başarı oranı: %100
- Yeni hata bulguları: H-09, H-10, H-11, H-12

#### İlk Beyaz Kutu Test Sonuçları

<p align="center">
  <img src="img/WB-Ilk-Test-Sonuclari.png" alt="İlk beyaz kutu test sonuçları" width="750">
</p>

#### İlk Başarılı Test Çalıştırması

<p align="center">
  <img src="img/WB-Ilk-Basarili-Test-Sonuclari.png" alt="İlk başarılı beyaz kutu testleri" width="750">
</p>

#### Genişletilmiş Beyaz Kutu Test Sonuçları

<p align="center">
  <img src="img/WB-Ikinci-Test-Sonuclari.png" alt="Genişletilmiş beyaz kutu test sonuçları" width="750">
</p>

### 3.6 Nihai Kod Kapsamı

Nihai kapsam ölçümünde önceki JaCoCo verileri temizlenmiş ve hata
etiketli testler hariç tutularak aşağıdaki komut çalıştırılmıştır.

`mvn clean test -DexcludedGroups=hata`

Genel Maven çalıştırmasında toplam 72 test çalıştırılmış ve
BUILD SUCCESS sonucu alınmıştır.

| Ölçüt | Sonuç |
|---|---:|
| Çalıştırılan test | 72 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Toplam çalışma süresi | 54,304 saniye |
| Maven sonucu | BUILD SUCCESS |

<p align="center">
  <img src="img/WB-Nihai-Maven-Test-Sonuclari.png" alt="Nihai Maven test sonuçları" width="750">
</p>

#### Service Paketi Kapsam Sonuçları

| Ölçüt | Başlangıç | Nihai |
|---|---:|---:|
| Instruction Coverage | %86,82 | %100 |
| Branch Coverage | %85,42 | %100 |
| Line Coverage | %89,26 | %100 |
| Kapsanan dal | 41/48 | 48/48 |
| Kapsanmayan dal | 7 | 0 |
| Kapsanan satır | 108/121 | 121/121 |
| Kapsanmayan satır | 13 | 0 |
| Kapsanan komut | 540/622 | 622/622 |

Statement Coverage için JaCoCo'nun Line Coverage ölçütü
yaklaşık gösterge olarak kullanılmıştır: %100.

| Sınıf | Instruction Coverage | Branch Coverage | Line Coverage |
|---|---:|---:|---:|
| AccountService | %100 | %100 | %100 |
| TransactionService | %100 | n/a | %100 |
| Service paketi | %100 | %100 | %100 |

<p align="center">
  <img src="img/WB-Nihai-Service-Kapsama.png" alt="Nihai service paketi kapsamı" width="750">
</p>

#### AccountService Metot Kapsamı

AccountService sınıfındaki 556 komutun, 48 dalın, 107 satırın
ve 21 metodun tamamı kapsanmıştır.

<p align="center">
  <img src="img/WB-Nihai-AccountService-Kapsama.png" alt="Nihai AccountService metot kapsamı" width="750">
</p>

### 3.7 JaCoCo Kapsama Dosyası

JaCoCo tarafından oluşturulan CSV raporu, ödev gereksinimine
uygun olarak docs/kapsama klasörüne kopyalanmıştır.

[JaCoCo CSV Kapsama Raporu](kapsama/jacoco.csv)

### 3.8 Genel Değerlendirme

Beyaz kutu testleri sonucunda servis katmanında başlangıçta
kapsanmayan 7 dalın tamamı kapsanmıştır. Ödevde belirtilen
minimum %80 dal kapsamı hedefi aşılmış ve %100 dal kapsamına
ulaşılmıştır.

Servis katmanında kapsanmayan dal veya satır kalmamıştır.

Ancak %100 kod kapsamı, uygulamanın bütün gereksinimleri doğru
gerçekleştirdiği veya bütün olası yürütme yollarının test edildiği
anlamına gelmemektedir. Kaynak kodunda bulunmayan kontroller de
gereksinim tabanlı testler ile araştırılmıştır.

Faiz hesaplama hassasiyeti, günlük limitin tarih kontrolü,
aktif olmayan hesaplardan para çekilmesi ve başarısız işlem
kayıtlarının oluşturulmaması ile ilgili dört yeni hata
tespit edilmiştir.

Hataları ortaya çıkaran testler @Tag("hata") ile etiketlenmiş
ve mevcut uygulama kaynak koduna müdahale edilmemiştir.

---

### TDD Uygulaması Sonrası Güncel Kod Kapsamı

TDD uygulaması kapsamında geliştirilen hesap özeti özelliğinin hesaplama mantığı TransactionService sınıfına taşınmıştır. Yeni summarize() metodunun eklenmesi nedeniyle servis katmanındaki kod kapsamı yeniden ölçülmüştür.

Kapsama raporu aşağıdaki komut ile oluşturulmuştur:

`mvn clean test -DexcludedGroups=hata`

Bu çalıştırmada 74 testin tamamı başarılı olmuştur.

| Ölçüt | TDD Öncesi | TDD Sonrası |
|---|---:|---:|
| Toplam instruction sayısı | 622 | 674 |
| Kapsanan instruction sayısı | 622 | 674 |
| Instruction Coverage | %100 | %100 |
| Toplam dal sayısı | 48 | 56 |
| Kapsanan dal sayısı | 48 | 55 |
| Kapsanmayan dal sayısı | 0 | 1 |
| Branch Coverage | %100 | %98,21 |
| Line Coverage | %100 | %100 |
| Kapsanan satır sayısı | 121 | 134 |
| Kapsanan metot sayısı | 26 | 27 |

<p align="center">
  <img src="img/TDD-Refactor-Service-Kapsama.png" width="800" alt="TDD sonrası servis katmanı kod kapsamı">
</p>

**Sınıf Bazında Güncel Kapsam Sonuçları**

| Sınıf | Instruction Coverage | Branch Coverage | Line Coverage |
|---|---:|---:|---:|
| AccountService | %100 | %100 | %100 |
| TransactionService | %100 | %87,50 | %100 |
| Servis katmanı geneli | %100 | %98,21 | %100 |

<p align="center">
  <img src="img/TDD-Refactor-TransactionService-Kapsama.png" width="800" alt="TransactionService güncel kapsam sonuçları">
</p>

**Kapsanmayan Dalın Analizi**

TransactionService.java dosyasındaki summarize() metodunun 57. satırında bulunan aşağıdaki koşulun false dalı kapsanmamıştır.

`transaction.getStatus() == TransactionStatus.SUCCESS`

| Metot | Dal / Koşul | Kapsandı mı? |
|---|---|---|
| summarize() | İşlem durumunun SUCCESS olması | Evet |
| summarize() | İşlem durumunun SUCCESS olmaması | Hayır |

Hesap özeti testlerinde summarize() metoduna SUCCESS dışında bir duruma sahip işlem kaydı aktarılmadığından ilgili koşulun false dalı çalıştırılmamıştır.

<p align="center">
  <img src="img/TDD-Refactor-Kapsanmayan-Dal.png" width="800" alt="Kapsanmayan koşul dalının kaynak kod üzerinde gösterimi">
</p>

**Değerlendirme**

Yeni özelliğin eklenmesi sonucunda servis katmanındaki toplam dal sayısı 48'den 56'ya yükselmiştir. Bu dalların 55'i kapsanmış ve güncel dal kapsamı %98,21 olarak hesaplanmıştır.

Ödev kapsamında belirlenen en az %80 dal kapsamı hedefi karşılanmıştır. Mevcut AccountService sınıfının %100 dal kapsamı korunmuştur.

Güncel JaCoCo CSV raporu aşağıdaki konuma kaydedilmiştir:

[JaCoCo CSV Kapsama Raporu](kapsama/jacoco.csv)

---

---

## 4. TDD Uygulaması

Test Güdümlü Geliştirme (Test Driven Development - TDD) yaklaşımı kapsamında uygulamaya yeni bir hesap özeti özelliği eklenmiştir. Geliştirme işlemi Kırmızı (Red), Yeşil (Green) ve Yeniden Düzenleme (Refactor) aşamaları takip edilerek gerçekleştirilmiştir.

Uygulamada mevcut olan kasıtlı hatalar düzeltilmemiş, kaynak kod değişiklikleri yalnızca yeni özelliğin geliştirilmesi kapsamında yapılmıştır.

### 4.1 Geliştirilen Özellik

**Özellik:** Hesap özeti API endpoint'i

**HTTP metodu ve adresi:**

`GET /api/accounts/{no}/summary`

Bu özellik, ilgili hesabın işlem geçmişinden aşağıdaki bilgilerin elde edilmesini sağlamaktadır.

| Alan | Açıklama |
|---|---|
| totalDeposited | Başarılı para yatırma işlemlerinin toplam tutarı |
| totalWithdrawn | Başarılı para çekme işlemlerinin toplam tutarı |
| transactionCount | Hesabın işlem geçmişindeki kayıt sayısı |

Transfer işlemleri, para yatırma ve para çekme toplamlarına dahil edilmemiştir. Ancak ilgili hesabın işlem geçmişindeki kayıt sayısına dahil edilmiştir.

### 4.2 Kırmızı (Red) Aşaması

Yeni özellik uygulamaya eklenmeden önce AccountSummaryTddTest.java sınıfında iki test metodu oluşturulmuştur.

| Test ID | Test Metodu | Beklenen Davranış |
|---|---|---|
| TDD-01 | `hesapOzeti_islemToplamlari_dogruOlmali` | Yatırılan toplam 750 TL, çekilen toplam 200 TL, işlem sayısı 4 |
| TDD-02 | `hesapOzeti_islemYoksa_sifirOlmali` | Yatırılan toplam 0 TL, çekilen toplam 0 TL, işlem sayısı 0 |

Testler aşağıdaki komutla çalıştırılmıştır:

`mvn test -Dtest=AccountSummaryTddTest`

Hesap özeti endpoint'i henüz geliştirilmediği için her iki testte de HTTP 200 yerine HTTP 404 yanıtı alınmıştır.

**Hata çıktısı:**

`Status expected:<200> but was:<404>`

| Ölçüt | Sonuç |
|---|---|
| Çalıştırılan test | 2 |
| Başarılı test | 0 |
| Failures | 2 |
| Errors | 0 |
| Skipped | 0 |
| Toplam çalışma süresi | 28,811 saniye |
| Maven sonucu | BUILD FAILURE |

<p align="center">
  <img src="img/TDD-Red-Test-Sonuclari.png" width="800" alt="TDD Red test sonuçları">
</p>

Her iki testin de yeni özelliğin eksikliği nedeniyle başarısız olması, Kırmızı aşamasının amacına uygun bir sonuçtur.

**İlgili commit:** `9dc1a6d`

### 4.3 Yeşil (Green) Aşaması

Kırmızı aşamasında hazırlanan testleri başarılı hale getirmek amacıyla AccountSummaryController.java sınıfı oluşturulmuştur.

Yeni endpoint içerisinde AccountService aracılığıyla ilgili hesabın işlem geçmişi alınmış ve başarılı para yatırma ve para çekme işlemlerinin toplamları hesaplanmıştır. İşlem geçmişindeki kayıt sayısı da JSON yanıtına eklenmiştir.

Kırmızı aşamasında hazırlanan test metotlarında değişiklik yapılmamıştır.

| Ölçüt | Sonuç |
|---|---|
| Çalıştırılan TDD testi | 2 |
| Başarılı test | 2 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Toplam çalışma süresi | 26,311 saniye |
| Maven sonucu | BUILD SUCCESS |

<p align="center">
  <img src="img/TDD-Green-Test-Sonuclari.png" width="800" alt="TDD Green test sonuçları">
</p>

Yeni özelliğin mevcut başarılı testleri olumsuz etkilemediğini doğrulamak amacıyla regresyon testleri de çalıştırılmıştır.

`mvn test -DexcludedGroups=hata`

Genel test çalıştırmasında 74 testin tamamı başarılı olmuş ve Checkstyle kontrolünde herhangi bir kural ihlali tespit edilmemiştir.

[Green aşaması genel regresyon test sonuçları](img/TDD-Green-Regresyon-Sonuclari.png)

**İlgili commit:** `8496de2`

### 4.4 Yeniden Düzenleme (Refactor) Aşaması

Yeşil aşamasında hesap özeti hesaplama işlemleri controller katmanında gerçekleştirilmiştir. Controller ve servis katmanlarının sorumluluklarını birbirinden ayırmak amacıyla hesaplama mantığı TransactionService sınıfına taşınmıştır.

TransactionService sınıfına `summarize()` metodu eklenmiş ve AccountSummaryController sınıfı bu metodu kullanacak şekilde yeniden düzenlenmiştir.

| Özellik | Green Aşaması | Refactor Aşaması |
|---|---|---|
| Hesaplama mantığı | AccountSummaryController | TransactionService |
| API adresi | Değişmedi | Değişmedi |
| JSON yanıt alanları | Değişmedi | Değişmedi |
| Test metotları | Değişmedi | Değişmedi |

Yeniden düzenleme sonrasında aynı testler tekrar çalıştırılmıştır.

| Ölçüt | Sonuç |
|---|---|
| Çalıştırılan TDD testi | 2 |
| Başarılı test | 2 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Toplam çalışma süresi | 28,493 saniye |
| Maven sonucu | BUILD SUCCESS |

<p align="center">
  <img src="img/TDD-Refactor-Test-Sonuclari.png" width="800" alt="TDD Refactor test sonuçları">
</p>

Genel regresyon kontrolü aşağıdaki komutla gerçekleştirilmiştir:

`mvn clean test -DexcludedGroups=hata`

| Ölçüt | Sonuç |
|---|---|
| Çalıştırılan test | 74 |
| Başarılı test | 74 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Başarı oranı | %100 |
| Toplam çalışma süresi | 33,916 saniye |
| Maven sonucu | BUILD SUCCESS |

<p align="center">
  <img src="img/TDD-Refactor-Regresyon-Sonuclari.png" width="800" alt="Refactor genel regresyon sonuçları">
</p>

Checkstyle kontrolü sonucunda 0 kural ihlali tespit edilmiştir.

[Refactor Checkstyle kontrol sonuçları](img/TDD-Refactor-Checkstyle-Sonuclari.png)

**İlgili commit:** `a93d55d`

### 4.5 TDD Commit Geçmişi

| Aşama | Commit Hash | Açıklama |
|---|---|---|
| Red | `9dc1a6d` | Hesap özeti için başarısız testlerin eklenmesi |
| Green | `8496de2` | Hesap özeti endpoint'inin geliştirilmesi |
| Refactor | `a93d55d` | Özet hesaplamasının TransactionService sınıfına taşınması |

### 4.6 Değerlendirme

Hesap özeti özelliği Test Güdümlü Geliştirme yaklaşımına uygun olarak geliştirilmiştir. İlk aşamada başarısız testler hazırlanmış, ikinci aşamada bu testleri başarılı hale getirecek uygulama kodu yazılmış ve son aşamada uygulamanın dış davranışı korunarak kod yapısı iyileştirilmiştir.

Üç aşama ayrı Git commit'leri ile kayıt altına alınmıştır.

Yeniden düzenleme sonrasında hata etiketli testler hariç tutularak çalıştırılan 74 testin tamamı başarılı olmuş ve Checkstyle denetiminde herhangi bir ihlal tespit edilmemiştir.

---

---

## 5. BDD Senaryoları

Davranış Odaklı Geliştirme (Behavior Driven Development - BDD)
yaklaşımı kapsamında BankAccount API uygulamasının iş kurallarına
uygunluğu Cucumber ve Gherkin kullanılarak test edilmiştir.

Test senaryoları Gereksinimler belgesi esas alınarak Given, When,
Then ve And adımlarıyla hazırlanmıştır. Benzer davranışların farklı
girdi değerleriyle test edilmesi için Scenario Outline ve Examples
yapıları kullanılmıştır.

Örnek feature dosyası dışında beş yeni feature dosyası oluşturulmuş
ve bunlara ait Java adım tanımları gerçekleştirilmiştir.

### 5.1 Feature Dosyaları ve Test Sonuçları

| Feature Dosyası | Senaryo Sayısı | Açıklama | Sonuç |
|---|---:|---|---|
| hesap_acma.feature | 5 | Geçerli ve geçersiz hesap açma işlemleri | 4 başarılı, 1 başarısız |
| para_cekme.feature | 8 | Para çekme, bakiye ve limit kontrolleri | 6 başarılı, 2 başarısız |
| transfer.feature | 13 | Hesaplar arası transfer ve geçersiz transfer işlemleri | 10 başarılı, 3 başarısız |
| hesap_durumu.feature | 11 | Hesap dondurma, aktifleştirme ve kapatma işlemleri | 8 başarılı, 3 başarısız |
| faiz_hesaplama.feature | 7 | Aylık faiz hesaplama ve hesap durumu kontrolleri | 4 başarılı, 3 başarısız |
| **Toplam** | **44** | | **32 başarılı, 12 başarısız** |

Projede hazır olarak bulunan ornek_senaryo.feature dosyasındaki
iki senaryo yukarıdaki toplam sayıya dahil edilmemiştir.

### 5.2 Dosya Organizasyonu

Feature dosyaları aşağıdaki dizinde oluşturulmuştur:

`src/test/resources/features/`

Java adım tanımları aşağıdaki pakette gerçekleştirilmiştir:

`tr.edu.sakarya.bil002.bdd`

| Feature Dosyası | Java Adım Tanımı |
|---|---|
| hesap_acma.feature | HesapAcmaAdimlari.java |
| para_cekme.feature | ParaCekmeAdimlari.java |
| transfer.feature | TransferAdimlari.java |
| hesap_durumu.feature | HesapDurumuAdimlari.java |
| faiz_hesaplama.feature | FaizHesaplamaAdimlari.java |

### 5.3 Feature Bazlı Test Kanıtları

#### Hesap Açma

<p align="center">
  <img src="img/BDD-Hesap-Acma-Test-Sonuclari.png" width="900">
</p>

#### Para Çekme

<p align="center">
  <img src="img/BDD-Para-Cekme-Test-Sonuclari.png" width="900">
</p>

#### Transfer

<p align="center">
  <img src="img/BDD-Transfer-Test-Sonuclari.png" width="900">
</p>

#### Hesap Durumu

<p align="center">
  <img src="img/BDD-Hesap-Durumu-Test-Sonuclari.png" width="900">
</p>

#### Faiz Hesaplama

<p align="center">
  <img src="img/BDD-Faiz-Hesaplama-Test-Sonuclari.png" width="900">
</p>

### 5.4 Hata Etiketli Senaryolar Hariç Test Sonuçları

Uygulamadaki gereksinim ihlallerini tespit eden senaryolar
`@hata` etiketi ile işaretlenmiştir.

Başarılı senaryoların toplu olarak doğrulanması için aşağıdaki
komut kullanılmıştır:

`mvn test "-Dtest=CucumberRunnerTest" "-Dcucumber.filter.tags=not @hata"`

| Ölçüt | Sonuç |
|---|---:|
| Toplam senaryo | 46 |
| Başarılı senaryo | 34 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 12 |
| Çalıştırılan senaryoların başarı oranı | %100 |
| Toplam çalışma süresi | 21,349 saniye |
| Maven sonucu | BUILD SUCCESS |

Hariç tutulan 12 senaryo, uygulamadaki mevcut hataları tespit eden
hata etiketli senaryolardır. Başarılı 34 senaryonun 32'si bu çalışma
kapsamında hazırlanmış, ikisi ise başlangıç projesinden alınmıştır.

<p align="center">
  <img src="img/BDD-Genel-Basarili-Test-Sonuclari.png" width="900">
</p>

### 5.5 Hata Etiketli Senaryoların Doğrulanması

Hata etiketli senaryoların mevcut gereksinim ihlallerini tespit
etmeye devam ettiğini doğrulamak için aşağıdaki komut kullanılmıştır:

`mvn test "-Dtest=CucumberRunnerTest" "-Dcucumber.filter.tags=@hata"`

| Ölçüt | Sonuç |
|---|---:|
| Toplam senaryo | 46 |
| Çalıştırılan hata senaryosu | 12 |
| Failures | 12 |
| Errors | 0 |
| Skipped | 34 |
| Toplam çalışma süresi | 13,940 saniye |
| Maven sonucu | BUILD FAILURE |

Hata etiketli senaryoların tamamı beklenen şekilde başarısız
olmuştur. Bu sonuç, ilgili uygulama hatalarının BDD yöntemiyle
yeniden tespit edildiğini göstermektedir.

<p align="center">
  <img src="img/BDD-Genel-Hata-Test-Sonuclari.png" width="900">
</p>

### 5.6 Regresyon Testi ve Checkstyle Kontrolü

BDD senaryolarının eklenmesinin ardından projenin genel testleri
yeniden çalıştırılmıştır.

`mvn test -DexcludedGroups=hata`

`mvn checkstyle:check`

| Ölçüt | Sonuç |
|---|---:|
| Genel Maven test sayısı | 106 |
| Başarılı test | 106 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Maven sonucu | BUILD SUCCESS |
| Checkstyle ihlal sayısı | 0 |
| Checkstyle sonucu | BUILD SUCCESS |

<p align="center">
  <img src="img/BDD-Genel-Regresyon-Checkstyle-Sonuclari.png" width="900">
</p>

### 5.7 Değerlendirme

BDD tekniği kapsamında beş yeni feature dosyasında toplam 44
senaryo hazırlanmıştır. Bu senaryoların 32'si başarılı olmuş,
12'si uygulamadaki mevcut gereksinim ihlallerini ortaya çıkarmıştır.

Hazırlanan senaryolar ile hesap açma, para çekme, transfer,
hesap durumu ve faiz hesaplama işlemlerinin iş kurallarına
uygunluğu incelenmiştir.

Önceki kara kutu ve beyaz kutu testlerinde bulunan bazı hatalar
BDD yöntemiyle de doğrulanmıştır. Aynı uygulama hatasını tespit
eden farklı senaryolar bağımsız uygulama hataları olarak
sayılmamıştır.

Hata etiketli senaryolar hariç tutulduğunda projenin genel
testlerinin tamamı başarılı olmuştur. BDD çalışması sırasında
uygulamanın mevcut kaynak kodundaki kasıtlı hatalara müdahale
edilmemiştir.

---

---

## 6. Entegrasyon ve API Testleri

### 6.1 Testlerin Amacı ve Yöntemi

Entegrasyon testleri kapsamında uygulamanın HTTP,
controller, servis ve veritabanı katmanları arasındaki
etkileşimler incelenmiştir.

Testler AccountControllerIntegrationTest.java sınıfında
JUnit 5, Spring Boot ve MockMvc kullanılarak
gerçekleştirilmiştir.

Test senaryoları Gereksinimler ve API Referansı
belgeleri esas alınarak hazırlanmıştır.

Test edilen işlevler:

- Hesap oluşturma, listeleme ve sorgulama
- Para yatırma ve para çekme
- Hesap dondurma
- Dondurmayı kaldırma
- Hesap kapatma
- Hesaplar arası transfer
- Faiz hesaplama
- İşlem geçmişi sorgulama
- TDD kapsamında geliştirilen hesap özeti

HTTP durum kodlarının yanı sıra JSON yanıtları,
hesap bakiyeleri, hesap durumları ve işlem geçmişi
kayıtları incelenmiştir.

Gereksinim ihlallerini ortaya çıkaran Java testleri
`@Tag("hata")` ile işaretlenmiştir.

### 6.2 Java Entegrasyon Testi Sonuçları

| Test grubu | Toplam | Başarılı | Başarısız |
|---|---:|---:|---:|
| İlk hesap ve para yatırma testleri | 10 | 8 | 2 |
| Para çekme | 9 | 5 | 4 |
| Durum geçişleri | 14 | 11 | 3 |
| Faiz hesaplama | 8 | 5 | 3 |
| Transfer | 14 | 11 | 3 |
| İşlem geçmişi ve hesap özeti | 11 | 9 | 2 |
| Toplam | 66 | 49 | 17 |

Bu tablo, geliştirme sürecinde test gruplarının
ayrı ayrı gerçekleştirilen çalıştırmalarına aittir.
Nihai test sınıfının tek seferlik çalışma sonucu
olarak değerlendirilmemelidir.

Başarısız testler uygulamadaki gereksinim
ihlallerinin API katmanındaki etkilerini
ortaya çıkarmıştır.

#### Entegrasyon Testi Kanıtları

- [İlk entegrasyon testleri](img/IT-Ilk-Test-Sonuclari.png)
- [İlk başarılı entegrasyon testleri](img/IT-Ilk-Basarili-Test-Sonuclari.png)
- [Para çekme testleri](img/IT-Para-Cekme-Test-Sonuclari.png)
- [Başarılı para çekme testleri](img/IT-Para-Cekme-Basarili-Test-Sonuclari.png)
- [Durum geçişi testleri](img/IT-Durum-Gecisi-Test-Sonuclari.png)
- [Başarılı durum geçişi testleri](img/IT-Durum-Gecisi-Basarili-Test-Sonuclari.png)
- [Faiz hesaplama testleri](img/IT-Faiz-Hesaplama-Test-Sonuclari.png)
- [Başarılı faiz hesaplama testleri](img/IT-Faiz-Hesaplama-Basarili-Test-Sonuclari.png)
- [Transfer testleri](img/IT-Transfer-Basarili-Test-Sonuclari.png)
- [İşlem geçmişi ve hesap özeti testleri](img/IT-Islem-Gecmisi-Hesap-Ozeti-Test-Sonuclari.png)

### 6.3 Genel Regresyon ve Checkstyle Sonuçları

Teslim öncesi ek endpoint testi geliştirilmeden önce,
hata etiketli testler hariç tutularak genel regresyon
testi gerçekleştirilmiştir.

Ek endpoint testi sonrasındaki güncel regresyon
sonuçları Bölüm 6.11'de sunulmuştur.

`mvn test -DexcludedGroups=hata`

| Ölçüt | Sonuç |
|---|---|
| Çalıştırılan test | 152 |
| Başarılı test | 152 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Başarı oranı | %100 |
| Maven sonucu | BUILD SUCCESS |
| Checkstyle ihlal sayısı | 0 |

152 testlik sonuç yalnızca entegrasyon testlerini
değil, projenin hata etiketli testler hariç genel
test çalıştırmasını ifade etmektedir.

<p align="center">
  <img src="img/IT-Nihai-Regresyon-Checkstyle-Sonuclari.png" alt="Genel regresyon ve Checkstyle sonuçları" width="850">
</p>

### 6.4 Postman Koleksiyonu

API kabul testleri için BIL002 - BankAccount API
Testleri isimli Postman koleksiyonu hazırlanmıştır.

Koleksiyon 16 klasör ve toplam 66 HTTP isteğinden
oluşmaktadır.

İsteklerde pm.test() kullanılarak HTTP durum kodu,
JSON yanıtı, bakiye, hesap durumu ve işlem geçmişi
doğrulamaları gerçekleştirilmiştir.

Hesap numaralarının istekler arasında taşınması
için ortam değişkenleri kullanılmıştır.

| Ortam değişkeni | Açıklama |
|---|---|
| baseUrl | API temel adresi |
| hesapNo | Oluşturulan kaynak veya test hesabı |
| hedefNo | Transfer işlemindeki hedef hesap |

İki farklı test ortamı oluşturulmuştur:

- BIL002-Yerel: http://localhost:8080
- BIL002-Canli: Sunucudaki kişisel test örneği

Canlı servisin erişim tokenı gizlilik gereksinimi
nedeniyle rapora ve GitHub deposuna eklenmemiştir.

Postman koleksiyonu:

[BankAccount Postman Collection](postman/bankaccount.postman_collection.json)

### 6.5 API Test Vakaları

Aşağıdaki tabloda Postman ve manuel keşif
çalıştırmalarında doğrulanan örnek API test
vakaları gösterilmiştir.

Endpointlerde {hesapNo} ilgili senaryoda oluşturulan
test hesabının numarasını ifade etmektedir.

| Test ID | Metot | Endpoint | Beklenen Kod | Gerçekleşen Kod | Sonuç |
|---|---|---|---:|---:|---|
| API-01 | POST | /api/accounts | 201 | 201 | ✔ |
| API-02 | GET | /api/accounts | 200 | 200 | ✔ |
| API-03 | GET | /api/accounts/{hesapNo} | 200 | 200 | ✔ |
| API-04 | GET | /api/accounts/{hesapNo}/transactions | 200 | 200 | ✔ |
| API-05 | POST | /api/accounts/{hesapNo}/deposit | 200 | 200 | ✔ |
| API-06 | POST | /api/accounts/{hesapNo}/withdraw | 200 | 200 | ✔ |
| API-07 | POST | /api/accounts/{hesapNo}/freeze | 200 | 200 | ✔ |
| API-08 | POST | /api/accounts/{hesapNo}/unfreeze | 200 | 200 | ✔ |
| API-09 | POST | /api/accounts/{hesapNo}/close | 200 | 200 | ✔ |
| API-10 | POST | /api/transactions/transfer | 200 | 200 | ✔ |
| API-11 | POST | /api/accounts (negatif bakiye) | 400 | 201 | ✘ H-02 |
| API-12 | GET | /api/accounts/{olmayanHesap} | 404 | 200 | ✘ H-13 |
| API-13 | POST | /api/accounts/{hesapNo}/withdraw (tam bakiye) | 200 | 422 | ✘ H-03 |
| API-14 | POST | /api/accounts/{hesapNo}/withdraw (FROZEN) | 409 | 200 | ✘ H-11 |
| API-15 | POST | /api/accounts/{hesapNo}/close (bakiyeli) | 409 | 200 | ✘ H-07 |
| API-16 | POST | /api/accounts/{hesapNo}/freeze (tekrar) | 409 | 200 | ✘ H-08 |
| API-17 | POST | /api/transactions/transfer (aktif olmayan hedef) | 409 | 200 | ✘ H-05 |
| API-18 | POST | /api/transactions/transfer (aynı hesap) | 400 | 200 | ✘ H-06 |
| API-19 | POST | /api/accounts/{hesapNo}/interest | 200 | 200 | ✘ H-09: yanlış bakiye |
| API-20 | GET | /api/accounts/{hesapNo}/transactions | 200 | 200 | ✘ H-12: eksik kayıt |
| API-21 | POST | /api/accounts/{hesapNo}/withdraw (PREMIUM tam limit) | 200 | 422 | ✘ H-04 |
| API-22 | POST | /api/accounts/{hesapNo}/deposit (0 TL) | 400 | 200 | ✘ H-01 |
| API-23 | POST | /api/accounts/{hesapNo}/withdraw (CLOSED) | 409 | 422 | ✘ H-11 |

HTTP durum kodunun doğru olması tek başına
testin başarılı olduğu anlamına gelmemektedir.

API-19 ve API-20 testlerinde HTTP 200 dönmesine
rağmen iş kurallarına aykırı sonuçlar elde edilmiştir.

API-22 ve API-23 manuel keşif testleridir ve
Postman toplu çalıştırmasındaki 197 doğrulamaya
dahil değildir.

### 6.6 Yerel Servis Postman Test Sonuçları

| Ölçüt | Sonuç |
|---|---:|
| HTTP isteği | 66 |
| Iterasyon | 1 |
| Toplam doğrulama | 197 |
| Başarılı doğrulama | 173 |
| Başarısız doğrulama | 24 |
| Atlanan | 0 |
| Çalıştırma hatası | 0 |
| Başarı oranı | %87,82 |
| Ortalama yanıt süresi | 23 ms |
| Toplam çalışma süresi | 6,771 saniye |

<p align="center">
  <img src="img/Postman-Yerel-Test-Sonuclari.png" alt="Yerel Postman test sonuçları" width="850">
</p>

Başarısız doğrulama kanıtları:

- [Yerel hata sonuçları 1](img/Postman-Yerel-Hata-Sonuclari-01.png)
- [Yerel hata sonuçları 2](img/Postman-Yerel-Hata-Sonuclari-02.png)
- [Yerel hata sonuçları 3](img/Postman-Yerel-Hata-Sonuclari-03.png)
- [Yerel hata sonuçları 4](img/Postman-Yerel-Hata-Sonuclari-04.png)

### 6.7 Canlı Servis Postman Test Sonuçları

Aynı Postman koleksiyonu BIL002-Canli ortamı
seçilerek sunucudaki test örneğine uygulanmıştır.

Test tarihi: 13.12.2026.

| Ölçüt | Sonuç |
|---|---:|
| HTTP isteği | 66 |
| Iterasyon | 1 |
| Toplam doğrulama | 197 |
| Başarılı doğrulama | 173 |
| Başarısız doğrulama | 24 |
| Atlanan | 0 |
| Çalıştırma hatası | 0 |
| Başarı oranı | %87,82 |
| Ortalama yanıt süresi | 133 ms |
| Toplam çalışma süresi | 14,958 saniye |

<p align="center">
  <img src="img/Postman-Canli-Test-Sonuclari.png" alt="Canlı Postman test sonuçları" width="850">
</p>

Başarısız doğrulama kanıtları:

- [Canlı hata sonuçları 1](img/Postman-Canli-Hata-Sonuclari-01.png)
- [Canlı hata sonuçları 2](img/Postman-Canli-Hata-Sonuclari-02.png)
- [Canlı hata sonuçları 3](img/Postman-Canli-Hata-Sonuclari-03.png)
- [Canlı hata sonuçları 4](img/Postman-Canli-Hata-Sonuclari-04.png)

### 6.8 Yerel ve Canlı Servis Karşılaştırması

| Ölçüt | Yerel | Canlı |
|---|---:|---:|
| Toplam doğrulama | 197 | 197 |
| Başarılı doğrulama | 173 | 173 |
| Başarısız doğrulama | 24 | 24 |
| Başarı oranı | %87,82 | %87,82 |
| Ortalama yanıt süresi | 23 ms | 133 ms |
| Toplam süre | 6,771 sn | 14,958 sn |

Her iki ortamda aynı sayıda ve aynı türde
başarısız doğrulama elde edilmiştir.

24 başarısız doğrulama 11 farklı uygulama
hatasıyla ilişkilendirilmiştir. Bir uygulama
hatası birden fazla doğrulamayı etkileyebildiğinden
başarısız doğrulama sayısı ile farklı hata
sayısı aynı değildir.

Canlı serviste ortalama yanıt süresi yerel
ortama göre yaklaşık 5,78 kat yüksektir.

Ağ gecikmesi ve sunucu çalışma koşulları
bu farkın olası nedenleridir. Ancak bu
çalıştırma bir yük testi olmadığından
performans darboğazı hakkında kesin
bir sonuca varılmamıştır.

### 6.9 Canlı Servis Keşif Testleri

Toplu Postman çalıştırmasına ek olarak canlı
servise manuel HTTP istekleri gönderilmiştir.

Her bağımsız senaryo için yeni bir hesap
oluşturulmuştur.

#### 6.9.1 Sıfır TL Para Yatırma

Başlangıç bakiyesi 1000 TL olan ACTIVE
durumundaki STANDARD hesaba 0 TL yatırma
isteği gönderilmiştir.

R-2.2 gereksinimine göre isteğin HTTP 400
ile reddedilmesi beklenmektedir.

Gerçekte HTTP 200 dönmüş ve bakiye 1000 TL
olarak kalmıştır.

İşlem geçmişi sorgulandığında 0 TL tutarlı
DEPOSIT işleminin SUCCESS durumunda
kaydedildiği görülmüştür.

Böylece H-01 hatası canlı API üzerinde de
doğrulanmıştır.

<p align="center">
  <img src="img/Kesif-H01-Sifir-Tutar.png" alt="Sıfır TL yatırma keşif testi" width="750">
</p>

<p align="center">
  <img src="img/Kesif-H01-Islem-Gecmisi.png" alt="Sıfır TL işlem kaydı" width="750">
</p>

#### 6.9.2 Kapalı Hesaptan Para Çekme

Sıfır bakiyeli yeni bir STANDARD hesap
oluşturulmuş ve CLOSED durumuna geçirilmiştir.

Kapalı hesaptan 100 TL çekme isteği
gönderilmiştir.

| Kontrol | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|
| Hesap oluşturma | HTTP 201 | HTTP 201 | ✔ |
| Hesap kapatma | HTTP 200, CLOSED | HTTP 200, CLOSED | ✔ |
| Para çekme | HTTP 409 | HTTP 422 | ✘ H-11 |
| Son bakiye | 0 TL | 0 TL | ✔ |
| Son durum | CLOSED | CLOSED | ✔ |
| İşlem geçmişi | FAILED kaydı | Boş liste | ✘ H-12 |

Para çekme isteği hesap durumu nedeniyle
reddedilmesi gerekirken yetersiz bakiye
nedeniyle reddedilmiştir.

Hesabın bakiyesi ve durumu korunmuş,
ancak beklenen hata kodu dönmemiştir.

Reddedilen para çekme denemesine ait
FAILED işlem kaydı da oluşturulmamıştır.

Bu bulgular H-11 ve H-12 numaralı mevcut
hataların ek kanıtlarıdır.

- [Yeni hesap oluşturma](img/Kesif-H11-Hesap-Olusturma.png)
- [Hesap kapatma](img/Kesif-H11-Hesap-Kapatma.png)
- [Kapalı hesaptan para çekme](img/Kesif-H11-Kapali-Hesap-Cekim.png)
- [Hesabın son durumu](img/Kesif-H11-Son-Durum.png)
- [Başarısız işlemin geçmişi](img/Kesif-H12-Kapali-Hesap-Islem-Gecmisi.png)

### 6.10 Genel Değerlendirme

Entegrasyon ve Postman testleri sonucunda
servis katmanında tespit edilen hataların
API katmanındaki etkileri incelenmiştir.

H-13 numaralı mevcut olmayan hesabın HTTP 404
yerine HTTP 200 döndürmesi hatası API
entegrasyon testlerinde tespit edilmiştir.

Toplu Postman testleri ve manuel keşif
testleri birlikte değerlendirildiğinde canlı
serviste 12 farklı hata türü doğrulanmıştır.

H-10 numaralı tarih kontrolü hatası beyaz
kutu testlerinde tespit edilmiş olup canlı
serviste ayrıca doğrulanmamıştır.

Bu aşamaya kadar yalnızca canlı ortama
özgü yeni bir hata tespit edilmemiştir.

Eşzamanlılık altında oluşabilecek hatalar
performans testlerinde ayrıca incelenecektir.

Uygulamanın mevcut kasıtlı hatalarına
müdahale edilmemiştir.

### 6.11 Nihai Endpoint Kapsamı ve Ek Entegrasyon Testi

Teslim öncesi yapılan kapsam kontrolünde uygulamadaki 13 endpoint, mevcut entegrasyon test metotlarıyla karşılaştırılmıştır.

GET /api/accounts endpoint'i için olumlu test mevcut olmakla birlikte olumsuz istek senaryosunun eksik olduğu belirlenmiştir.

Bu endpoint herhangi bir zorunlu istek parametresi veya istek gövdesi almadığından desteklenmeyen bir yanıt formatı üzerinden negatif test hazırlanmıştır.

| Alan | Açıklama |
|---|---|
| Test metodu | `AccountControllerIntegrationTest.getAllAccounts_desteklenmeyenFormat_406Donmeli` |
| HTTP metodu | GET |
| Endpoint | /api/accounts |
| Accept başlığı | application/xml |
| Beklenen HTTP kodu | 406 Not Acceptable |
| Gerçekleşen HTTP kodu | 406 Not Acceptable |
| Test sonucu | PASS |

Bu test, API referansında belirtilen JSON yanıt formatı temel alınarak oluşturulan ek bir HTTP protokolü doğrulamasıdır.

#### Nihai Endpoint Kapsam Tablosu

| Metot | Endpoint | Pozitif test | Negatif test |
|---|---|---|---|
| POST | /api/accounts | Var | Var |
| GET | /api/accounts | Var | Var |
| GET | /api/accounts/{no} | Var | Var |
| POST | /api/accounts/{no}/deposit | Var | Var |
| POST | /api/accounts/{no}/withdraw | Var | Var |
| POST | /api/accounts/{no}/freeze | Var | Var |
| POST | /api/accounts/{no}/unfreeze | Var | Var |
| POST | /api/accounts/{no}/close | Var | Var |
| POST | /api/accounts/{no}/interest | Var | Var |
| GET | /api/accounts/{no}/transactions | Var | Var |
| POST | /api/transactions/transfer | Var | Var |
| GET | /api/transactions/{no} | Var | Var |
| GET | /api/accounts/{no}/summary | Var | Var |
| Toplam | 13 endpoint | 13/13 | 13/13 |

Tablodaki kapsam değerleri test senaryolarının varlığını ifade etmektedir. Uygulamadaki mevcut hataları yakalayan negatif testlerin tamamının başarılı olduğu anlamına gelmemektedir.

#### Güncel Regresyon Sonuçları

| Ölçüt | Sonuç |
|---|---:|
| Başarılı normal entegrasyon testi | 50 |
| Başarılı genel regresyon testi | 153 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Pozitif endpoint kapsamı | %100 |
| Negatif endpoint kapsamı | %100 |

Hata etiketli testler hariç tutularak gerçekleştirilen nihai regresyon çalıştırması BUILD SUCCESS sonucuyla tamamlanmıştır.

Bu ek test kapsamında uygulamanın üretim kodunda herhangi bir değişiklik yapılmamıştır. Önceden tespit edilen 14 farklı uygulama hatası korunmuştur.

<p align="center">
  <img src="img/IT-Son-Regresyon-153-Test.png" alt="153 başarılı regresyon testi" width="850">
</p>

<p align="center">
  <img src="img/IT-Son-Checkstyle.png" alt="Nihai Checkstyle denetim sonucu" width="850">
</p>

---

## 7. Performans Testi Sonuçları

### 7.1 Testin Amacı

Performans testinin amacı, BankAccount API
uygulamasının eşzamanlı kullanıcı yükü altındaki
yanıt sürelerini, işlem kapasitesini, hata
oranını ve veri tutarlılığını değerlendirmektir.

Özellikle aynı banka hesabına birden fazla
kullanıcının eşzamanlı para yatırması sonucunda
hesap bakiyesinin doğru güncellenip
güncellenmediği araştırılmıştır.

Testler Canlı Servis Rehberi Bölüm 4 esas
alınarak gerçekleştirilmiştir.

### 7.2 Test Ortamı ve Kullanılan Araçlar

| Özellik | Değer |
|---|---|
| Test aracı | Apache JMeter 5.6.3 |
| Java sürümü | OpenJDK 17 |
| İşletim sistemi | Windows |
| Test ortamı | Canlı BankAccount API |
| İletişim protokolü | HTTPS |
| Çalıştırma yöntemi | Non-GUI |
| Test tarihi | 13.12.2026 |

Canlı servis erişim tokenı güvenlik nedeniyle
test planına doğrudan yazılmamıştır.

Token ve hesap numarası JMeter özellikleri
üzerinden çalışma zamanında aktarılmıştır.

Test planı:

[bankaccount-yuk-testi.jmx](../performans/bankaccount-yuk-testi.jmx)

### 7.3 Yük Testi Senaryosu

Senaryo: Aynı hesaba eşzamanlı para yatırma.

| Parametre | Değer |
|---|---|
| Kullanıcı sayısı | 50 |
| Ramp-up süresi | 5 saniye |
| Test süresi | 60 saniye |
| Döngü sayısı | Infinite |
| Hesap türü | STANDARD |
| Başlangıç bakiyesi | 1000 TL |
| Her işlemde yatırılan tutar | 10 TL |
| İstekler arası bekleme | 1000 ms |
| HTTP metodu | POST |
| Endpoint | /api/accounts/{hesapNo}/deposit |
| Beklenen HTTP durum kodu | 200 |

Bütün sanal kullanıcılar aynı hesap üzerinde
para yatırma işlemi gerçekleştirmiştir.

Response Assertion bileşeni ile HTTP durum
kodunun 200 olması doğrulanmıştır.

### 7.4 Ön Deneme Testi

Asıl yük testinden önce bir kullanıcıyla
beş saniyelik bağlantı ve işlev kontrolü
gerçekleştirilmiştir.

| Ölçüt | Sonuç |
|---|---:|
| Başarılı istek | 3 |
| Başarısız istek | 0 |
| Ortalama yanıt süresi | 399 ms |
| Başlangıç bakiyesi | 1000 TL |
| Beklenen son bakiye | 1030 TL |
| Gerçekleşen son bakiye | 1030 TL |

Tek kullanıcılı deneme testinde bakiye
tutarlılığı sağlanmıştır.

<p align="center">
  <img src="../performans/sonuclar/JMeter-Deneme-Son-Bakiye.png" width="750" alt="Deneme testi son bakiyesi">
</p>

### 7.5 Asıl Yük Testi Sonuçları

Asıl performans testi için deneme hesabından
bağımsız yeni bir STANDARD hesap oluşturulmuştur.

<p align="center">
  <img src="../performans/sonuclar/JMeter-Yuk-Testi-Baslangic.png" width="750" alt="Yük testi başlangıç bakiyesi">
</p>

13.12.2026 tarihinde saat 10:22:15 ile
10:23:15 arasında 50 sanal kullanıcıyla
60 saniyelik yük testi gerçekleştirilmiştir.

| Senaryo | Kullanıcı Sayısı | Ort. Yanıt Süresi (ms) | 90p (ms) | Throughput (istek/sn) | Hata % |
|---|---:|---:|---:|---:|---:|
| Eşzamanlı para yatırma | 50 | 63,95 | 82 | 45,45 | 0 |

#### Ayrıntılı Performans Ölçümleri

| Ölçüt | Sonuç |
|---|---:|
| Toplam istek | 2675 |
| Başarılı istek | 2675 |
| Başarısız istek | 0 |
| HTTP başarı oranı | %100 |
| HTTP hata oranı | %0 |
| Ortalama yanıt süresi | 63,95 ms |
| Minimum yanıt süresi | 38 ms |
| Maksimum yanıt süresi | 1117 ms |
| Medyan | 55 ms |
| 90. persentil | 82 ms |
| 95. persentil | 102,20 ms |
| 99. persentil | 205,24 ms |
| Throughput | 45,45 istek/sn |
| APDEX | 0,999 |
| Alınan veri | 40,48 KB/sn |
| Gönderilen veri | 9,90 KB/sn |

Ölçümler JMeter HTML raporundaki Statistics
tablosundan alınmıştır.

Terminal özetinde ortalama yanıt süresi
63 ms ve throughput 44,5 istek/sn olarak
görülmüştür.

HTML raporundaki daha ayrıntılı değerler
ana sonuç tablosunda esas alınmıştır.
Throughput farkının ölçüm zaman aralıklarının
hesaplanma biçiminden kaynaklanabileceği
değerlendirilmiştir.

Ham test sonuçları:

[para-yatirma-50-kullanici.csv](../performans/sonuclar/para-yatirma-50-kullanici.csv)

<p align="center">
  <img src="../performans/sonuclar/JMeter-Statistics.png" width="950" alt="JMeter performans istatistikleri">
</p>

### 7.6 Performans Grafikleri

#### 7.6.1 İstek Başarı Oranı ve APDEX

<p align="center">
  <img src="../performans/sonuclar/JMeter-APDEX-Requests-Summary.png" width="950" alt="APDEX ve istek başarı oranı">
</p>

JMeter HTTP doğrulamalarına göre isteklerin
tamamı başarılı olmuştur.

APDEX değeri 0,999 olarak ölçülmüştür.
Bu değer, 500 ms tolerans ve 1500 ms
memnuniyetsizlik eşikleri altında
yanıt sürelerinin genel olarak düşük
olduğunu göstermektedir.

Ancak HTTP başarı oranı ve APDEX,
iş kurallarının doğruluğunu tek başına
garanti etmemektedir.

#### 7.6.2 Zamana Göre Yanıt Süresi

<p align="center">
  <img src="../performans/sonuclar/JMeter-Response-Times-Over-Time.png" width="950" alt="Zamana göre ortalama yanıt süresi">
</p>

Terminalde elde edilen dönemsel ölçümler:

| Zaman aralığı | İstek sayısı | Ort. yanıt süresi | Throughput |
|---|---:|---:|---:|
| İlk 15 saniye | 535 | 86 ms | 36,1 istek/sn |
| Sonraki 30 saniye | 1410 | 58 ms | 46,7 istek/sn |
| Son 15 saniye | 730 | 58 ms | 48,5 istek/sn |

İlk yüklenme aşamasından sonra ortalama
yanıt süresi düşmüştür.

HTML grafiğinin zaman çözünürlüğü bir
dakika olduğundan 60 saniyelik testin
ayrıntılı anlık değişimlerini göstermesi
sınırlıdır.

90. persentilin 82 ms olması, isteklerin
yaklaşık yüzde 90'ının 82 ms veya daha
kısa sürede tamamlandığını göstermektedir.

### 7.7 Eşzamanlılık ve Bakiye Tutarlılığı

Yük testi tamamlandıktan sonra Postman
üzerinden hesabın son bakiyesi sorgulanmıştır.

R-2.5 gereksinimine göre başarılı para yatırma
işleminde yeni bakiye, eski bakiye ile
yatırılan tutarın toplamına eşit olmalıdır.

Beklenen son bakiye:

B_son = B_ilk + (N × T)

B_son = 1000 + (2675 × 10)

B_son = 27750 TL

| Kontrol | Beklenen | Gerçekleşen |
|---|---:|---:|
| Başlangıç bakiyesi | 1000 TL | 1000 TL |
| Başarılı yatırma sayısı | 2675 | 2675 |
| Toplam yatırılan tutar | 26750 TL | 26750 TL |
| Son hesap bakiyesi | 27750 TL | 16890 TL |
| Bakiye farkı | 0 TL | 10860 TL |

Gerçekleşen bakiye, beklenen son bakiyeden
10860 TL daha düşüktür.

Beklenen son bakiyeye göre tutarsızlık
oranı yaklaşık yüzde 39,14'tür.

Yatırılması gereken toplam tutara göre
eksik bakiye artışı yaklaşık yüzde 40,60'tır.

Bu nedenle bakiye tutarlılığı testi
başarısız olmuştur.

<p align="center">
  <img src="../performans/sonuclar/JMeter-H14-Son-Bakiye.png" width="750" alt="Eşzamanlılık sonucunda yanlış hesap bakiyesi">
</p>

### 7.8 İşlem Geçmişinin Doğrulanması

Bakiye tutarsızlığının işlem kaydı
eksikliğinden kaynaklanıp kaynaklanmadığını
incelemek için işlem geçmişi sorgulanmıştır.

GET /api/accounts/{hesapNo}/transactions

Postman After response alanında JavaScript
kullanılarak işlem kayıtları doğrulanmıştır.

| Doğrulama | Beklenen | Gerçekleşen | Sonuç |
|---|---:|---:|---|
| Toplam işlem kaydı | 2675 | 2675 | PASS |
| SUCCESS durumundaki 10 TL DEPOSIT kaydı | 2675 | 2675 | PASS |
| Toplam başarılı yatırma tutarı | 26750 TL | 26750 TL | PASS |

<p align="center">
  <img src="../performans/sonuclar/JMeter-H14-Islem-Dogrulama.png" width="950" alt="İşlem geçmişi doğrulama sonuçları">
</p>

Ek kanıtlar:

- [İşlem geçmişi](../performans/sonuclar/JMeter-H14-Islem-Gecmisi.png)
- [Doğrulama kodu 1](../performans/sonuclar/JMeter-H14-Islem-Dogrulama-Kodu-01.png)
- [Doğrulama kodu 2](../performans/sonuclar/JMeter-H14-Islem-Dogrulama-Kodu-02.png)

Bütün yatırma işlemlerinin SUCCESS olarak
kaydedilmesine rağmen hesap bakiyesinin
eksik arttığı tespit edilmiştir.

Bu durum eşzamanlı bakiye güncellemelerinin
kaybolması (lost update) olasılığıyla
uyumludur.

Kesin kaynak kod nedeni canlı API testiyle
doğrulanmamıştır.

### 7.9 Genel Performans Değerlendirmesi

50 kullanıcılı yük altında 2675 HTTP isteği
başarıyla tamamlanmıştır.

Ortalama yanıt süresi 63,95 ms,
90. persentil 82 ms ve işlem kapasitesi
45,45 istek/sn olarak ölçülmüştür.

Test edilen yük düzeyinde belirgin bir
yanıt süresi darboğazı gözlemlenmemiştir.
Ancak farklı yük seviyeleri ve sunucu kaynak
ölçümleri incelenmediği için sistemin
maksimum kapasitesi belirlenmemiştir.

HTTP hata oranının yüzde sıfır olmasına
rağmen hesap bakiyesinde 10860 TL tutarında
tutarsızlık ortaya çıkmıştır.

Tek kullanıcılı ön denemede gözlemlenmeyen
bu hata, eşzamanlı yük testi sırasında
tespit edilmiştir.

Bulgu H-14 numarasıyla kritik seviyede
raporlanmıştır.

Uygulamanın yanıt süresi performansı ile
iş kurallarına uygunluğu ayrı ayrı
değerlendirilmelidir.

Tespit edilen uygulama hatasına kaynak
kod düzeyinde müdahale edilmemiştir.

---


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
aittir. Projenin sonraki aşamalarında gerçekleştirilen
güncel CI/CD çalıştırmasının sonuçları Bölüm 8.5'te
sunulmuştur.

### 8.5 Güncel CI/CD Pipeline Sonuçları

13 Aralık 2026 tarihinde performans ve eşzamanlılık testlerinin tamamlanmasının ardından GitHub Actions üzerinde BIL002 CI Pipeline #10 çalıştırılmıştır.

#### 8.5.1 Pipeline Çalışma Sonuçları

| Kontrol | Sonuç |
|---|---|
| Çalışma adı | BIL002 CI Pipeline #10 |
| Commit | 7afb970 |
| Dal | main |
| Tetikleyici | Push |
| Pipeline durumu | Success |
| Toplam çalışma süresi | 1 dakika 9 saniye |
| Checkstyle ihlali (yerel kontrol) | 0 |
| Başarılı normal regresyon testi (yerel kontrol) | 152 |
| Servis katmanı dal kapsamı | %98,21 |
| Artifact sayısı | 3 |

<p align="center">
  <img src="img/BankAccount-CI-Guncel-Pipeline.png" alt="Güncel BankAccount CI/CD Pipeline sonucu" width="750">
</p>

#### 8.5.2 Hata Etiketli Testlerin Güncel Sonuçları

| Ölçüt | Sonuç |
|---|---:|
| Toplam hata etiketli test | 47 |
| Hatayı yakalayan test | 47 |
| Başarılı olan hata etiketli test | 0 |
| Hata yakalama oranı | %100 |

<p align="center">
  <img src="img/BankAccount-CI-Hata-Testleri-Ozeti.png" alt="Hata etiketli testlerin GitHub Actions özeti" width="750">
</p>

Hata etiketli 47 testin tamamı beklenen başarısızlık sonucunu vermiştir. Hata etiketli testler normal regresyon testlerinden ayrı çalıştırılmıştır.

Bu nedenle hata testlerine ilişkin başarısızlık kayıtları bulunmasına rağmen genel CI/CD Pipeline sonucu başarılıdır.

Toplam 47 hata etiketli test, 47 farklı yazılım hatası anlamına gelmemektedir. Proje kapsamında farklı test teknikleri kullanılarak toplam 14 farklı uygulama hatası tespit edilmiştir. H-14 numaralı eşzamanlılık hatası JMeter ve Postman aracılığıyla ayrıca doğrulanmıştır.

#### 8.5.3 Oluşturulan Artifact Dosyaları

| Artifact | İçerik | Durum |
|---|---|---|
| checkstyle-report | Statik kod analizi sonuçları | Oluşturuldu |
| jacoco-report | Kod kapsamı sonuçları | Oluşturuldu |
| surefire-reports | Otomatik test sonuçları | Oluşturuldu |

#### 8.5.4 Genel Değerlendirme

GitHub Actions ile testlerin otomatik olarak çalıştırılması, test sonuçlarının raporlanması ve hata kanıtlarının saklanması sağlanmıştır.

Normal regresyon testleri ile hata etiketli testlerin ayrı değerlendirilmesi sayesinde uygulamadaki mevcut hatalar gizlenmeden sürekli entegrasyon sürecinin başarılı şekilde tamamlanması sağlanmıştır.


---

## 9. Bulunan Hatalar


| Hata No | Açıklama | Hangi Teknikle Bulundu | Etki Seviyesi |
|---|---|---|---|
| H-01 | Sıfır TL para yatırma işleminin reddedilmemesi | EP, BVA | Orta |
| H-02 | Negatif başlangıç bakiyesiyle hesap açma işleminin reddedilmemesi | EP | Yüksek |
| H-03 | Bakiyenin tamamının çekilememesi | BVA | Orta |
| H-04 | PREMIUM günlük çekim limitinin tam sınırında işlemin reddedilmesi | BVA | Orta |
| H-05 | Aktif olmayan hedef hesaba transferin reddedilmemesi | Karar tablosu | Yüksek |
| H-06 | Aynı hesaba transferin reddedilmemesi | Karar tablosu | Yüksek |
| H-07 | Sıfır olmayan bakiyeyle hesap kapatılabilmesi | Durum geçişi | Yüksek |
| H-08 | Dondurulmuş hesabın yeniden dondurulmasının reddedilmemesi | Durum geçişi | Yüksek |
| H-09 | Faiz hesaplamasında ondalık hassasiyet kaybı | Beyaz Kutu | Kritik |
| H-10 | Önceki günlerin çekimlerinin günlük limite dahil edilmesi | Beyaz Kutu | Orta |
| H-11 | Aktif olmayan hesaplardan para çekilebilmesi | Beyaz Kutu | Yüksek |
| H-12 | Başarısız para yatırma ve çekme kayıtlarının oluşturulmaması | Beyaz Kutu | Düşük |
| H-13 | Mevcut olmayan hesabın HTTP 404 yerine HTTP 200 döndürmesi | API / Entegrasyon | Orta |
| H-14 | Eşzamanlı para yatırma işlemlerinde bakiye güncelleme kaybı | Performans ve eşzamanlılık testi | Kritik |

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


### 9.5 H-05 — Aktif Olmayan Hedef Hesaba Transfer Hatası

| Alan | Açıklama |
|---|---|
| Hata No | H-05 |
| Açıklama | Hedef hesap FROZEN veya CLOSED durumunda olmasına rağmen transfer işlemi beklenen şekilde reddedilmemektedir. |
| İhlal edilen gereksinim | R-4.3 |
| Test ID | DT-03, DT-06 |
| Yakalayan test | `AccountServiceBlackBoxTest.transfer_hedefDondurulmus_reddedilmeli` |
| Yakalayan ek test | `AccountServiceBlackBoxTest.transfer_dt06_hedefKapali_reddedilmeli` |
| Hangi teknikle bulundu | Karar tablosu (DT) |
| Etki seviyesi | Yüksek |
| Hata etiketi | `@Tag("hata")` |
| Beklenen davranış | Aktif olmayan hedef hesaba transfer reddedilmeli, hesapların bakiyesi ve durumu korunmalıdır. |
| Gerçekleşen davranış | Her iki senaryoda da beklenen istisna fırlatılmamıştır. |
| Test sonucu | Başarısız (FAILURE) |

**Yeniden üretme adımları — DT-03:**

1. Başlangıç bakiyesi 1.000 TL olan STANDARD kaynak hesap oluşturulur.
2. Başlangıç bakiyesi 500 TL olan STANDARD hedef hesap oluşturulur.
3. Hedef hesap dondurularak FROZEN durumuna getirilir.
4. Kaynak hesaptan hedef hesaba 250 TL transfer yapılmak istenir.
5. Beklenen istisnanın fırlatılmadığı gözlemlenir.

**Yeniden üretme adımları — DT-06:**

1. Başlangıç bakiyesi 1.000 TL olan STANDARD kaynak hesap oluşturulur.
2. Başlangıç bakiyesi 0 TL olan STANDARD hedef hesap oluşturulur.
3. Hedef hesap kapatılarak CLOSED durumuna getirilir.
4. Kaynak hesaptan kapalı hedef hesaba 250 TL transfer yapılmak istenir.
5. Beklenen istisnanın fırlatılmadığı gözlemlenir.

**Alınan hata mesajı:**

`Expected java.lang.RuntimeException to be thrown, but nothing was thrown.`

**Etki değerlendirmesi:**

R-4.3 gereksinimine göre transfer işleminde hem
kaynak hem hedef hesabın ACTIVE durumda olması
zorunludur.

Aktif olmayan hedef hesapların reddedilmemesi,
yasaklı işlemin engellenmesine ilişkin iş
kuralının ihlal edilmesidir. Bu nedenle hata
Yüksek seviyede değerlendirilmiştir.

İki senaryo aynı gereksinimi ihlal ettiğinden
tek hata kaydı altında gruplandırılmıştır.
Ortak kök neden henüz doğrulanmamıştır.

Beklenen istisnanın fırlatılmaması nedeniyle
testlerdeki sonraki bakiye kontrolleri
çalışmamıştır. Bu aşamada yanlış bakiye
oluştuğuna ilişkin kesin bir sonuç
çıkarılmamıştır.

**Hata kanıtı:**

[Transfer karar tablosu test sonuçları — DT-03 ve DT-06](img/DT-Transfer-Test-Sonuclari.png)

### 9.6 H-06 — Aynı Hesaba Transfer Hatası

| Alan | Açıklama |
|---|---|
| Hata No | H-06 |
| Açıklama | Bir hesaptan aynı hesaba transfer işlemi beklenen şekilde reddedilmemektedir. |
| İhlal edilen gereksinim | R-4.4 |
| Test ID | DT-04 |
| Yakalayan test | `AccountServiceBlackBoxTest.transfer_ayniHesap_reddedilmeli` |
| Hangi teknikle bulundu | Karar tablosu (DT) |
| Etki seviyesi | Yüksek |
| Hata etiketi | `@Tag("hata")` |
| Beklenen davranış | Transfer reddedilmeli ve hesap bakiyesi 1.000 TL olarak korunmalıdır. |
| Gerçekleşen davranış | Beklenen istisna fırlatılmamıştır. |
| Test sonucu | Başarısız (FAILURE) |

**Yeniden üretme adımları:**

1. Başlangıç bakiyesi 1.000 TL olan STANDARD hesap oluşturulur.
2. Hesap ACTIVE durumda bırakılır.
3. Transfer işleminde kaynak ve hedef hesap numarası olarak aynı hesap numarası kullanılır.
4. 250 TL transfer yapılmak istenir.
5. Beklenen istisnanın fırlatılmadığı gözlemlenir.

**Alınan hata mesajı:**

`Expected java.lang.RuntimeException to be thrown, but nothing was thrown.`

**Etki değerlendirmesi:**

R-4.4 gereksinimine göre bir hesaptan aynı hesaba
transfer yapılması yasaktır.

Uygulamanın bu işlemi beklenen şekilde
reddetmemesi iş kuralı ihlali olduğundan
hata Yüksek seviyede değerlendirilmiştir.

Beklenen istisna fırlatılmadığı için sonraki
bakiye kontrolü çalışmamıştır. İşlem sonucunda
yanlış bakiye veya para kaybı oluşup oluşmadığı
henüz doğrulanmamıştır.

**Hata kanıtı:**

[Transfer karar tablosu test sonuçları — DT-04](img/DT-Transfer-Test-Sonuclari.png)


### 9.7 H-07 — Sıfır Olmayan Bakiyeyle Hesap Kapatma Hatası

| Alan | Açıklama |
|---|---|
| Hata No | H-07 |
| Açıklama | Sıfır olmayan bakiyeye sahip ACTIVE ve FROZEN hesapların kapatılabilmesi |
| İhlal edilen gereksinim | R-7.2, G-4 |
| Test ID | ST-04, ST-08 |
| Yakalayan test | `AccountServiceBlackBoxTest.hesap_st04_aktifBakiyeliKapatma_reddedilmeli` |
| Yakalayan ek test | `AccountServiceBlackBoxTest.hesap_st08_dondurulmusBakiyeliKapatma_reddedilmeli` |
| Hangi teknikle bulundu | Durum geçiş testi (ST) |
| Etki seviyesi | Yüksek |
| Hata etiketi | `@Tag("hata")` |
| Beklenen davranış | Bakiyesi sıfır olmayan hesabın kapatılması reddedilmeli, bakiye ve mevcut hesap durumu korunmalıdır. |
| Gerçekleşen davranış | İstisna fırlatılmadan hesap CLOSED durumuna geçirilmiştir. |
| Test sonucu | Başarısız (FAILURE) |

**Yeniden üretme adımları — ST-04:**

1. Başlangıç bakiyesi 1.000 TL olan STANDARD hesap oluşturulur.
2. Hesabın ACTIVE durumda olduğu doğrulanır.
3. closeAccount metodu çağrılır.
4. Beklenen istisnanın fırlatılmadığı gözlemlenir.
5. Hesabın durumunun CLOSED olduğu görülür.

**Yeniden üretme adımları — ST-08:**

1. Başlangıç bakiyesi 1.000 TL olan STANDARD hesap oluşturulur.
2. Hesap dondurularak FROZEN durumuna getirilir.
3. closeAccount metodu çağrılır.
4. Beklenen istisnanın fırlatılmadığı gözlemlenir.
5. Hesabın durumunun CLOSED olduğu görülür.

**Alınan hata mesajları:**

ST-04:

`Expected java.lang.RuntimeException to be thrown, but nothing was thrown.`

`expected: <ACTIVE> but was: <CLOSED>`

ST-08:

`Expected java.lang.RuntimeException to be thrown, but nothing was thrown.`

`expected: <FROZEN> but was: <CLOSED>`

**Etki değerlendirmesi:**

R-7.2 gereksinimine göre hesap bakiyesi tam
olarak sıfır olmadan hesap kapatılamaz.

Her iki senaryoda da hesap kapatma işlemi
beklenen şekilde reddedilmemiş ve hesap
CLOSED durumuna geçirilmiştir.

CLOSED durumunun son durum olması nedeniyle
müşterinin mevcut bakiyesine erişememesi
riski oluşmaktadır.

İş kuralının ihlal edildiği ve hesap durumunun
hatalı değiştirildiği doğrulanmıştır. Doğrudan
para kaybı henüz kanıtlanmadığından hata
Yüksek seviyede değerlendirilmiştir.

İki test aynı gereksinim ihlalini ortaya
çıkardığından tek hata kaydı altında
gruplandırılmıştır. Ortak kök neden henüz
doğrulanmamıştır.

İlgili testler hata etiketiyle işaretlenmiş
ve uygulamanın mevcut kaynak koduna müdahale
edilmemiştir.

**Hata kanıtı:**

[Durum geçiş testi sonuçları — ST-04 ve ST-08](img/ST-Genel-Test-Sonuclari.png)

### 9.8 H-08 — Dondurulmuş Hesabın Yeniden Dondurulması Hatası

| Alan | Açıklama |
|---|---|
| Hata No | H-08 |
| Açıklama | FROZEN durumundaki hesabın yeniden dondurulmasının reddedilmemesi |
| İhlal edilen gereksinim | R-5.1 |
| Test ID | ST-05 |
| Yakalayan test | `AccountServiceBlackBoxTest.hesap_st05_tekrarDondurma_reddedilmeli` |
| Hangi teknikle bulundu | Durum geçiş testi (ST) |
| Etki seviyesi | Yüksek |
| Hata etiketi | `@Tag("hata")` |
| Beklenen davranış | Yeniden dondurma işlemi reddedilmeli, hesabın FROZEN durumu ve bakiyesi korunmalıdır. |
| Gerçekleşen davranış | Beklenen istisna fırlatılmamış, hesap FROZEN durumunda kalmıştır. |
| Test sonucu | Başarısız (FAILURE) |

**Yeniden üretme adımları:**

1. Başlangıç bakiyesi 1.000 TL olan STANDARD hesap oluşturulur.
2. freezeAccount metodu çağrılarak hesap dondurulur.
3. Hesabın FROZEN durumunda olduğu doğrulanır.
4. Aynı hesap için freezeAccount metodu yeniden çağrılır.
5. Beklenen istisnanın fırlatılmadığı gözlemlenir.
6. Hesabın FROZEN durumunda kaldığı doğrulanır.

**Alınan hata mesajı:**

`Expected java.lang.RuntimeException to be thrown, but nothing was thrown.`

**Etki değerlendirmesi:**

R-5.1 gereksinimine göre yalnızca ACTIVE
durumundaki hesaplar dondurulabilir.

Zaten FROZEN durumunda olan hesabın yeniden
dondurulma girişimi reddedilmelidir.

Hesabın durumu değişmemiş olsa da işlemin
beklenen şekilde reddedilmemesi açık bir
iş kuralı ihlalidir.

Bu nedenle hata Yüksek seviyede
değerlendirilmiştir.

İlgili test hata etiketiyle işaretlenmiş
ve uygulamanın mevcut kaynak koduna
müdahale edilmemiştir.

**Hata kanıtı:**

[Durum geçiş testi sonuçları — ST-05](img/ST-Genel-Test-Sonuclari.png)


### 9.9 H-09 — Faiz Hesaplamasında Hassasiyet Kaybı

| Alan | Açıklama |
|---|---|
| Hata No | H-09 |
| İhlal edilen gereksinim | R-8.3, R-8.4, R-8.5 |
| Test ID | WB-01, WB-02 |
| Test tekniği | Beyaz kutu |
| Etki seviyesi | Kritik |
| Yakalayan test | `AccountServiceWhiteBoxTest.calculateInterest_standartHesap_dogruFaiz` |
| Yakalayan test | `AccountServiceWhiteBoxTest.calculateInterest_premiumHesap_dogruFaiz` |
| Beklenen davranış | Aylık faizin kuruşa yuvarlanarak bakiyeye eklenmesi |
| Gerçekleşen davranış | Faizin ondalık kısmının kaybolması |
| Test sonucu | Başarısız (FAILURE) |

#### Yeniden Üretme Adımları

1. 1000 TL bakiyeli STANDARD hesap oluşturulur.
2. calculateInterest metodu çağrılır.
3. Bakiye ve işlem geçmişindeki faiz tutarı kontrol edilir.
4. Aynı işlemler PREMIUM hesap için tekrarlanır.

| Hesap Türü | Beklenen Faiz | Gerçekleşen Faiz | Beklenen Bakiye | Gerçekleşen Bakiye |
|---|---:|---:|---:|---:|
| STANDARD | 2,50 TL | 2,00 TL | 1002,50 TL | 1002,00 TL |
| PREMIUM | 4,17 TL | 4,00 TL | 1004,17 TL | 1004,00 TL |

#### Değerlendirme

Kaynak kodunda bakiye longValue() ile tam sayıya dönüştürülmekte
ve faiz hesabı tam sayı aritmetiği ile gerçekleştirilmektedir.

Sonucun double türündeki değişkene atanması, kaybolan ondalık
kısmı geri getirmemektedir.

Hata hem hesap bakiyesini hem de işlem geçmişindeki faiz tutarını
etkilemektedir. İlgili testler @Tag("hata") ile etiketlenmiştir.

<p align="center">
  <img src="img/WB-Ilk-Test-Sonuclari.png" alt="H-09 faiz hesaplama hatası" width="750">
</p>

### 9.10 H-10 — Günlük Çekim Limitinde Tarih Kontrolü Hatası

| Alan | Açıklama |
|---|---|
| Hata No | H-10 |
| İhlal edilen gereksinim | R-3.5, Gereksinimler Bölüm 3 |
| Test ID | WB-10 |
| Test tekniği | Beyaz kutu |
| Etki seviyesi | Orta |
| Yakalayan test | `AccountServiceWhiteBoxTest.withdraw_oncekiGunLimitDisindaOlmali` |
| Beklenen davranış | Önceki günün çekiminin bugünkü limite dahil edilmemesi |
| Gerçekleşen davranış | Önceki günün çekiminin de günlük toplama eklenmesi |
| Test sonucu | Başarısız (FAILURE) |

#### Yeniden Üretme Adımları

1. 10000 TL bakiyeli STANDARD hesap oluşturulur.
2. Hesaptan 4000 TL çekilir.
3. TransactionRepository kullanılarak çekim kaydının tarihi
   bir önceki güne alınır.
4. Bugün için 2000 TL çekim yapılmak istenir.
5. İşlemin başarılı olması ve bakiyenin 4000 TL olması beklenir.
6. Günlük limit aşımı istisnası gözlemlenir.

#### Hata Mesajı

`LimitExceededException: Günlük çekim limiti aşıldı: 5000.0 TL`

#### Değerlendirme

TransactionService sınıfındaki getDailyWithdrawalTotal metodu
işlemleri hesap numarası, işlem türü ve SUCCESS durumuna göre
filtrelemekte ancak işlem tarihini kontrol etmemektedir.

Bu nedenle önceki günlerin çekimleri de günlük limite dahil
edilmektedir.

İlgili test @Tag("hata") ile etiketlenmiştir.

[H-10 terminal hata kanıtı](img/WB-Ikinci-Test-Sonuclari.png)

### 9.11 H-11 — Aktif Olmayan Hesaplardan Para Çekme Hatası

| Alan | Açıklama |
|---|---|
| Hata No | H-11 |
| İhlal edilen gereksinim | R-3.3 |
| Test ID | WB-11, WB-12 |
| Test tekniği | Beyaz kutu |
| Etki seviyesi | Yüksek |
| Yakalayan test | `AccountServiceWhiteBoxTest.withdraw_dondurulmusHesap_reddedilmeli` |
| Yakalayan test | `AccountServiceWhiteBoxTest.withdraw_kapaliHesap_reddedilmeli` |
| Beklenen davranış | Çekimin reddedilmesi ve bakiyenin korunması |
| Gerçekleşen davranış | Çekimin başarılı olması ve bakiyenin azalması |
| Test sonucu | Başarısız (FAILURE) |

#### Yeniden Üretme Adımları

1. 1000 TL bakiyeli STANDARD hesap oluşturulur.
2. Hesap FROZEN durumuna getirilir.
3. Hesaptan 100 TL çekilmeye çalışılır.
4. İstisna oluşmadığı ve bakiyenin 900 TL'ye düştüğü gözlemlenir.
5. CLOSED durumundaki hesap için de aynı davranış araştırılır.

CLOSED hesap testi için AccountRepository kullanılarak
1000 TL bakiyeli kontrollü bir kapalı hesap verisi hazırlanmıştır.
Bu veri, durum kontrolünü bakiye kontrolünden bağımsız olarak
incelemek amacıyla oluşturulmuştur.

| Hesap Durumu | Beklenen Bakiye | Gerçekleşen Bakiye |
|---|---:|---:|
| FROZEN | 1000 TL | 900 TL |
| CLOSED (kontrollü test verisi) | 1000 TL | 900 TL |

#### Değerlendirme

AccountService sınıfındaki withdraw metodunda hesap durumunu
kontrol eden requireActive çağrısı bulunmamaktadır.

Bu nedenle aktif olmayan hesaplardan para çekilmesi
engellenmemektedir.

İlgili iki test @Tag("hata") ile etiketlenmiştir.

[H-11 terminal hata kanıtı](img/WB-Ikinci-Test-Sonuclari.png)

### 9.12 H-12 — Başarısız İşlem Kaydı Oluşturulmaması

| Alan | Açıklama |
|---|---|
| Hata No | H-12 |
| İhlal edilen gereksinim | R-2.7, R-3.8, Gereksinimler Bölüm 6 |
| Test ID | WB-16, WB-17 |
| Test tekniği | Beyaz kutu |
| Etki seviyesi | Düşük |
| Yakalayan test | `AccountServiceWhiteBoxTest.deposit_basarisizIslemKaydi_olusturulmali` |
| Yakalayan test | `AccountServiceWhiteBoxTest.withdraw_basarisizIslemKaydi_olusturulmali` |
| Beklenen davranış | Reddedilen işlemin FAILED olarak kaydedilmesi |
| Gerçekleşen davranış | İşlem kaydının oluşturulmaması |
| Test sonucu | Başarısız (FAILURE) |

#### Yeniden Üretme Adımları

1. 1000 TL bakiyeli STANDARD hesap oluşturulur.
2. Hesaba -100 TL yatırılmaya çalışılır.
3. İşlemin reddedildiği ve bakiyenin korunduğu doğrulanır.
4. İşlem geçmişinde FAILED kaydı aranır.
5. Ayrı bir 1000 TL bakiyeli hesapta 1500 TL çekim denenir.
6. Başarısız çekim için işlem kaydı kontrol edilir.

| İşlem | Beklenen Kayıt Sayısı | Gerçekleşen Kayıt Sayısı |
|---|---:|---:|
| Negatif tutarlı yatırma | 1 | 0 |
| Yetersiz bakiyeli çekim | 1 | 0 |

#### Hata Mesajı

`expected: <1> but was: <0>`

#### Değerlendirme

Para yatırma ve çekme metotlarında reddedilen işlemler için
FAILED kayıt oluşturma mekanizması bulunmamaktadır.

TransactionService.record metodu mevcut haliyle SUCCESS
durumunda kayıt oluşturmaktadır.

İşlem geçmişinin eksik olması finansal işlem takibini ve
denetlenebilirliği olumsuz etkilemektedir.

İlgili iki test @Tag("hata") ile etiketlenmiştir.
Uygulamanın mevcut kaynak koduna müdahale edilmemiştir.

<p align="center">
  <img src="img/WB-Ikinci-Test-Sonuclari.png" alt="H-10 H-11 ve H-12 hata kanıtları" width="750">
</p>

### 9.13 Mevcut Hataların BDD Senaryolarıyla Doğrulanması

Davranış Odaklı Geliştirme (BDD) kapsamında hazırlanan
senaryolar ile önceki test aşamalarında tespit edilen
gereksinim ihlalleri yeniden doğrulanmıştır.

| Hata No | Feature Dosyası | Doğrulanan Davranış | Başarısız Senaryo Sayısı |
|---|---|---|---:|
| H-02 | hesap_acma.feature | Negatif başlangıç bakiyesiyle hesap açılması | 1 |
| H-03 | para_cekme.feature | Bakiyenin tamamının çekilememesi | 1 |
| H-05 | transfer.feature | FROZEN ve CLOSED durumundaki hedef hesaplara transfer yapılabilmesi | 2 |
| H-06 | transfer.feature | Aynı hesaba transfer yapılabilmesi | 1 |
| H-07 | hesap_durumu.feature | Sıfır olmayan bakiyeli ACTIVE ve FROZEN hesapların kapatılabilmesi | 2 |
| H-08 | hesap_durumu.feature | Dondurulmuş hesabın yeniden dondurulabilmesi | 1 |
| H-09 | faiz_hesaplama.feature | Faiz hesaplamasında hassasiyet kaybı | 3 |
| H-11 | para_cekme.feature | Dondurulmuş hesaptan para çekilebilmesi | 1 |
| **Toplam** | | **8 farklı uygulama hatası** | **12** |

#### Test Kanıtı

<p align="center">
  <img src="img/BDD-Genel-Hata-Test-Sonuclari.png" width="900">
</p>

#### Değerlendirme

BDD testleri kapsamında 12 hata etiketli senaryo
çalıştırılmış ve tamamı beklenen şekilde başarısız olmuştur.

Bu senaryolar, önceki kara kutu ve beyaz kutu
testlerinde tespit edilen sekiz farklı uygulama
hatasını yeniden doğrulamıştır.

Aynı uygulama hatasını tespit eden birden fazla
senaryo yeni bir hata olarak değerlendirilmemiştir.

Bu nedenle toplam farklı uygulama hatası sayısı 12
olarak korunmuştur.

İlgili BDD senaryoları `@hata` etiketi ile
işaretlenmiş ve uygulamanın mevcut kasıtlı
hatalarına müdahale edilmemiştir.


### 9.14 H-13 — Mevcut Olmayan Hesabın Yanlış HTTP Kodu Döndürmesi

| Alan | Açıklama |
|---|---|
| Hata No | H-13 |
| Açıklama | Mevcut olmayan bir hesap sorgulandığında HTTP 404 yerine HTTP 200 dönmektedir. |
| İhlal edilen gereksinim | R-10.2, Gereksinimler Bölüm 7 |
| Test tekniği | API, entegrasyon ve Postman |
| Etki seviyesi | Orta |
| Yakalayan test | AccountControllerIntegrationTest.getAccount_bulunamayan_404Donmeli |

#### Yeniden Üretme Adımları

1. Sistemde bulunmayan 0000000000 hesap numarasını belirle.
2. GET /api/accounts/0000000000 isteğini gönder.
3. HTTP durum kodunu ve yanıt gövdesini incele.

#### Beklenen Sonuç

HTTP 404 Not Found durum kodu ve hata
bilgilerini içeren JSON yanıtı dönmelidir.

#### Gerçekleşen Sonuç

HTTP 200 OK durum kodu dönmüştür.
Beklenen hata nesnesi elde edilmemiştir.

Bu durum API tüketicisinin mevcut olmayan
hesabı başarılı bir sorgu olarak
değerlendirmesine neden olabilir.

Hata hem yerel hem canlı servis üzerinde
doğrulanmıştır.

#### Test Kanıtları

- [Java entegrasyon testi](img/IT-Ilk-Test-Sonuclari.png)
- [Yerel Postman hata kanıtı](img/Postman-Yerel-Hata-Sonuclari-01.png)
- [Canlı Postman hata kanıtı](img/Postman-Canli-Hata-Sonuclari-01.png)

### 9.15 Mevcut Hataların Canlı API Üzerinde Doğrulanması

Canlı servis üzerinde gerçekleştirilen toplu
Postman çalıştırmasında 197 doğrulamadan 24'ü
başarısız olmuştur.

| Hata No | İhlal edilen gereksinim | Yeniden üretme işlemi | Beklenen | Gerçekleşen | Başarısız doğrulama |
|---|---|---|---|---|---:|
| H-02 | R-1.4 | Negatif başlangıç bakiyesiyle hesap aç | HTTP 400 | HTTP 201 | 2 |
| H-13 | R-10.2 | Mevcut olmayan hesabı sorgula | HTTP 404 | HTTP 200 | 2 |
| H-03 | R-3.4 | Hesabın tamamını çek | HTTP 200 | HTTP 422 | 2 |
| H-11 | R-3.3, G-4 | 1000 TL bakiyeli hesabı dondur, 100 TL çek | HTTP 409, 1000 TL | HTTP 200, 900 TL | 3 |
| H-07 | R-7.2, G-4 | Bakiyeli ACTIVE hesabı kapat | HTTP 409, ACTIVE | HTTP 200, CLOSED | 3 |
| H-08 | R-5.1 | Dondurulmuş hesabı tekrar dondur | HTTP 409 | HTTP 200 | 2 |
| H-05 | R-4.3, G-4 | Aktif olmayan hedef hesaba 250 TL transfer et | HTTP 409, bakiyeler değişmemeli | HTTP 200, kaynak 750 TL, hedef 750 TL | 4 |
| H-06 | R-4.4 | Aynı hesaba transfer yap | HTTP 400 | HTTP 200 | 2 |
| H-09 | R-8.3 | 1000 TL STANDARD hesaba faiz uygula | 1002,50 TL | 1002 TL | 1 |
| H-12 | R-9.2 | Limit üstü yatırma denemesinden sonra geçmişi sorgula | FAILED kaydı | Boş liste | 1 |
| H-04 | R-3.5 | PREMIUM hesapta günlük toplam 20000 TL çekime ulaş | HTTP 200 | HTTP 422 | 2 |
| Toplam | | | | | 24 |

Bu doğrulamalar 11 farklı uygulama hatasıyla
ilişkilendirilmiştir.

#### Canlı Servis Test Kanıtları

- [Canlı hata kanıtları 1](img/Postman-Canli-Hata-Sonuclari-01.png)
- [Canlı hata kanıtları 2](img/Postman-Canli-Hata-Sonuclari-02.png)
- [Canlı hata kanıtları 3](img/Postman-Canli-Hata-Sonuclari-03.png)
- [Canlı hata kanıtları 4](img/Postman-Canli-Hata-Sonuclari-04.png)

### 9.16 Manuel Canlı Servis Keşif Bulguları

#### H-01 Ek Kanıtı — Sıfır Tutarın Başarılı Kaydedilmesi

İhlal edilen gereksinim: R-2.2.

Yeniden üretme adımları:

1. Başlangıç bakiyesi 1000 TL olan yeni bir STANDARD hesap oluştur.
2. POST /api/accounts/{hesapNo}/deposit isteğini 0 TL tutarla gönder.
3. HTTP durum kodunu kontrol et.
4. GET /api/accounts/{hesapNo}/transactions isteğini gönder.
5. İşlem kaydının tutarını ve durumunu incele.

Beklenen sonuç: Sıfır TL yatırma isteği
HTTP 400 ile reddedilmelidir.

Gerçekleşen sonuç: HTTP 200 dönmüş ve
0 TL tutarlı DEPOSIT işlemi SUCCESS
durumuyla kaydedilmiştir.

Bakiye 1000 TL olarak kalmıştır.

Kanıtlar:

- [Sıfır tutar isteği](img/Kesif-H01-Sifir-Tutar.png)
- [Başarılı olarak kaydedilen sıfır tutarlı işlem](img/Kesif-H01-Islem-Gecmisi.png)

#### H-11 Ek Kanıtı — Kapalı Hesapta Yanlış Hata Kodu

İhlal edilen gereksinim: R-3.3 ve
Gereksinimler Bölüm 7.

Yeniden üretme adımları:

1. Sıfır bakiyeli yeni bir STANDARD hesap oluştur.
2. POST /api/accounts/{hesapNo}/close isteğiyle hesabı kapat.
3. Hesabın CLOSED durumunda olduğunu doğrula.
4. POST /api/accounts/{hesapNo}/withdraw isteğini 100 TL tutarla gönder.
5. HTTP durum kodunu ve hata mesajını incele.
6. Hesabın bakiye ve durumunu tekrar sorgula.

Beklenen sonuç: HTTP 409 Conflict dönmelidir.

Gerçekleşen sonuç: HTTP 422 Unprocessable
Entity ve Yetersiz bakiye mesajı dönmüştür.

Çekim işlemi gerçekleşmemiş, bakiye 0 TL
ve hesap durumu CLOSED olarak korunmuştur.

Kanıtlar:

- [Hesap oluşturma](img/Kesif-H11-Hesap-Olusturma.png)
- [Hesap kapatma](img/Kesif-H11-Hesap-Kapatma.png)
- [Kapalı hesaptan çekim](img/Kesif-H11-Kapali-Hesap-Cekim.png)
- [Son hesap durumu](img/Kesif-H11-Son-Durum.png)

#### H-12 Ek Kanıtı — Başarısız Çekim Kaydının Eksikliği

İhlal edilen gereksinimler: R-3.8, R-9.2.

Yeniden üretme adımları:

1. Sıfır bakiyeli kapalı hesap oluştur.
2. Hesaptan 100 TL çekmeyi dene.
3. İşlemin reddedildiğini doğrula.
4. GET /api/accounts/{hesapNo}/transactions isteğini gönder.

Beklenen sonuç: WITHDRAWAL tipinde,
FAILED durumunda işlem kaydı bulunmalıdır.

Gerçekleşen sonuç: HTTP 200 dönmüş,
ancak işlem geçmişi boş liste olarak
gelmiştir.

Kanıt:

- [Eksik başarısız işlem kaydı](img/Kesif-H12-Kapali-Hesap-Islem-Gecmisi.png)

### 9.17 Güncel Hata Değerlendirmesi

Kara kutu, beyaz kutu, BDD ve API
entegrasyon testleri sonucunda toplam
13 farklı uygulama hatası tespit edilmiştir.

Canlı servis üzerinde 12 farklı hata türü
doğrulanmıştır.

H-10 tarih kontrolü hatası yalnızca yerel
beyaz kutu testiyle doğrulanmıştır.

Bu aşamaya kadar yalnızca canlı serviste
ortaya çıkan bağımsız bir hata bulunmamıştır.

H-13 hatası API katmanına özgü bir
davranış olup hem yerel hem canlı
serviste gözlemlenmiştir.

Eşzamanlılık kaynaklı yeni bulgular,
performans testleri tamamlandıktan
sonra değerlendirilecektir.

---

### 9.18 H-14 — Eşzamanlı Para Yatırma İşlemlerinde Bakiye Kaybı

| Alan | Açıklama |
|---|---|
| Hata No | H-14 |
| Açıklama | Eşzamanlı başarılı para yatırma işlemleri sonrasında hesap bakiyesinin eksik güncellenmesi |
| İhlal edilen gereksinim | R-2.5 |
| Test tekniği | Performans ve eşzamanlılık testi |
| Test ortamı | Canlı servis |
| Etki seviyesi | Kritik |
| Kullanılan araçlar | Apache JMeter ve Postman |
| Test tarihi | 13.12.2026 |

#### Yeniden Üretme Adımları

1. Başlangıç bakiyesi 1000 TL olan yeni bir
   STANDARD hesap oluştur.
2. Hesabın ACTIVE durumunda olduğunu doğrula.
3. JMeter üzerinde 50 eşzamanlı kullanıcı tanımla.
4. Ramp-up süresini 5 saniye olarak ayarla.
5. Test süresini 60 saniye olarak belirle.
6. Kullanıcıların aynı hesaba 10 TL tutarında
   para yatırmasını sağla.
7. İstekler arasında 1000 ms bekleme uygula.
8. HTTP 200 doğrulamasını etkinleştir.
9. Yük testi tamamlandığında başarılı istek
   sayısını belirle.
10. GET /api/accounts/{hesapNo} isteğiyle
    son hesap bakiyesini sorgula.
11. İşlem geçmişini sorgulayarak başarılı
    yatırma kayıtlarının sayısını doğrula.
12. Beklenen ve gerçekleşen bakiyeyi karşılaştır.

#### Beklenen Sonuç

R-2.5 gereksinimine göre her başarılı
yatırma işlemi hesap bakiyesini yatırılan
tutar kadar artırmalıdır.

2675 başarılı yatırma işlemi için:

Beklenen bakiye = 1000 + (2675 × 10)

Beklenen bakiye = 27750 TL

#### Gerçekleşen Sonuç

2675 HTTP isteğinin tamamı başarılı
olmuştur.

İşlem geçmişinde 2675 adet SUCCESS
durumunda ve 10 TL tutarında DEPOSIT
kaydı bulunmaktadır.

Ancak hesap bakiyesi 16890 TL olarak
sorgulanmıştır.

Beklenen ve gerçekleşen bakiye arasındaki
fark 10860 TL'dir.

#### Hatanın Etkisi

Uygulama yatırma işlemlerini başarılı
olarak bildirmesine rağmen yatırılan
tutarların tamamını hesap bakiyesine
yansıtmamaktadır.

Bu durum hesap bakiyesi ile işlem
geçmişinin birbirinden farklı finansal
sonuçlar göstermesine neden olmaktadır.

Mali veri bütünlüğünün bozulması nedeniyle
hatanın etki seviyesi Kritik olarak
belirlenmiştir.

#### Olası Teknik Neden

Gözlemlenen davranış, eşzamanlı işlemlerin
aynı bakiye değerini okuyarak birbirlerinin
güncellemelerini geçersiz kılması
(lost update) olasılığıyla uyumludur.

Bu açıklama olası teknik nedendir;
kaynak kod düzeyinde kesin olarak
doğrulanmamıştır.

#### Test Kanıtları

- [JMeter test planı](../performans/bankaccount-yuk-testi.jmx)
- [Ham CSV sonuçları](../performans/sonuclar/para-yatirma-50-kullanici.csv)
- [Başlangıç bakiyesi](../performans/sonuclar/JMeter-Yuk-Testi-Baslangic.png)
- [Performans istatistikleri](../performans/sonuclar/JMeter-Statistics.png)
- [Gerçekleşen son bakiye](../performans/sonuclar/JMeter-H14-Son-Bakiye.png)
- [İşlem geçmişi](../performans/sonuclar/JMeter-H14-Islem-Gecmisi.png)
- [İşlem geçmişi doğrulamaları](../performans/sonuclar/JMeter-H14-Islem-Dogrulama.png)

### 9.19 Eşzamanlılık Testi Sonrası Hata Değerlendirmesi

Performans testi öncesinde 13 farklı
uygulama hatası tespit edilmiştir.

Canlı servis üzerinde gerçekleştirilen
eşzamanlı yük testi sonucunda H-14
numaralı yeni hata tespit edilmiş ve
toplam farklı hata sayısı 14'e yükselmiştir.

| Hata değerlendirmesi | Sayı |
|---|---:|
| Performans testi öncesinde bulunan hatalar | 13 |
| Eşzamanlı yük altında bulunan yeni hata | 1 |
| Toplam farklı hata | 14 |
| Canlı serviste doğrulanan farklı hata | 13 |

H-10 numaralı tarih kontrolü hatası
yerel beyaz kutu testiyle doğrulanmıştır.

H-14 numaralı bakiye tutarsızlığı hatası
ise yalnızca eşzamanlı yük testi sırasında
gözlemlenmiştir.

Bu bulgu, HTTP durum kodu doğrulamalarının
yanı sıra iş kuralları ve veri bütünlüğünün
de test edilmesi gerektiğini göstermektedir.

---



---

## 10. Sonuç ve Değerlendirme

Bu dönem projesi kapsamında BankAccount API uygulaması farklı yazılım doğrulama ve sınama teknikleri kullanılarak sistematik biçimde test edilmiştir.

### 10.1 Genel Test Sonuçları

| Test tekniği | Elde edilen sonuç |
|---|---|
| Statik test | 0 Checkstyle ihlali |
| Kara kutu testi | 64 test vakası, 53 başarılı, 11 başarısız |
| Beyaz kutu testi | %98,21 servis katmanı dal kapsamı |
| TDD | Red-Green-Refactor döngüsü tamamlandı |
| BDD | 46 senaryo, 34 başarılı normal senaryo, 12 hata senaryosu |
| Entegrasyon testi | 50 başarılı normal entegrasyon testi |
| Genel regresyon testi | 153 başarılı test |
| Pozitif endpoint kapsamı | %100 (13/13) |
| Negatif endpoint kapsamı | %100 (13/13) |
| Yerel Postman testi | 197 doğrulama, 173 başarılı, 24 başarısız |
| Canlı Postman testi | 197 doğrulama, 173 başarılı, 24 başarısız |
| JMeter yük testi | 50 kullanıcı, 2675 istek, %0 HTTP hata oranı |
| Ortalama yanıt süresi | 63,95 ms |
| P95 yanıt süresi | 102,20 ms |
| Toplam farklı uygulama hatası | 14 |
| Canlı serviste doğrulanan hata | 13 |

Tablodaki test sayıları farklı test katmanlarına ait olduğundan birbirleriyle toplanarak toplam bağımsız test sayısı olarak değerlendirilmemelidir.

### 10.2 Tespit Edilen Hataların Değerlendirilmesi

Test çalışmaları sonucunda toplam 14 farklı gereksinim ihlali tespit edilmiştir.

Hatalar; girdi doğrulama, parasal sınır değerleri, hesap durumları, transfer işlemleri, faiz hesaplama, işlem geçmişi, HTTP durum kodları ve eşzamanlı işlem yönetimi gibi farklı alanlarda ortaya çıkmıştır.

H-14 numaralı eşzamanlılık hatası çalışmanın önemli bulgularından biridir. Yük testi sırasında 2675 para yatırma isteğinin tamamı başarılı HTTP yanıtı vermiş ve işlem geçmişinde başarılı olarak kaydedilmiştir.

Buna rağmen beklenen 27750 TL hesap bakiyesi yerine 16890 TL bakiye elde edilmiş ve 10860 TL tutarında bakiye tutarsızlığı tespit edilmiştir.

Bu sonuç, yalnızca HTTP durum kodlarının veya işlem başarı oranlarının kontrol edilmesinin finansal veri bütünlüğünü doğrulamak için yeterli olmadığını göstermektedir.

### 10.3 Test Tekniklerinin Katkısı

Denklik sınıfı bölümleme, sınır değer analizi, karar tablosu ve durum geçiş testleriyle uygulamanın fonksiyonel davranışları incelenmiştir.

Beyaz kutu testleriyle servis katmanındaki kontrol akışları ve dallar değerlendirilmiştir.

TDD yaklaşımıyla hesap özeti özelliği geliştirilmiş, BDD yaklaşımıyla iş kurallarının okunabilir ve çalıştırılabilir senaryolar üzerinden doğrulanması sağlanmıştır.

Entegrasyon ve Postman testleriyle uygulamanın API seviyesindeki davranışları incelenmiştir.

Performans ve eşzamanlılık testleriyle diğer test tekniklerinde gözlemlenmeyen veri bütünlüğü problemi ortaya çıkarılmıştır.

### 10.4 Genel Sonuç

Hata etiketli testler hariç tutularak gerçekleştirilen nihai yerel regresyon çalıştırmasında 153 testin tamamı başarılı olmuştur. Ayrıca uygulamadaki 13 endpoint'in tamamı için pozitif ve negatif test senaryoları oluşturulmuştur.

Checkstyle denetiminde herhangi bir kural ihlali bulunmamış ve servis katmanında hedeflenen %80 dal kapsamı aşılmıştır.

Ödevin amacı doğrultusunda uygulamada tespit edilen mevcut hatalar düzeltilmemiş, ilgili gereksinimler ve test kanıtlarıyla raporlanmıştır. Üretim kodunda TDD kapsamında gerçekleştirilen yeni özellik dışında kasıtlı hataları gidermeye yönelik değişiklik yapılmamıştır.

Proje sonucunda farklı test tekniklerinin birbirini tamamladığı ve yüksek kod kapsamının tek başına yazılımın hatasız olduğunu garanti etmediği görülmüştür.


### 10.5 Projeye Yeniden Başlanması Durumunda Yapılabilecek İyileştirmeler

Projeye yeniden başlanması durumunda gereksinimler ile test vakaları arasındaki izlenebilirlik ilişkisi, test sürecinin başlangıcında oluşturulacaktır. Böylece her gereksinimin hangi test teknikleriyle ve hangi test metotlarıyla doğrulandığı daha sistematik biçimde takip edilebilecektir.

API testlerinde pozitif ve negatif endpoint kapsamı, testlerin geliştirilmesi sırasında oluşturulan bir kapsam tablosuyla takip edilecektir.

Performans ve eşzamanlılık testleri projenin daha erken aşamalarında gerçekleştirilecektir. Özellikle finansal işlemlerde HTTP durum kodlarının yanı sıra hesap bakiyesi, işlem geçmişi ve veri bütünlüğü kontrolleri birlikte uygulanacaktır.

Selenium testlerinde farklı çalışma ortamlarından kaynaklanabilecek kararsız davranışların araştırılması için testler birden fazla kez çalıştırılacak ve hata anındaki ekran görüntüleri ile tarayıcı kayıtları birlikte değerlendirilecektir.

Bu iyileştirmeler sayesinde gereksinim ihlallerinin daha erken tespit edilmesi, test kapsamının daha kolay izlenmesi ve test sonuçlarının güvenilirliğinin artırılması hedeflenmektedir.


---


## KISIM 2 — Selenium + Cucumber (Web Otomasyonu)

### 2.1 Seçilen Uygulama

Test edilen uygulama, web otomasyonu çalışmalarına yönelik olarak geliştirilmiş The Internet isimli demo web uygulamasıdır.

- Site adresi: https://the-internet.herokuapp.com/
- Selenium GitHub reposu: https://github.com/Tugbademirci/bil002-selenium-25010903020

Uygulamanın seçilme nedeni; kullanıcı giriş ve çıkış işlemleri, geçersiz kullanıcı bilgileri, dinamik web elemanları ve asenkron arayüz değişiklikleri gibi farklı davranışların test edilmesine olanak sağlamasıdır.

Testlerde yalnızca uygulamanın sağladığı demo kullanıcı bilgileri kullanılmıştır.

### 2.2 Test Ortamı ve Kullanılan Araçlar

| Araç | Sürüm / Açıklama |
|---|---|
| Java | OpenJDK 17 |
| Selenium WebDriver | 4.27.0 |
| Cucumber JVM | 7.20.1 |
| Test altyapısı | JUnit 5 |
| Proje yönetimi | Apache Maven |
| Tarayıcı | Google Chrome |
| Yerel işletim sistemi | Windows 11 |
| CI ortamı | GitHub Actions / Linux |
| Tasarım deseni | Page Object Model |
| Senaryo dili | Gherkin |
| Raporlama | Cucumber HTML ve JSON |

### 2.3 Test Edilen Akışlar

| Akış | Sayfa | Test edilen davranış |
|---|---|---|
| Kullanıcı girişi | /login | Geçerli bilgilerle giriş |
| Geçersiz giriş | /login | Hatalı ve eksik bilgilerin reddedilmesi |
| Kullanıcı çıkışı | /secure | Oturumun sonlandırılması |
| Dinamik onay kutusu | /dynamic_controls | Elemanın kaldırılması ve yeniden eklenmesi |
| Dinamik metin alanı | /dynamic_controls | Etkinleştirme, veri girişi ve devre dışı bırakma |

### 2.4 Feature Dosyaları ve Senaryo Tablosu

| Feature dosyası | Senaryo tanımı | Çalıştırılan vaka | Pozitif | Negatif | Scenario Outline | Kısa açıklama |
|---|---:|---:|---:|---:|---|---|
| giris.feature | 3 | 5 | 2 | 3 | Evet | Giriş, geçersiz giriş ve çıkış |
| dinamik_kontroller.feature | 4 | 4 | 4 | 0 | Hayır | Dinamik onay kutusu ve metin alanı |
| Toplam | 7 | 9 | 6 | 3 | - | - |

| Test No | Senaryo | Tür | Yerel sonuç |
|---|---|---|---|
| WEB-01 | Geçerli bilgilerle giriş | Pozitif | PASS |
| WEB-02 | Geçersiz kullanıcı adı ile giriş | Negatif | PASS |
| WEB-03 | Geçersiz parola ile giriş | Negatif | PASS |
| WEB-04 | Boş kullanıcı adı ile giriş | Negatif | PASS |
| WEB-05 | Başarılı giriş sonrası çıkış | Pozitif | PASS |
| WEB-06 | Onay kutusunun kaldırılması | Pozitif | PASS |
| WEB-07 | Kaldırılan onay kutusunun yeniden eklenmesi | Pozitif | PASS |
| WEB-08 | Metin alanının etkinleştirilmesi ve veri girişi | Pozitif | PASS |
| WEB-09 | Metin alanının devre dışı bırakılması | Pozitif | PASS |

### 2.5 Scenario Outline ve Veri Güdümlü Test

Geçersiz kullanıcı girişlerinin test edilmesi için Scenario Outline ve Examples yapıları kullanılmıştır.

Aynı senaryo üzerinden geçersiz kullanıcı adı, geçersiz parola ve boş kullanıcı adı olmak üzere üç farklı test vakası çalıştırılmıştır.

Her veri kümesi için giriş işleminin reddedilmesi ve ilgili hata mesajının görüntülenmesi doğrulanmıştır. Böylece aynı test adımlarının tekrar yazılması önlenmiştir.

Toplam 7 senaryo tanımı, Scenario Outline örnekleriyle birlikte 9 çalıştırılabilir test vakası oluşturmuştur.

### 2.6 Page Object Model Yapısı

Web sayfalarına ait eleman seçicileri ve tarayıcı işlemleri Page Object Model tasarım desenine uygun olarak ilgili sayfa sınıflarında tanımlanmıştır.

| Sınıf | Sorumluluk |
|---|---|
| LoginPage.java | Giriş sayfasının açılması, kullanıcı bilgilerinin girilmesi, giriş işlemi ve mesaj kontrolleri |
| SecurePage.java | Güvenli alan kontrolleri ve kullanıcı çıkış işlemi |
| DynamicControlsPage.java | Dinamik onay kutusu ve metin alanı işlemleri |
| DriverManager.java | WebDriver yaşam döngüsünün yönetilmesi |
| TestHooks.java | Senaryo öncesi ve sonrası işlemler, hata ekran görüntüsü |
| GirisAdimlari.java | Giriş ve çıkış senaryolarının adım tanımları |
| DinamikKontrolAdimlari.java | Dinamik web kontrollerinin adım tanımları |
| CucumberRunnerTest.java | Cucumber senaryolarının JUnit üzerinden çalıştırılması |

Bu yapı sayesinde test senaryoları ile tarayıcı işlemleri birbirinden ayrılmış, kodun okunabilirliği ve sürdürülebilirliği artırılmıştır.

### 2.7 Bekleme Stratejisi

Dinamik web elemanlarının ve sayfa geçişlerinin doğrulanmasında WebDriverWait ve ExpectedConditions kullanılmıştır.

Bekleme süresi 15 saniye olarak belirlenmiştir.

| Bekleme koşulu | Kullanım amacı |
|---|---|
| visibilityOfElementLocated | Elemanın görünür olmasını bekleme |
| elementToBeClickable | Butonun etkileşime hazır olmasını bekleme |
| invisibilityOfElementLocated | Dinamik elemanın kaldırılmasını bekleme |
| urlContains | Sayfa geçişinin gerçekleşmesini bekleme |
| textToBePresentInElementLocated | Buton metninin güncellenmesini bekleme |
| isEnabled | Metin alanının etkin veya devre dışı durumunu kontrol etme |

Sabit süreli Thread.sleep kullanımı yerine koşula bağlı açık bekleme yaklaşımı uygulanmıştır.

### 2.8 Yerel Test Sonuçları

13 Aralık 2026 tarihinde gerçekleştirilen yerel test çalıştırmasında toplam 9 test vakasının tamamı başarıyla sonuçlanmıştır.

| Metrik | Sonuç |
|---|---:|
| Toplam test vakası | 9 |
| Başarılı | 9 |
| Başarısız | 0 |
| Hata | 0 |
| Başarı oranı | %100 |

![Selenium Cucumber yerel test sonuçları](img/Selenium-Cucumber-Test-Sonuclari.png)

HTML ve JSON test raporları Selenium reposunun docs/sonuclar/ dizininde saklanmıştır.

### 2.9 GitHub Actions ve CI/CD

Selenium testlerinin GitHub ortamında otomatik çalıştırılması için selenium-tests.yml iş akışı oluşturulmuştur.

Testler Linux ortamında, headless Chrome tarayıcısı kullanılarak çalıştırılmıştır.

| Çalıştırma | Commit | Sonuç | Süre |
|---|---|---|---|
| İlk CI çalıştırması | eb2774c | Başarısız | 1 dk 29 sn |
| İkinci CI çalıştırması | eb2774c | Başarılı | 1 dk 6 sn |
| Son commit CI çalıştırması | 79f14d3 | Başarılı | 1 dk 7 sn |

İlk çalıştırmada 9 testten 8'i başarılı olmuş, bir test çalışma zamanı hatası vermiştir. Aynı commit üzerinde gerçekleştirilen ikinci çalıştırma başarılı olmuştur.

![Başarılı Selenium GitHub Actions sonucu](img/Selenium-CI-Basarili.png)

Test kanıtlarının ve başarılı yeniden çalıştırma sonuçlarının GitHub reposuna eklenmesinin ardından Selenium Cucumber Tests #2 iş akışı çalıştırılmıştır.

| Kontrol | Sonuç |
|---|---|
| Commit | 79f14d3 |
| Dal | main |
| Pipeline durumu | Success |
| Toplam çalışma süresi | 1 dakika 7 saniye |
| Artifact sayısı | 1 |
| Uyarı sayısı | 2 |

![Selenium son commit GitHub Actions sonucu](img/Selenium-CI-Son-Commit.png)

İlk CI çalıştırmasında gözlemlenen TimeoutException hatası, sonraki iki başarılı çalıştırmada tekrarlanmamıştır. Bununla birlikte hatanın kesin kök nedeni belirlenemediğinden kalıcı olarak giderildiği sonucuna varılmamıştır.

GitHub Actions tarafından bildirilen sürüm kullanım ömrü uyarıları iş akışının başarıyla tamamlanmasını engellememiştir.

Son commit üzerinde de başarılı CI/CD sonucu elde edilmiştir.

### 2.10 Karşılaşılan Sorunlar ve Değerlendirme

İlk GitHub Actions çalıştırmasında WEB-05 numaralı başarılı giriş sonrası çıkış senaryosunda TimeoutException meydana gelmiştir.

| Alan | Açıklama |
|---|---|
| Senaryo | Başarılı giriş sonrası çıkış |
| Beklenen davranış | Kullanıcının /login sayfasına dönmesi |
| Gerçekleşen davranış | Tarayıcının /secure sayfasında kalması |
| Bekleme süresi | 15 saniye |
| İlgili metot | LoginPage.girisSayfasindaMi() |
| Hata türü | TimeoutException |

Otomatik alınan ekran görüntüsünde kullanıcının güvenli alan sayfasında kaldığı görülmüştür.

![Başarısız senaryoda otomatik alınan ekran görüntüsü](img/Selenium-CI-Basarisiz-Test.png)

Aynı commit üzerinde kod değişikliği yapılmadan GitHub Actions iş akışı yeniden çalıştırılmış ve başarılı sonuç elde edilmiştir.

Hatanın ikinci çalıştırmada tekrarlanmaması, geçici veya kararsız test davranışı olabileceğini göstermektedir. Ancak kesin kök neden belirlenemediğinden sorunun kalıcı olarak giderildiği sonucuna varılmamıştır.

İlk başarısız çalıştırma gizlenmemiş, test sürecinin kanıtı olarak saklanmıştır.

### 2.11 Başarısız Testlerde Otomatik Ekran Görüntüsü

TestHooks sınıfında başarısız senaryolar için otomatik ekran görüntüsü alma mekanizması uygulanmıştır.

İlk GitHub Actions çalıştırmasında oluşan TimeoutException sonrasında ekran görüntüsünün otomatik olarak üretildiği ve Cucumber raporuna eklendiği doğrulanmıştır.

GitHub Actions tarafından oluşturulan artifact içerisinde ekran görüntüsü, Cucumber HTML ve JSON raporları ile Surefire sonuçları elde edilmiştir.

![CI test kanıt dosyaları](img/Selenium-CI-Kanit-Dosyalari.png)

### 2.12 Sonuç ve Genel Değerlendirme

Selenium ve Cucumber kullanılarak gerçek bir web uygulaması üzerinde uçtan uca test otomasyonu gerçekleştirilmiştir.

İki feature dosyasında toplam 7 senaryo tanımı hazırlanmış ve veri güdümlü test örnekleriyle birlikte 9 test vakası çalıştırılmıştır. Yerel ortamda tüm testler başarıyla tamamlanmıştır.

Page Object Model, Scenario Outline, WebDriverWait, headless tarayıcı çalıştırma, otomatik hata ekran görüntüsü ve GitHub Actions entegrasyonu uygulanmıştır.

İlk CI çalıştırmasında karşılaşılan zaman aşımı hatası raporlanmış ve aynı kodun yeniden çalıştırılmasında başarılı sonuç elde edilmiştir.

Bu çalışma ile web arayüzlerinin fonksiyonel davranışlarının otomatik olarak doğrulanması, dinamik elemanların yönetilmesi ve test sonuçlarının sürekli entegrasyon ortamında izlenmesi sağlanmıştır.

