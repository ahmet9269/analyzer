package com.example.tooling;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Palantir Java Format kurallarını gösteren örnek sınıf.
 *
 * <p>Spotless yapılandırması: palantirJavaFormat('2.39.0')
 *
 * <p>Google Java Format'ın fork'udur. Aynı kuralların çoğunu paylaşır ama önemli farkları vardır.
 */
public class PalantirFormatShowcase {

  // ─────────────────────────────────────────────────────────────────────────────
  // 1) AOSP / GOOGLE / PALANTIR STİL SEÇİMİ
  //    .style("PALANTIR") → varsayılan, 4 boşluk indent
  //    .style("GOOGLE")   → Google stili, 2 boşluk indent
  //    Yapılandırma: palantirJavaFormat('2.39.0').style("PALANTIR")
  // ─────────────────────────────────────────────────────────────────────────────
  public void styleExample() {
    // Palantir stili: 4 boşluk indent (Google'dan farklı)
    if (true) {
      System.out.println("Birinci seviye: 4 boşluk");
      if (true) {
        System.out.println("İkinci seviye: 8 boşluk");
      }
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 2) 4 BOŞLUK INDENT (Varsayılan)
  //    Google: 2 boşluk | Palantir: 4 boşluk
  //    Continuation indent: 8 boşluk (Google: 4)
  // ─────────────────────────────────────────────────────────────────────────────
  public void indentExample() {
    // Palantir'de her seviye 4 boşluk artar
    for (int i = 0; i < 10; i++) {
      if (i > 5) {
        System.out.println(i);
      }
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 3) DAHA UZUN SATIR LİMİTİ — 120 karakter
  //    Google: 100 karakter | Palantir: 120 karakter
  //    Bu sayede daha az satır kırılması olur.
  // ─────────────────────────────────────────────────────────────────────────────
  public void lineLengthExample() {
    // 100-120 karakter arası satırlar → Google böler, Palantir tek satırda tutar
    String mediumLine = "Bu satır 100-120 karakter arasında olsaydı Palantir tek satırda tutardı.";

    // 120 karakteri aşan satırlar → Palantir da böler
    String longLine =
        "Bu satır 120 karakteri aştığı için Palantir tarafından da bölünür, tıpkı Google gibi ama"
            + " eşik daha yüksek.";

    System.out.println(mediumLine + longLine);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 4) METHOD CHAINING STİLİ
  //    Palantir daha agresif şekilde alt alta böler.
  //    İlk method çağrısından sonra her .method() alt satırda.
  // ─────────────────────────────────────────────────────────────────────────────
  public void methodChainingExample() {
    List<String> names = new ArrayList<>();

    // Kısa chain — Palantir bile tek satırda tutabilir
    long count = names.stream().count();

    // Uzun chain — Palantir her .method() için alt satır kullanır
    // Google 100 karaktere bakarken, Palantir 120 karaktere bakar
    List<String> result =
        names.stream()
            .filter(name -> name.length() > 3)
            .map(String::toUpperCase)
            .sorted()
            .collect(Collectors.toList());

    System.out.println(count + " " + result);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 5) LAMBDA FORMATLAMA
  //    Kısa lambda'lar tek satırda kalır.
  //    Çok satırlı lambda'lar blok formatında yazılır.
  // ─────────────────────────────────────────────────────────────────────────────
  public void lambdaExample() {
    List<String> names = new ArrayList<>();

    // Kısa lambda → tek satır
    names.forEach(name -> System.out.println(name));

    // Uzun lambda → blok formatı
    names.forEach(
        name -> {
          String upper = name.toUpperCase();
          System.out.println("İşlenen: " + upper);
        });

    // Method reference tercih edilir ama formatter zorlamaz
    names.forEach(System.out::println);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 6) JAVADOC FORMATLAMA
  //    formatJavadoc(true) ile Javadoc blokları düzenlenir.
  //    Yapılandırma: palantirJavaFormat('2.39.0').formatJavadoc(true)
  // ─────────────────────────────────────────────────────────────────────────────

  /**
   * Javadoc örneği — Palantir da düzgün hizalar.
   *
   * @param name kullanıcı adı
   * @param age kullanıcı yaşı
   * @return formatlanmış string
   */
  public String javadocExample(String name, int age) {
    return String.format("%s (%d)", name, age);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 7) IMPORT SIRALAMASI
  //    Google'a benzer: statik import'lar ayrı, alfabetik sıralama.
  //    Fark: Palantir boş satır eklemez gruplar arasına (Google ekler).
  // ─────────────────────────────────────────────────────────────────────────────
  public void importOrderNote() {
    // Bu dosyanın üstündeki import'lara bak:
    // java.util.ArrayList
    // java.util.List
    // java.util.Map
    // java.util.stream.Collectors
    // → Alfabetik sıralı, statik import'lar ayrı olurdu
    System.out.println("Import sıralaması dosya başında görülür");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 8) TERNARY OPERATÖR
  //    Palantir ternary'yi farklı böler:
  //    Koşul, ? ve : ayrı satırlara geçer.
  // ─────────────────────────────────────────────────────────────────────────────
  public void ternaryExample() {
    int value = 42;

    // Kısa ternary → tek satır
    String label = value > 10 ? "büyük" : "küçük";

    // Uzun ternary → Palantir koşul/sonuç satırlarını ayırır
    String detailedLabel =
        value > 100
            ? "Bu değer çok büyük olduğu için özel işlem gerektirir"
            : "Bu değer normal aralıkta olduğu için standart işlem yeterlidir";

    System.out.println(label + detailedLabel);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 9) ANNOTATION HİZALAMA
  //    Her declaration annotation kendi satırında.
  //    Type annotation'lar (ör. @Nullable) tipin yanında kalır.
  // ─────────────────────────────────────────────────────────────────────────────
  @Override
  public String toString() {
    return "PalantirFormatShowcase";
  }

  @SuppressWarnings("unused")
  @Deprecated
  public void annotationExample() {
    // @SuppressWarnings ve @Deprecated ayrı satırlarda
    // Palantir bu konuda Google ile aynı davranır
    System.out.println("Annotation'lar ayrı satırda");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 10) STRING CONCATENATION
  //     Uzun string birleştirmelerde Palantir farklı böler.
  //     Operatör (+) alt satırın başında değil, üst satırın sonunda kalabilir.
  // ─────────────────────────────────────────────────────────────────────────────
  public void stringConcatenationExample(Map<String, String> data) {
    // Kısa birleştirme → tek satır
    String shortConcat = "Merhaba" + " " + "Dünya";

    // Uzun birleştirme → Palantir operatörden sonra kırar
    String longConcat =
        "Bu çok uzun bir string birleştirmesi"
            + " ve Palantir bunu"
            + " alt satırlara böler"
            + " çünkü 120 karakteri aşıyor";

    System.out.println(shortConcat + longConcat);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 11) SWITCH / CASE FORMATLAMA
  //     Google ile aynı: case +2, case içi +2 daha
  //     Fark: 120 karakter limiti sayesinde case satırları daha az kırılır
  // ─────────────────────────────────────────────────────────────────────────────
  public void switchCaseExample(int day) {
    switch (day) {
      case 1:
        System.out.println("Pazartesi");
        break;
      case 2:
        System.out.println("Salı");
        break;
      case 6:
      case 7:
        System.out.println("Hafta sonu");
        break;
      default:
        System.out.println("Diğer");
        break;
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 12) ENUM FORMATLAMA
  //     - Kısa enum'lar tek satırda kalabilir
  //     - Uzun veya gövdeli enum'lar alt alta
  //     - Google ile aynı kurallar, sadece 120 karakter limiti farkı
  // ─────────────────────────────────────────────────────────────────────────────
  public enum Color {
    RED,
    GREEN,
    BLUE
  }

  public enum Planet {
    MERCURY(3.303e+23, 2.4397e6),
    VENUS(4.869e+24, 6.0518e6),
    EARTH(5.976e+24, 6.37814e6);

    private final double mass;
    private final double radius;

    Planet(double mass, double radius) {
      this.mass = mass;
      this.radius = radius;
    }

    public double surfaceGravity() {
      return 6.67300E-11 * mass / (radius * radius);
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 13) ARRAY INITIALIZER FORMATLAMA
  //     - Kısa → tek satır
  //     - Uzun → alt alta, trailing comma desteklenir
  //     - Google ile aynı kurallar
  // ─────────────────────────────────────────────────────────────────────────────
  public void arrayInitializerExample() {
    // Kısa → tek satır
    int[] shortArray = {1, 2, 3};

    // Uzun → alt alta
    String[] longArray = {
      "birinci eleman", "ikinci eleman", "üçüncü eleman", "dördüncü eleman", "beşinci eleman",
    };

    int[][] matrix = {
      {1, 2, 3},
      {4, 5, 6},
      {7, 8, 9},
    };

    System.out.println(shortArray.length + longArray.length + matrix.length);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 14) BOŞLUKLAR
  //     Google ile aynı kurallar:
  //     - if/for/while/catch sonrası boşluk
  //     - Operatörler etrafında boşluk
  //     - Virgülden sonra boşluk
  //     - Süslü parantez öncesi boşluk
  // ─────────────────────────────────────────────────────────────────────────────
  public void spacingExample() {
    int x = 5;
    if (x > 3) {
      System.out.println("Boşluk kuralı");
    }

    for (int i = 0; i < 10; i++) {
      x = x + i;
    }

    try {
      helperMethod(x, 10, 20);
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 15) SÜSLÜ PARANTEZLER — K&R stili (Google ile aynı)
  //     Açılış { aynı satırda, } else { aynı satırda
  // ─────────────────────────────────────────────────────────────────────────────
  public void bracesExample() {
    int value = 42;
    if (value > 10) {
      System.out.println("Büyük");
    } else if (value > 5) {
      System.out.println("Orta");
    } else {
      System.out.println("Küçük");
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 16) BOŞ SATIRLAR
  //     - Sınıf üyeleri arasında tek boş satır
  //     - Ardışık boş satırlar teke indirilir
  //     - Google ile aynı
  // ─────────────────────────────────────────────────────────────────────────────
  private int fieldOne = 1;

  private int fieldTwo = 2;

  public void emptyLinesExample() {
    List<String> items = new ArrayList<>();
    items.add("bir");
    items.add("iki");

    Collections.sort(items);

    System.out.println(items);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 17) TRY-WITH-RESOURCES FORMATLAMA
  //     - Tek resource try satırında
  //     - Çoklu resource → her biri ayrı satırda
  //     - Google ile aynı, sadece 120 karakter limiti farkı
  // ─────────────────────────────────────────────────────────────────────────────
  public void tryWithResourcesExample() {
    try (java.io.StringReader reader = new java.io.StringReader("test")) {
      System.out.println(reader.read());
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }

    try (java.io.StringReader reader1 = new java.io.StringReader("bir");
        java.io.StringReader reader2 = new java.io.StringReader("iki")) {
      System.out.println(reader1.read() + reader2.read());
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 18) MULTI-CATCH FORMATLAMA
  //     - catch (A | B e) → tek satırda
  //     - Çok exception → | operatörüyle alt satıra geçer
  // ─────────────────────────────────────────────────────────────────────────────
  public void multiCatchExample() {
    try {
      Integer.parseInt("test");
    } catch (NumberFormatException | ArithmeticException e) {
      System.out.println("Hata: " + e.getMessage());
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 19) GENERIC TİP FORMATLAMA
  //     - Basit generic tek satırda
  //     - İç içe generic sığmazsa bölünür
  //     - Bounded: <T extends Comparable<T>>
  //     - Google ile aynı, 120 karakter limiti daha az bölme demek
  // ─────────────────────────────────────────────────────────────────────────────
  public <T extends Comparable<T>> void genericExample(List<T> items) {
    List<String> names = new ArrayList<>();
    Map<String, List<String>> grouped = Map.of("test", names);
    List<? extends Number> numbers = new ArrayList<Integer>();

    System.out.println(items.size() + grouped.size() + numbers.size());
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 20) THROWS CLAUSE FORMATLAMA
  //     - Kısa throws tek satırda
  //     - Uzun throws → alt satıra bölünür
  //     - Continuation indent: 8 boşluk (Google: 4)
  // ─────────────────────────────────────────────────────────────────────────────
  public void shortThrowsExample() throws IllegalArgumentException {
    throw new IllegalArgumentException("örnek hata");
  }

  public void longThrowsExample()
      throws IllegalArgumentException, UnsupportedOperationException, IndexOutOfBoundsException {
    // Palantir: +8 continuation indent (Google: +4)
    System.out.println("Uzun throws listesi");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 21) EXTENDS / IMPLEMENTS FORMATLAMA
  //     - Kısa → tek satır
  //     - Uzun → alt satıra bölünür
  //     - Google ile aynı, 120 karakter limiti farkı
  // ─────────────────────────────────────────────────────────────────────────────
  interface Readable {
    void read();
  }

  interface Writable {
    void write();
  }

  static class SimpleClass implements Readable {
    @Override
    public void read() {}
  }

  abstract static class ComplexClass implements Readable, Writable, java.io.Serializable {
    // implements listesi sığmayınca alt satıra geçer
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 22) CAST İFADE FORMATLAMA
  //     - (int) value → parantez içi boşluksuz, sonrası boşluklu
  //     - Google ile aynı
  // ─────────────────────────────────────────────────────────────────────────────
  public void castExample() {
    Object obj = "merhaba";
    String text = (String) obj;
    double pi = 3.14;
    int truncated = (int) pi;
    System.out.println(text + truncated);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 23) CONTINUATION INDENT FARKI — 8 boşluk
  //     Google: +4 boşluk | Palantir: +8 boşluk
  //     Bu EN ÖNEMLİ farklardan biri.
  //     Atama, parametre, koşul devamlarının tümünde geçerli.
  // ─────────────────────────────────────────────────────────────────────────────
  public void continuationIndentExample() {
    List<String> names = new ArrayList<>();

    // Atama continuation
    // Google:   +4 boşluk
    // Palantir: +8 boşluk
    String longAssignment =
        "Bu değer çok uzun olduğu için atama sağ tarafı alt satıra geçer ve +8 indent alır";

    // Koşul continuation
    if (longAssignment.length() > 10 && !longAssignment.isEmpty() && names.isEmpty()) {
      System.out.println("Koşul devamı +8 indent");
    }

    System.out.println(longAssignment);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 24) PARANTEZ İÇİ İFADE FORMATLAMA
  //     - Parantez içinde boşluk yok: (x + y)
  //     - Google ile aynı
  // ─────────────────────────────────────────────────────────────────────────────
  public void parenthesizedExpressionExample() {
    int a = 5;
    int b = 10;
    int c = 15;
    int result = (a + b) * c;
    int nested = ((a + b) * (c - a));
    System.out.println(result + nested);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 25) FOR-EACH ve FOR FORMATLAMA
  //     - Google ile aynı boşluk kuralları
  //     - 120 karakter limiti sayesinde uzun for satırları daha az kırılır
  // ─────────────────────────────────────────────────────────────────────────────
  public void forLoopExample() {
    List<String> items = new ArrayList<>();

    for (String item : items) {
      System.out.println(item);
    }

    for (int i = 0; i < items.size(); i++) {
      System.out.println(items.get(i));
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 26) DEĞİŞKEN BİLDİRİMLERİ
  //     - Satır başına tek değişken
  //     - Tip ve ad arasında tek boşluk
  //     - Google ile aynı
  // ─────────────────────────────────────────────────────────────────────────────
  public void variableDeclarationExample() {
    int width = 100;
    int height = 200;
    String label = "boyut";
    System.out.println(width + " x " + height + " " + label);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 27) INSTANCEOF FORMATLAMA
  //     - instanceof anahtar kelimesi etrafında boşluk
  //     - Google ile aynı
  // ─────────────────────────────────────────────────────────────────────────────
  public void instanceofExample() {
    Object obj = "merhaba";
    if (obj instanceof String) {
      String text = (String) obj;
      System.out.println(text);
    }
    // Pattern matching instanceof (Java 16+):
    // if (obj instanceof String text) { ... }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 28) METOT BİLDİRİM FORMATLAMA
  //     - Kısa parametreler tek satırda
  //     - Uzun parametreler alt satıra, +8 continuation indent (Google: +4)
  // ─────────────────────────────────────────────────────────────────────────────
  public void shortParams(int a, int b) {
    System.out.println(a + b);
  }

  public void longParams(
      String firstName, String lastName, int age, String city, String country, String postalCode) {
    // Palantir: parametreler +8 indent (Google: +4)
    System.out.println(firstName + lastName + age + city + country + postalCode);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 29) DETERMİNİSTİK FORMATLAMA
  //     Google ile aynı: aynı kodu her zaman aynı şekilde formatlar.
  //     Elle yapılan düzenlemeleri KORUMAZ.
  //     120 karaktere sığan ifadeler TEK SATIRA çekilir.
  // ─────────────────────────────────────────────────────────────────────────────
  public void deterministicExample(Map<String, List<String>> data) {
    int sum = 1 + 2 + 3;

    String combined =
        data.entrySet().stream()
            .filter(entry -> !entry.getValue().isEmpty())
            .map(entry -> entry.getKey() + "=" + String.join(",", entry.getValue()))
            .collect(Collectors.joining("; "));

    System.out.println(sum + combined);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 30) GOOGLE vs PALANTIR KARŞILAŞTIRMA ÖZETİ
  //
  //     | Özellik                 | Google         | Palantir       |
  //     |─────────────────────────|────────────────|────────────────|
  //     | Block indent            | 2 boşluk       | 4 boşluk       |
  //     | Continuation indent     | 4 boşluk       | 8 boşluk       |
  //     | Satır limiti            | 100 karakter   | 120 karakter   |
  //     | Stil seçimi             | Yok (.aosp())  | .style("...")  |
  //     | Javadoc formatlama      | Evet           | Evet           |
  //     | formatJavadoc() seçenek | Evet           | Evet           |
  //     | Import sıralaması       | Gruplu         | Tekdüze        |
  //     | Fork kaynağı            | Orijinal       | Google fork    |
  //     | Opinionated             | Evet           | Evet           |
  //     | Özelleştirilebilir      | Hayır          | Hayır          |
  //
  //     Sonuç: Palantir, Google'ın "daha geniş alan" versiyonudur.
  //     Daha fazla satır, daha az kırılma, daha büyük indent.
  // ─────────────────────────────────────────────────────────────────────────────
  public void comparisonNote() {
    System.out.println("Palantir = Google + daha geniş alan (120 char, 4 indent, 8 cont.)");
  }

  private void helperMethod(int a, int b, int c) {
    System.out.println(a + b + c);
  }
}

