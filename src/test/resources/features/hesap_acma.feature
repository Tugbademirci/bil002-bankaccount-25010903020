@hesap_acma
Feature: Hesap açma
  Müsteriler geçerli bilgilerle banka hesabi açabilmeli
  ve geçersiz hesap basvurulari reddedilmelidir.

  Scenario Outline: Geçerli bilgilerle hesap açilmasi
    Given yeni hesap basvurusu hazir
    When "<sahip>" adina "<tur>" türünde <bakiye> TL ile hesap açilmak istenir
    Then yeni hesap "<tur>" türünde ACTIVE durumda olmalidir
    And yeni hesabin bakiyesi <bakiye> TL olmalidir
    And yeni hesabin islem geçmisi bos olmalidir

    Examples:
      | sahip       | tur      | bakiye |
      | Deniz Kaya  | STANDARD | 1000   |
      | Selin Demir | PREMIUM  | 2000   |

  Scenario Outline: Geçersiz bilgilerle hesap açilmasinin reddedilmesi
    Given yeni hesap basvurusu hazir
    When "<sahip>" adina "<tur>" türünde <bakiye> TL ile hesap açilmak istenir
    Then hesap açma basvurusu reddedilmelidir
    And yeni bir banka hesabi olusturulmamali

    Examples:
      | sahip      | tur      | bakiye |
      | Mert Kaya  | GOLD     | 1000   |
      |            | STANDARD | 1000   |

  @hata
  Scenario: Negatif baslangiç bakiyesiyle hesap açilmasinin reddedilmesi
    Given yeni hesap basvurusu hazir
    When "Ece Demir" adina "STANDARD" türünde -500 TL ile hesap açilmak istenir
    Then hesap açma basvurusu reddedilmelidir
    And yeni bir banka hesabi olusturulmamali