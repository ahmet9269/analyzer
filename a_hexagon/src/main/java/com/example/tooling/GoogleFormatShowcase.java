package com.example.tooling;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Google Java Format kurallarını gösteren örnek sınıf.
 *
 * <p>Her bölüm bir kuralı açıklar ve örnek kod içerir.
 */
public class GoogleFormatShowcase {

  // ─────────────────────────────────────────────────────────────────────────────
  // 1) INDENTATION — 2 boşluk indent (AOSP modunda 4)
  //    Tab kullanılmaz. Continuation indent: 4 boşluk.
  // ─────────────────────────────────────────────────────────────────────────────
  public void indentationExample() {
    // 2 boşluk indent (Google stili)
    if (true) {
      System.out.println("İlk seviye: 2 boşluk");
      if (true) {
        System.out.println("İkinci seviye: 4 boşluk");
      }
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 2) SATIR UZUNLUĞU — Maksimum 100 karakter
  //    Aşılırsa formatter otomatik böler.
  // ─────────────────────────────────────────────────────────────────────────────
  public void lineLengthExample() {
    // 100 karakteri aşmayan satır → tek satırda kalır
    String shortLine = "Bu satır kısa olduğu için formatter dokunmaz.";

    // 100 karakteri aşan satır → formatter otomatik böler
    String longLine =
        "Bu satır çok uzun olduğu için Google Java Format tarafından otomatik olarak alt satıra"
            + " bölünür.";

    System.out.println(shortLine + longLine);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 3) SATIR KIRMA (Line Wrapping)
  //    - Method chaining: sığıyorsa tek satır, sığmazsa her .method() alt satıra
  //    - Parametreler: sığıyorsa tek satır, sığmazsa her parametre alt satıra
  //    - Operatörler: operatörden önce kırılır
  //    - Kırılan satırlar +4 boşluk ile devam eder
  // ─────────────────────────────────────────────────────────────────────────────
  public void lineWrappingExample() {
    List<String> names = new ArrayList<>();

    // Method chaining — sığıyorsa tek satır
    List<String> shortChain = names.stream().map(String::toUpperCase).collect(Collectors.toList());

    // Method chaining — sığmıyorsa her method alt satıra, +4 boşluk indent
    List<String> longChain =
        names.stream()
            .filter(name -> name.length() > 3)
            .map(String::toUpperCase)
            .sorted()
            .collect(Collectors.toList());

    // Parametre listesi — sığmazsa alt satıra, +4 boşluk
    String result =
        String.format("Ad: %s, Soyad: %s, Yaş: %d, Şehir: %s", "Ali", "Veli", 30, "İstanbul");

    // Operatörlerden önce kırılma
    boolean condition =
        names.size() > 10 && !names.isEmpty() && names.contains("test") && result.length() > 100;

    System.out.println(shortChain.size() + longChain.size() + result + condition);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 4) BOŞLUKLAR
  //    - if/for/while/catch sonrası boşluk: if (x)
  //    - Operatörler etrafında boşluk: a + b
  //    - Virgülden sonra boşluk: foo(a, b, c)
  //    - Süslü parantez öncesi boşluk: if (x) {
  // ─────────────────────────────────────────────────────────────────────────────
  public void spacingExample() {
    // if sonrası boşluk + süslü parantez öncesi boşluk
    int x = 5;
    if (x > 3) {
      System.out.println("Boşluk kuralı");
    }

    // for sonrası boşluk
    for (int i = 0; i < 10; i++) {
      x = x + i; // operatör etrafında boşluk
    }

    // while sonrası boşluk
    while (x > 0) {
      x--;
    }

    // catch sonrası boşluk, virgülden sonra boşluk
    try {
      helperMethod(x, 10, 20);
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 5) SÜSLÜ PARANTEZLER (Braces) — K&R stili
  //    Açılış { aynı satırda.
  //    Tek satırlık if/else bile süslü parantez kullanır.
  // ─────────────────────────────────────────────────────────────────────────────
  public void bracesExample() {
    int value = 42;

    // K&R stili: açılış { aynı satırda
    if (value > 10) {
      System.out.println("Büyük");
    } else if (value > 5) {
      System.out.println("Orta");
    } else {
      System.out.println("Küçük");
    }

    // Tek satırlık bloklar da süslü parantezle
    if (value == 42) {
      System.out.println("Cevap bulundu");
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 6) IMPORT SIRALAMASI
  //    - Statik import'lar ayrı blokta (üstte)
  //    - Alfabetik sıralama
  //    - Wildcard import (*) kullanılmaması önerilir
  //    (Bu dosyanın en üstündeki import'lara bakınız)
  // ─────────────────────────────────────────────────────────────────────────────

  // ─────────────────────────────────────────────────────────────────────────────
  // 7) BOŞ SATIRLAR
  //    - Sınıf üyeleri arasında tek boş satır
  //    - Metot içinde mantıksal gruplama için boş satır
  //    - Ardışık boş satırlar teke indirilir
  // ─────────────────────────────────────────────────────────────────────────────
  private int fieldOne = 1;

  private int fieldTwo = 2;

  public void emptyLinesExample() {
    // Mantıksal gruplama — hazırlık
    List<String> items = new ArrayList<>();
    items.add("bir");
    items.add("iki");

    // Mantıksal gruplama — işlem
    Collections.sort(items);

    // Mantıksal gruplama — çıktı
    System.out.println(items);

    // NOT: 3 ardışık boş satır yazsan bile formatter 1'e düşürür
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 8) JAVADOC
  //    formatJavadoc(true) ile Javadoc blokları da düzenlenir.
  //    /** ... */ formatında yazılır.
  // ─────────────────────────────────────────────────────────────────────────────

  /**
   * Javadoc örneği — formatter bunu düzgün hizalar.
   *
   * @param name kullanıcı adı
   * @param age kullanıcı yaşı
   * @return formatlanmış string
   */
  public String javadocExample(String name, int age) {
    return String.format("%s (%d)", name, age);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 9) ANNOTATION'LAR
  //    - Her annotation kendi satırında
  //    - Parametre annotation'ları aynı satırda kalabilir
  // ─────────────────────────────────────────────────────────────────────────────
  @Override
  public String toString() {
    return "GoogleFormatShowcase";
  }

  @SuppressWarnings("unused")
  @Deprecated
  public void multipleAnnotationsExample() {
    // Her annotation ayrı satırda
    System.out.println("Deprecated method");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 10) DETERMİNİSTİK FORMATLAMA
  //     Aynı kodu her zaman aynı şekilde formatlar.
  //     Elle yapılan düzenlemeleri KORUMAZ.
  //     100 karaktere sığan ifadeler TEK SATIRA çekilir.
  // ─────────────────────────────────────────────────────────────────────────────
  public void deterministicExample(Map<String, List<String>> data) {
    // Kısa ifade → formatter tek satırda tutar
    int sum = 1 + 2 + 3;

    // Uzun ifade → formatter otomatik böler
    String combined =
        data.entrySet().stream()
            .filter(entry -> !entry.getValue().isEmpty())
            .map(entry -> entry.getKey() + "=" + String.join(",", entry.getValue()))
            .collect(Collectors.joining("; "));

    System.out.println(sum + combined);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 11) SWITCH / CASE FORMATLAMA
  //     - case blokları 2 boşluk indent
  //     - case içi kod +2 daha (toplamda 4)
  //     - Fall-through durumunda yorum beklenir
  //     - Switch expression (Java 14+) da desteklenir
  // ─────────────────────────────────────────────────────────────────────────────
  public void switchCaseExample(int day) {
    // case blokları switch'e göre +2 indent
    // case içi kod case'e göre +2 indent
    switch (day) {
      case 1:
        System.out.println("Pazartesi");
        break;
      case 2:
        System.out.println("Salı");
        break;
      case 6:
      case 7:
        // Birden fazla case aynı bloğu paylaşabilir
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
  //     - Uzun enum'lar veya gövdeli enum'lar alt alta yazılır
  //     - Her sabit arasında virgül, son sabitsiz satırda noktalı virgül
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
  //     - Kısa initializer tek satırda
  //     - Uzun initializer alt alta, her eleman ayrı satırda
  //     - Trailing comma desteklenir
  // ─────────────────────────────────────────────────────────────────────────────
  public void arrayInitializerExample() {
    // Kısa → tek satır
    int[] shortArray = {1, 2, 3};

    // Uzun → alt alta
    String[] longArray = {
      "birinci eleman", "ikinci eleman", "üçüncü eleman", "dördüncü eleman", "beşinci eleman",
    };

    // Çok boyutlu array
    int[][] matrix = {
      {1, 2, 3},
      {4, 5, 6},
      {7, 8, 9},
    };

    System.out.println(shortArray.length + longArray.length + matrix.length);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 14) LAMBDA İFADE FORMATLAMA
  //     - Kısa lambda tek satırda: x -> x + 1
  //     - Uzun lambda blok formatında: x -> { ... }
  //     - Parametresiz: () -> doSomething()
  //     - Çok parametreli: (a, b) -> a + b
  //     - Tip belirtilmiş: (String a, String b) -> a + b
  // ─────────────────────────────────────────────────────────────────────────────
  public void lambdaExample() {
    List<String> names = new ArrayList<>();

    // Kısa lambda → tek satır
    names.sort((a, b) -> a.compareTo(b));

    // Parametresiz lambda
    Runnable task = () -> System.out.println("Çalıştırıldı");
    task.run();

    // Blok lambda → süslü parantezli
    names.forEach(
        name -> {
          String upper = name.toUpperCase();
          System.out.println(upper);
        });
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 15) TERNARY OPERATÖR FORMATLAMA
  //     - Kısa ternary tek satırda
  //     - Uzun ternary → koşul ilk satırda, ? ve : alt satırlarda
  //     - İç içe ternary'ler de formatlanır (tavsiye edilmez)
  // ─────────────────────────────────────────────────────────────────────────────
  public void ternaryExample() {
    int value = 42;

    // Kısa → tek satır
    String label = value > 10 ? "büyük" : "küçük";

    // Uzun → alt satırlara bölünür
    String detail =
        value > 100
            ? "Bu değer çok büyük olduğu için özel bir açıklama gerektirir"
            : "Bu değer normal aralıkta olduğu için varsayılan açıklama yeterlidir";

    // İç içe ternary (okunması zor, kaçınılmalı)
    String nested = value > 100 ? "yüksek" : value > 50 ? "orta" : "düşük";

    System.out.println(label + detail + nested);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 16) TRY-WITH-RESOURCES FORMATLAMA
  //     - Kısa resource tek satırda
  //     - Birden fazla resource → her biri ayrı satırda, noktalı virgülle ayrılır
  //     - Parantez içi +4 continuation indent
  // ─────────────────────────────────────────────────────────────────────────────
  public void tryWithResourcesExample() {
    // Tek resource → try satırında
    try (java.io.StringReader reader = new java.io.StringReader("test")) {
      System.out.println(reader.read());
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }

    // Birden fazla resource → noktalı virgülle ayrılır
    try (java.io.StringReader reader1 = new java.io.StringReader("bir");
        java.io.StringReader reader2 = new java.io.StringReader("iki")) {
      System.out.println(reader1.read() + reader2.read());
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 17) MULTI-CATCH FORMATLAMA
  //     - Kısa multi-catch tek satırda: catch (A | B e)
  //     - Uzun multi-catch → | operatörü alt satıra geçer
  // ─────────────────────────────────────────────────────────────────────────────
  public void multiCatchExample() {
    // Kısa multi-catch → tek satır
    try {
      Integer.parseInt("test");
    } catch (NumberFormatException | ArithmeticException e) {
      System.out.println("Hata: " + e.getMessage());
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 18) GENERIC TİP FORMATLAMA
  //     - Basit generic tek satırda: List<String>
  //     - İç içe generic sığmazsa bölünür
  //     - Wildcard: List<? extends Number>
  //     - Bounded: <T extends Comparable<T>>
  // ─────────────────────────────────────────────────────────────────────────────
  public <T extends Comparable<T>> void genericExample(List<T> items) {
    // Basit generic
    List<String> names = new ArrayList<>();

    // İç içe generic
    Map<String, List<String>> grouped = Map.of("test", names);

    // Wildcard generic
    List<? extends Number> numbers = new ArrayList<Integer>();

    System.out.println(items.size() + grouped.size() + numbers.size());
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 19) THROWS CLAUSE FORMATLAMA
  //     - Kısa throws tek satırda
  //     - Uzun throws → exception listesi alt satıra geçer
  //     - Virgülden sonra boşluk
  // ─────────────────────────────────────────────────────────────────────────────
  public void shortThrowsExample() throws IllegalArgumentException {
    throw new IllegalArgumentException("örnek hata");
  }

  public void longThrowsExample()
      throws IllegalArgumentException, UnsupportedOperationException, IndexOutOfBoundsException {
    // Çok exception → alt satıra bölünür, +4 continuation indent
    System.out.println("Uzun throws listesi");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 20) EXTENDS / IMPLEMENTS FORMATLAMA
  //     - Kısa implements tek satırda
  //     - Uzun implements → her interface alt satırda
  //     - extends de aynı kurala tabi
  // ─────────────────────────────────────────────────────────────────────────────
  interface Readable {
    void read();
  }

  interface Writable {
    void write();
  }

  // Kısa → tek satır
  static class SimpleClass implements Readable {
    @Override
    public void read() {}
  }

  // Uzun → alt satırlara bölünür
  abstract static class ComplexClass implements Readable, Writable, java.io.Serializable {
    // implements listesi sığmayınca alt satıra geçer
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 21) CAST İFADE FORMATLAMA
  //     - Cast operatörü ve hedef arasında boşluk yok: (int) value
  //     - Cast'ten sonra boşluk var
  // ─────────────────────────────────────────────────────────────────────────────
  public void castExample() {
    Object obj = "merhaba";
    // Cast → parantez içi boşluksuz, sonrasında boşluk
    String text = (String) obj;

    double pi = 3.14;
    int truncated = (int) pi; // (int) sonrası boşluk

    System.out.println(text + truncated);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 22) STRING CONCATENATION KIRILMA NOKTALARI
  //     - + operatörü alt satırın BAŞINDA yer alır (Google stili)
  //     - Her + ile kırılan satır +4 continuation indent alır
  //     - reflowLongStrings() seçeneği ile uzun string'ler otomatik bölünür
  // ─────────────────────────────────────────────────────────────────────────────
  public void stringConcatenationExample() {
    // Kısa → tek satır
    String shortConcat = "Merhaba" + " " + "Dünya";

    // Uzun → + operatörü alt satırın başında
    String longConcat =
        "Bu çok uzun bir string birleştirmesidir"
            + " ve Google Java Format + operatörünü"
            + " alt satırın başına koyar"
            + " böylece okunabilirlik artar";

    System.out.println(shortConcat + longConcat);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 23) CONTINUATION INDENT DETAYLARI
  //     - Atama sağ tarafı: +4 boşluk
  //     - Metot parametreleri: +4 boşluk
  //     - Koşul devamı: +4 boşluk
  //     - Zincir metot: +4 boşluk
  //     - Tüm continuation'lar tutarlı olarak 4 boşluktur
  // ─────────────────────────────────────────────────────────────────────────────
  public void continuationIndentExample() {
    List<String> names = new ArrayList<>();

    // Atama continuation (+4)
    String longAssignment =
        "Bu değer çok uzun olduğu için atama sağ tarafı alt satıra (+4 indent) geçer";

    // Koşul continuation (+4)
    if (longAssignment.length() > 10 && !longAssignment.isEmpty() && names.isEmpty()) {
      System.out.println("Koşul devamı +4 indent");
    }

    // Return continuation (+4)
    System.out.println(longAssignment);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 24) PARANTEZ İÇİ İFADE FORMATLAMA
  //     - Parantez içinde boşluk yok: (x + y) değil ( x + y )
  //     - İç içe parantezler normal kurallarla formatlanır
  //     - Gereksiz parantezler kaldırılmaz (formatter sadece formatlar)
  // ─────────────────────────────────────────────────────────────────────────────
  public void parenthesizedExpressionExample() {
    int a = 5;
    int b = 10;
    int c = 15;

    // Parantez içi boşluksuz
    int result = (a + b) * c;
    int nested = ((a + b) * (c - a));

    // Gereksiz parantez → formatter kaldırmaz, sadece formatlar
    int redundant = (a);

    System.out.println(result + nested + redundant);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 25) FOR-EACH ve GELENEKSEL FOR FORMATLAMA
  //     - for (Type item : collection) → boşluklar her yerde
  //     - for (int i = 0; i < n; i++) → noktalı virgülden sonra boşluk
  //     - Uzun for ifadesi → kırılma kuralları uygulanır
  // ─────────────────────────────────────────────────────────────────────────────
  public void forLoopExample() {
    List<String> items = new ArrayList<>();

    // For-each → iki nokta etrafında boşluk
    for (String item : items) {
      System.out.println(item);
    }

    // Geleneksel for → noktalı virgül sonrası boşluk
    for (int i = 0; i < items.size(); i++) {
      System.out.println(items.get(i));
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 26) DEĞİŞKEN BİLDİRİMLERİ
  //     - Satır başına tek değişken (bir satırda int a, b, c; yapılmaz)
  //     - Değişken tipi ve adı arasında tek boşluk
  //     - Atama operatörü etrafında boşluk
  // ─────────────────────────────────────────────────────────────────────────────
  public void variableDeclarationExample() {
    // Doğru: her değişken ayrı satırda
    int width = 100;
    int height = 200;
    String label = "boyut";

    // Formatter int a, b, c; gibi yazımı bozmaz ama Google Style Guide'a aykırıdır
    System.out.println(width + " x " + height + " " + label);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 27) reflowLongStrings() SEÇENEĞİ
  //     Yapılandırma: googleJavaFormat('1.19.2').reflowLongStrings()
  //     - 100 karakteri aşan string literal'leri otomatik böler
  //     - + operatörü ile parçalara ayırır
  //     - Varsayılan olarak KAPALI, açıkça etkinleştirilmeli
  // ─────────────────────────────────────────────────────────────────────────────
  public void reflowLongStringsExample() {
    // reflowLongStrings() KAPALI iken → string olduğu gibi kalır (100 aşsa bile)
    // reflowLongStrings() AÇIK iken → otomatik bölünür:

    // AÇIK durumda uzun string şöyle bölünür:
    String reflowed =
        "Bu çok uzun bir string literal'dir ve reflowLongStrings"
            + " seçeneği açık olduğunda Google Java Format"
            + " bunu otomatik olarak + ile böler";

    System.out.println(reflowed);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 28) AOSP MODU FARKLARI
  //     Yapılandırma: googleJavaFormat('1.19.2').aosp()
  //     - Indent: 4 boşluk (Google: 2)
  //     - Continuation indent: 8 boşluk (Google: 4)
  //     - Satır limiti: 100 karakter (aynı)
  //     - Diğer tüm kurallar aynı
  //     AOSP = Android Open Source Project stili
  // ─────────────────────────────────────────────────────────────────────────────
  public void aospModeExample() {
    // Google stili (varsayılan):
    //   if (condition) {
    //   ··doSomething();     ← 2 boşluk
    //   }

    // AOSP stili (.aosp()):
    //   if (condition) {
    //   ····doSomething();   ← 4 boşluk
    //   }

    // Continuation indent farkı:
    // Google: +4 boşluk
    // AOSP:   +8 boşluk
    System.out.println("AOSP: Android projeleri için 4 boşluk indent");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 29) INSTANCEOF FORMATLAMA
  //     - instanceof anahtar kelimesi etrafında boşluk
  //     - Pattern matching instanceof (Java 16+): instanceof String s
  // ─────────────────────────────────────────────────────────────────────────────
  public void instanceofExample() {
    Object obj = "merhaba";

    // Klasik instanceof
    if (obj instanceof String) {
      String text = (String) obj;
      System.out.println(text);
    }

    // Pattern matching instanceof (Java 16+)
    // Google Java Format 1.19.2 bu syntax'ı destekler (Java 17 toolchain gerekir)
    // if (obj instanceof String text) {
    //   System.out.println(text.toUpperCase());
    // }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 30) METOT BİLDİRİM FORMATLAMA
  //     - Erişim belirleyici + dönüş tipi + metot adı aynı satırda
  //     - Parametreler sığıyorsa aynı satırda
  //     - Sığmazsa her parametre alt satırda (+4 indent)
  //     - Kapanış parantezi ve { aynı satırda
  // ─────────────────────────────────────────────────────────────────────────────

  // Kısa parametre listesi → tek satır
  public void shortParams(int a, int b) {
    System.out.println(a + b);
  }

  // Uzun parametre listesi → alt satıra bölünür
  public void longParams(
      String firstName, String lastName, int age, String city, String country, String postalCode) {
    System.out.println(firstName + lastName + age + city + country + postalCode);
  }

  private void helperMethod(int a, int b, int c) {
    System.out.println(a + b + c);
  }
}

