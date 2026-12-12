@hesap_durumu
Feature: Hesap durumu yönetimi
  Müsterilerin hesap durumlari banka kurallarina
  uygun biçimde degistirilebilmelidir.

  Scenario Outline: Geçerli hesap durumu geçisinin tamamlanmasi
    Given durum testi için <bakiye> TL bakiyeli "<baslangic>" hesap mevcut
    When hesap üzerinde "<islem>" islemi denenir
    Then hesap durumu islemi basarili olmalidir
    And hesabin son durumu "<sonDurum>" olmalidir
    And durum islemi sonrasinda bakiye degismemelidir
    And durum islemi yeni islem kaydi olusturmamalidir

    Examples:
      | bakiye | baslangic | islem        | sonDurum |
      | 1000   | ACTIVE    | dondurma     | FROZEN   |
      | 0      | ACTIVE    | kapatma      | CLOSED   |
      | 1000   | FROZEN    | aktiflestirme| ACTIVE   |
      | 0      | FROZEN    | kapatma      | CLOSED   |

  Scenario Outline: Geçersiz hesap durumu geçisinin reddedilmesi
    Given durum testi için <bakiye> TL bakiyeli "<baslangic>" hesap mevcut
    When hesap üzerinde "<islem>" islemi denenir
    Then hesap durumu islemi reddedilmeli ve hesap bilgileri korunmalidir

    Examples:
      | bakiye | baslangic | islem         |
      | 1000   | ACTIVE    | aktiflestirme |
      | 0      | CLOSED    | dondurma      |
      | 0      | CLOSED    | aktiflestirme |
      | 0      | CLOSED    | kapatma       |

    @hata
    Examples:
      | bakiye | baslangic | islem         |
      | 1000   | ACTIVE    | kapatma       |
      | 1000   | FROZEN    | dondurma      |
      | 1000   | FROZEN    | kapatma       |