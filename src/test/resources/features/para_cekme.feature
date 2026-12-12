@para_cekme
Feature: Para çekme
  Müsteriler hesaplarindan belirlenen kurallar
  ve limitler dahilinde para çekebilmelidir.

  Scenario Outline: Geçerli tutarda para çekilmesi
    Given para çekmek için "<tur>" türünde <bakiye> TL bakiyeli aktif hesap mevcut
    When hesaptan <tutar> TL çekilmek istenir
    Then para çekme islemi basarili olmalidir
    And çekim sonrasinda hesap bakiyesi <sonBakiye> TL olmalidir
    And <tutar> TL tutarinda basarili çekim kaydi bulunmalidir

    Examples:
      | tur      | bakiye | tutar | sonBakiye |
      | STANDARD | 1000   | 250   | 750       |
      | PREMIUM  | 5000   | 1000  | 4000      |

  Scenario Outline: Geçersiz çekim tutarinin reddedilmesi
    Given para çekmek için "STANDARD" türünde 1000 TL bakiyeli aktif hesap mevcut
    When hesaptan <tutar> TL çekilmek istenir
    Then para çekme islemi "geçersiz tutar" nedeniyle reddedilmelidir
    And çekim sonrasinda hesap bakiyesi 1000 TL olmalidir

    Examples:
      | tutar |
      | 0     |
      | -100  |

  Scenario: Yetersiz bakiye nedeniyle çekimin reddedilmesi
    Given para çekmek için "STANDARD" türünde 1000 TL bakiyeli aktif hesap mevcut
    When hesaptan 1500 TL çekilmek istenir
    Then para çekme islemi "yetersiz bakiye" nedeniyle reddedilmelidir
    And çekim sonrasinda hesap bakiyesi 1000 TL olmalidir

  Scenario: Günlük çekim limitinin asilmasinin reddedilmesi
    Given para çekmek için "STANDARD" türünde 10000 TL bakiyeli aktif hesap mevcut
    When hesaptan 6000 TL çekilmek istenir
    Then para çekme islemi "limit asimi" nedeniyle reddedilmelidir
    And çekim sonrasinda hesap bakiyesi 10000 TL olmalidir

  @hata
  Scenario: Bakiyenin tamaminin çekilmesi
    Given para çekmek için "STANDARD" türünde 1000 TL bakiyeli aktif hesap mevcut
    When hesaptan 1000 TL çekilmek istenir
    Then para çekme islemi basarili olmalidir
    And çekim sonrasinda hesap bakiyesi 0 TL olmalidir
    And 1000 TL tutarinda basarili çekim kaydi bulunmalidir

  @hata
  Scenario: Dondurulmus hesaptan para çekiminin reddedilmesi
    Given para çekmek için 1000 TL bakiyeli dondurulmus hesap mevcut
    When hesaptan 100 TL çekilmek istenir
    Then para çekme islemi "geçersiz hesap durumu" nedeniyle reddedilmelidir
    And çekim sonrasinda hesap bakiyesi 1000 TL olmalidir