@transfer
Feature: Hesaplar arasi para transferi
  Müsteriler geçerli kosullarda hesaplar arasinda
  güvenli biçimde para transferi yapabilmelidir.

  Scenario Outline: Geçerli para transferinin tamamlanmasi
    Given transfer için <kaynak> TL bakiyeli "ACTIVE" kaynak ve <hedef> TL bakiyeli "ACTIVE" hedef hesap mevcut
    When kaynak hesaptan hedef hesaba <tutar> TL transfer edilmek istenir
    Then transfer islemi basarili olmalidir
    And transfer sonrasi kaynak bakiyesi <sonKaynak> TL ve hedef bakiyesi <sonHedef> TL olmalidir
    And iki hesapta da <tutar> TL tutarinda basarili transfer kaydi bulunmalidir

    Examples:
      | kaynak | hedef | tutar | sonKaynak | sonHedef |
      | 1000   | 500   | 250   | 750       | 750      |
      | 1000   | 500   | 1000  | 0         | 1500     |
      | 10000  | 500   | 6000  | 4000      | 6500     |

  Scenario Outline: Geçersiz transfer tutarinin reddedilmesi
    Given transfer için 1000 TL bakiyeli "ACTIVE" kaynak ve 500 TL bakiyeli "ACTIVE" hedef hesap mevcut
    When kaynak hesaptan hedef hesaba <tutar> TL transfer edilmek istenir
    Then transfer islemi "geçersiz tutar" nedeniyle reddedilmeli ve iki hesap degismemelidir

    Examples:
      | tutar |
      | 0     |
      | -100  |

  Scenario Outline: Geçersiz kaynak hesap durumunda transferin reddedilmesi
    Given transfer için <kaynak> TL bakiyeli "<kaynakDurum>" kaynak ve <hedef> TL bakiyeli "<hedefDurum>" hedef hesap mevcut
    When kaynak hesaptan hedef hesaba 250 TL transfer edilmek istenir
    Then transfer islemi "geçersiz hesap durumu" nedeniyle reddedilmeli ve iki hesap degismemelidir

    Examples:
      | kaynak | kaynakDurum | hedef | hedefDurum |
      | 1000   | FROZEN      | 500   | ACTIVE     |
      | 0      | CLOSED      | 500   | ACTIVE     |

  @hata
  Scenario Outline: Geçersiz hedef hesap durumunda transferin reddedilmesi
    Given transfer için <kaynak> TL bakiyeli "<kaynakDurum>" kaynak ve <hedef> TL bakiyeli "<hedefDurum>" hedef hesap mevcut
    When kaynak hesaptan hedef hesaba 250 TL transfer edilmek istenir
    Then transfer islemi "geçersiz hesap durumu" nedeniyle reddedilmeli ve iki hesap degismemelidir

    Examples:
      | kaynak | kaynakDurum | hedef | hedefDurum |
      | 1000   | ACTIVE      | 500   | FROZEN     |
      | 1000   | ACTIVE      | 0     | CLOSED     |

  Scenario: Yetersiz bakiye nedeniyle transferin reddedilmesi
    Given transfer için 1000 TL bakiyeli "ACTIVE" kaynak ve 500 TL bakiyeli "ACTIVE" hedef hesap mevcut
    When kaynak hesaptan hedef hesaba 1500 TL transfer edilmek istenir
    Then transfer islemi "yetersiz bakiye" nedeniyle reddedilmeli ve iki hesap degismemelidir

 @hata
  Scenario: Ayni hesaba transferin reddedilmesi
    Given transfer için 1000 TL bakiyeli "ACTIVE" kaynak ve 500 TL bakiyeli "ACTIVE" hedef hesap mevcut
    When kaynak hesaptan kendi hesabina 250 TL transfer edilmek istenir
    Then transfer islemi "ayni hesap" nedeniyle reddedilmeli ve iki hesap degismemelidir

  Scenario Outline: Mevcut olmayan hesapla transferin reddedilmesi
    Given transfer için 1000 TL bakiyeli "ACTIVE" kaynak ve 500 TL bakiyeli "ACTIVE" hedef hesap mevcut
    When mevcut olmayan "<taraf>" hesapla 250 TL transfer denenir
    Then transfer islemi "hesap bulunamadi" nedeniyle reddedilmeli ve iki hesap degismemelidir

    Examples:
      | taraf  |
      | kaynak |
      | hedef  |