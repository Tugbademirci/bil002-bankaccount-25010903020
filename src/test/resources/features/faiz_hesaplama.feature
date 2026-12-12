@faiz_hesaplama
Feature: Faiz hesaplama
  Aktif hesaplara hesap türüne uygun aylik faiz uygulanmali
  ve geçersiz durumdaki hesaplara faiz uygulanmamalidir.

  Scenario Outline: Aylik faizin dogru hesaplanmasi
    Given faiz testi için "<tur>" türünde <bakiye> TL bakiyeli "ACTIVE" hesap mevcut
    When hesaba aylik faiz uygulanmak istenir
    Then faiz islemi basarili olmalidir
    And faiz sonrasi hesap bakiyesi <yeniBakiye> TL olmalidir
    And <faiz> TL tutarinda basarili faiz kaydi olusturulmalidir
    And faiz sonrasi hesap durumu degismemelidir

    Examples:
      | tur      | bakiye | faiz  | yeniBakiye |
      | STANDARD | 12000  | 30.00 | 12030.00   |
      | STANDARD | 0      | 0.00  | 0.00       |

    @hata
    Examples:
      | tur      | bakiye  | faiz  | yeniBakiye |
      | STANDARD | 1000    | 2.50  | 1002.50    |
      | PREMIUM  | 1000    | 4.17  | 1004.17    |
      | PREMIUM  | 2500.50 | 10.42 | 2510.92    |

  Scenario Outline: Geçersiz hesap durumunda faizin reddedilmesi
    Given faiz testi için "STANDARD" türünde <bakiye> TL bakiyeli "<durum>" hesap mevcut
    When hesaba aylik faiz uygulanmak istenir
    Then faiz islemi reddedilmeli ve hesap bilgileri korunmalidir

    Examples:
      | bakiye | durum  |
      | 1000   | FROZEN |
      | 0      | CLOSED |