package com.example.tooling;

import java.util.ArrayList;
import java.util.List;

/**
 * Eclipse JDT Format kurallarını gösteren örnek sınıf.
 *
 * <p>Spotless yapılandırması: eclipse('4.26').configFile('eclipse-prefs.xml')
 *
 * <p>XML config dosyası ile HER KURALI ayrı ayrı özelleştirebilirsin. En esnek formatter.
 */
public class EclipseFormatShowcase {

  // ─────────────────────────────────────────────────────────────────────────────
  // 1) XML CONFIG İLE TAM ÖZELLEŞTİRME
  //    Eclipse IDE'den export edilen .xml veya .prefs dosyası kullanılır.
  //    Yapılandırma:
  //      eclipse('4.26').configFile('eclipse-prefs.xml')
  //      eclipse('4.26').configProperties("key=value\nkey2=value2")
  //      eclipse('4.26').configXml("<xml>...</xml>")
  //    200+ ayarlanabilir parametre mevcuttur.
  // ─────────────────────────────────────────────────────────────────────────────
  public void configExample() {
    // Eclipse formatter XML dosyasındaki her property ayrı bir kuralı kontrol eder
    // org.eclipse.jdt.core.formatter.insert_space_before_opening_paren_in_if = insert
    // org.eclipse.jdt.core.formatter.brace_position_for_method_declaration = end_of_line
    System.out.println("200+ ayar XML ile kontrol edilir");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 2) INDENT STİLİ SEÇİMİ
  //    Tab veya boşluk, boyut ayarlanabilir.
  //    Config key: org.eclipse.jdt.core.formatter.tabulation.char = tab|space|mixed
  //    Config key: org.eclipse.jdt.core.formatter.tabulation.size = 2|4|8
  // ─────────────────────────────────────────────────────────────────────────────
  public void indentExample() {
    // Tab boyutu: 2, 4 veya 8 olabilir (varsayılan 4)
    // Tab veya boşluk seçilebilir
    if (true) {
      System.out.println("Indent boyutu config ile ayarlanır");
      if (true) {
        System.out.println("İç içe bloklar");
      }
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 3) BRACE POZİSYONU — K&R, Allman, GNU stil seçimi
  //    Config key: org.eclipse.jdt.core.formatter.brace_position_for_*
  //    Değerler: end_of_line (K&R), next_line (Allman), next_line_shifted (GNU)
  //
  //    K&R stili:        if (x) {
  //    Allman stili:     if (x)
  //                      {
  //    GNU stili:        if (x)
  //                        {
  // ─────────────────────────────────────────────────────────────────────────────
  public void bracePositionExample() {
    // K&R (varsayılan) — açılış { aynı satırda
    int value = 42;
    if (value > 10) {
      System.out.println("K&R stili");
    }

    // Allman stili config ile seçilebilir:
    // brace_position_for_block = next_line
    // Bu durumda { bir alt satıra geçer

    // Her yapı için ayrı ayar:
    // brace_position_for_method_declaration
    // brace_position_for_type_declaration
    // brace_position_for_block
    // brace_position_for_switch
    // brace_position_for_anonymous_type_declaration
    System.out.println("Her yapı için ayrı brace pozisyonu");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 4) SATIR UZUNLUĞU — İstediğin değer (60-200+)
  //    Config key: org.eclipse.jdt.core.formatter.lineSplit = 120
  //    Google: sabit 100 | Eclipse: istediğin değer
  // ─────────────────────────────────────────────────────────────────────────────
  public void lineLengthExample() {
    // lineSplit = 80  → daha agresif kırma
    // lineSplit = 120 → daha az kırma
    // lineSplit = 200 → neredeyse hiç kırmaz
    String line =
        "Eclipse'de satır uzunluğunu istediğin değere ayarlayabilirsin, Google gibi sabit"
            + " değildir.";
    System.out.println(line);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 5) BOŞLUK KONTROLLERİ — Parantez içi, operatör, virgül AYRI AYRI
  //    Config keys:
  //      insert_space_before_opening_paren_in_method_invocation = do not insert
  //      insert_space_after_comma_in_method_invocation_arguments = insert
  //      insert_space_before_binary_operator = insert
  //      insert_space_after_binary_operator = insert
  //      insert_space_after_opening_paren_in_if = do not insert
  // ─────────────────────────────────────────────────────────────────────────────
  public void spacingExample() {
    int a = 1;
    int b = 2;

    // Operatör boşlukları ayrı ayrı kontrol edilir
    int sum = a + b; // binary operator etrafı
    boolean check = (a > b); // parantez içi boşluk ayarlanabilir

    // Virgül sonrası boşluk
    helperMethod(a, b, sum);

    // if parantezi içi boşluk: ( x ) veya (x) → config ile seçilir
    if (check) {
      System.out.println("Boşluk kuralları çok granüler");
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 6) METHOD CHAINING WRAP — Never / When Necessary / Always
  //    Config key: org.eclipse.jdt.core.formatter.alignment_for_selector_in_method_invocation
  //    Değerler:
  //      0  = Do not wrap (never)
  //      16 = Wrap where necessary
  //      32 = Wrap first element
  //      48 = Wrap all elements
  //      +1 = Force split (her zaman böl)
  //      +2 = Indent on column (sütuna hizala)
  // ─────────────────────────────────────────────────────────────────────────────
  public void methodChainingWrapExample() {
    List<String> names = new ArrayList<>();

    // alignment = 0 (Do not wrap) → her şey tek satır, ne olursa olsun
    // alignment = 48 (Wrap all) → her .method() alt satırda
    // alignment = 16 (Wrap necessary) → sadece sığmazsa kır
    names.stream().filter(n -> n.length() > 3).map(String::toUpperCase).count();

    // + indent seçeneği:
    //   +0 = default indent
    //   +2 = column indent (önceki satıra hizala)
    System.out.println("Method chaining stili tamamen ayarlanabilir");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 7) PARAMETRE HİZALAMA — Wrap + Indent veya Wrap + Align
  //    Config key: alignment_for_arguments_in_method_invocation
  //    Wrap + Indent:    method(
  //                          arg1,
  //                          arg2);
  //    Wrap + Align:     method(arg1,
  //                             arg2);
  // ─────────────────────────────────────────────────────────────────────────────
  public void parameterAlignmentExample() {
    // Indent modu: parametreler indent ile devam eder
    String result = String.format("Ad: %s, Soyad: %s, Yaş: %d", "Ali", "Veli", 30);

    // Align modu: parametreler açılış parantezine hizalanır
    // Eclipse'de bu iki mod arasında config ile geçiş yapılır
    System.out.println(result);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 8) BLANK LINE KONTROLLERİ — Sınıf başı/sonu, metotlar arası sayı
  //    Config keys:
  //      blank_lines_before_method = 1
  //      blank_lines_after_last_member = 0
  //      blank_lines_before_first_class_body_declaration = 0
  //      blank_lines_between_type_declarations = 1
  //      number_of_empty_lines_to_preserve = 1
  //    Her bir boş satır kuralı ayrı ayrı ayarlanır.
  // ─────────────────────────────────────────────────────────────────────────────
  private int fieldA = 1;

  private int fieldB = 2;

  public void blankLineExample() {
    // blank_lines_before_method = 1 → metotlar arası 1 boş satır
    // number_of_empty_lines_to_preserve = 1 → fazla boş satırlar 1'e iner
    System.out.println(fieldA + fieldB);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 9) SORT MEMBERS — Üyeleri kategoriye göre sıralama
  //    Yapılandırma: eclipse().sortMembersEnabled(true)
  //    Sıralama: SF,SI,SM,F,I,C,M,T
  //      SF = Static Fields
  //      SI = Static Initializers
  //      SM = Static Methods
  //      F  = Fields
  //      I  = Initializers
  //      C  = Constructors
  //      M  = Methods
  //      T  = Nested Types
  //    Visibility sırası: B,V,R,D (Public, Protected, Package, Private)
  // ─────────────────────────────────────────────────────────────────────────────
  public static final String STATIC_FIELD = "statik alan"; // SF

  public static void staticMethod() { // SM
    System.out.println("Statik metot");
  }

  public EclipseFormatShowcase() { // C
    System.out.println("Yapıcı");
  }

  public void instanceMethod() { // M
    System.out.println("Instance metot");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 10) COMMENT FORMATLAMA — Block / Line / Javadoc ayrı kontrol
  //     Config keys:
  //       comment.format_block_comments = true|false
  //       comment.format_line_comments = true|false
  //       comment.format_javadoc_comments = true|false
  //       comment.indent_root_tags = true
  //       comment.indent_parameter_description = true
  //       comment.new_lines_at_javadoc_boundaries = true
  // ─────────────────────────────────────────────────────────────────────────────

  /** Javadoc formatlama ayrı açılıp kapatılabilir. */
  public void commentFormattingExample() {
    // Line comment formatlama ayrı kontrol edilir

    /* Block comment formatlama
     * da ayrı kontrol edilir.
     * Eclipse'de her yorum tipi bağımsız ayarlanır.
     */
    System.out.println("Comment formatlama granüler kontrol");
  }

  private void helperMethod(int a, int b, int c) {
    System.out.println(a + b + c);
  }
}

