package com.example.tooling;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Checkstyle kurallarını gösteren örnek sınıf.
 *
 * <p>Her bölüm bir kuralı açıklar, DOĞRU ve YANLIŞ kullanımı yorumla gösterir. Bu dosya
 * Checkstyle'dan hatasız geçecek şekilde yazılmıştır — yanlış örnekler yorum satırındadır.
 *
 * <p>Kurallar config/checkstyle/checkstyle.xml dosyasında tanımlıdır.
 */
public class CheckstyleShowcase {

  // ═══════════════════════════════════════════════════════════════════════════
  //                      NAMING (İsimlendirme) KURALLARI
  // ═══════════════════════════════════════════════════════════════════════════

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 5: TypeName — Tür isimleri UpperCamelCase
  //
  // Sınıf, interface, enum, annotation isimleri büyük harfle başlar.
  //
  // DOĞRU: CheckstyleShowcase, OrderService, UserDto
  // YANLIŞ: checkstyleShowcase, order_service, userDTO
  //
  // XML: <module name="TypeName">
  //        <property name="format" value="^[A-Z][a-zA-Z0-9]*$"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  // class myBadClass {}        // ← HATA: küçük harfle başlıyor
  // class Order_Service {}     // ← HATA: alt çizgi var
  interface GoodInterface {} //    ← DOĞRU: UpperCamelCase

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 6: MethodName — Metod isimleri lowerCamelCase
  //
  // Metod adları küçük harfle başlar, kelimeler birleşik yazılır.
  //
  // DOĞRU: getName(), calculateTotal(), processOrder()
  // YANLIŞ: GetName(), calculate_total(), ProcessOrder()
  //
  // XML: <module name="MethodName">
  //        <property name="format" value="^[a-z][a-zA-Z0-9]*$"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  public void correctMethodName() {
    // ← DOĞRU: lowerCamelCase
  }

  // public void BadMethodName() {}    // ← HATA: büyük harfle başlıyor
  // public void bad_method_name() {}  // ← HATA: alt çizgi var

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 7: ParameterName — Parametre isimleri lowerCamelCase
  //
  // DOĞRU: void process(String inputData, int maxRetries)
  // YANLIŞ: void process(String InputData, int max_retries)
  //
  // XML: <module name="ParameterName">
  //        <property name="format" value="^[a-z][a-zA-Z0-9]*$"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  public void parameterExample(String inputData, int maxRetries) {
    System.out.println(inputData + maxRetries);
  }

  // void bad(String InputData) {}   // ← HATA: büyük harfle başlıyor
  // void bad(int max_retries) {}    // ← HATA: alt çizgi var

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 8: LocalVariableName — Yerel değişkenler lowerCamelCase
  //
  // DOĞRU: int itemCount = 0;
  // YANLIŞ: int ItemCount = 0; veya int item_count = 0;
  //
  // XML: <module name="LocalVariableName">
  //        <property name="format" value="^[a-z][a-zA-Z0-9]*$"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  public void localVariableExample() {
    int itemCount = 0; //            ← DOĞRU
    String userName = "admin"; //    ← DOĞRU
    // int ItemCount = 0;            // ← HATA: büyük harfle başlıyor
    // String user_name = "admin";   // ← HATA: alt çizgi var
    System.out.println(itemCount + userName);
  }

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 9: ConstantName — Sabitler UPPER_SNAKE_CASE
  //
  // static final alanlar büyük harfle ve alt çizgiyle yazılır.
  //
  // DOĞRU: MAX_SIZE, DEFAULT_TIMEOUT, API_KEY
  // YANLIŞ: maxSize, defaultTimeout, apiKey
  //
  // XML: <module name="ConstantName">
  //        <property name="format" value="^[A-Z][A-Z0-9]*(_[A-Z0-9]+)*$"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  private static final int MAX_SIZE = 100; //        ← DOĞRU
  private static final String API_KEY = "abc"; //    ← DOĞRU
  // static final int maxSize = 100;                 // ← HATA: lowerCamelCase sabit olamaz

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 10: MemberName — Üye değişkenler lowerCamelCase
  //
  // Instance field (non-static, non-final) adları küçük harfle başlar.
  //
  // DOĞRU: private String userName;
  // YANLIŞ: private String UserName; veya private String m_userName;
  //
  // XML: <module name="MemberName">
  //        <property name="format" value="^[a-z][a-zA-Z0-9]*$"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  private String userName; //        ← DOĞRU
  private int orderCount; //         ← DOĞRU

  // private String UserName;        // ← HATA: büyük harfle başlıyor
  // private String m_userName;      // ← HATA: m_ prefix

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 11: PackageName — Paket ismi tamamen küçük harf
  //
  // DOĞRU: com.example.tooling
  // YANLIŞ: com.Example.Tooling, com.example_tooling
  //
  // XML: <module name="PackageName">
  //        <property name="format" value="^[a-z]+(\.[a-z][a-z0-9]*)*$"/>
  //      </module>
  //
  // (Bu sınıfın package satırı zaten doğru: com.example.tooling)
  // ─────────────────────────────────────────────────────────────────────────

  // ═══════════════════════════════════════════════════════════════════════════
  //                        IMPORT KURALLARI
  // ═══════════════════════════════════════════════════════════════════════════

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 12: AvoidStarImport — Wildcard import yasak
  //
  // DOĞRU: import java.util.List;
  // YANLIŞ: import java.util.*;
  //
  // Neden? Wildcard import hangi sınıfların kullanıldığını gizler,
  // farklı paketlerdeki aynı isimli sınıflar çakışabilir.
  //
  // XML: <module name="AvoidStarImport"/>
  // ─────────────────────────────────────────────────────────────────────────
  // ↑ Bu dosyanın import bölümünde tek tek import kullanılmış — doğru.
  // import java.util.*;  // ← HATA: wildcard import

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 13: UnusedImports — Kullanılmayan import yasak
  //
  // Dosyada kullanılmayan import satırları kaldırılmalı.
  // Spotless'ın removeUnusedImports() kuralıyla aynı işi kontrol eder.
  //
  // XML: <module name="UnusedImports"/>
  // ─────────────────────────────────────────────────────────────────────────
  // import java.awt.Color;   // ← HATA: hiçbir yerde kullanılmıyor

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 14: RedundantImport — Tekrarlı import yasak
  //
  // Aynı sınıf iki kez import edilmişse veya java.lang alt sınıfları
  // (String, Integer vb.) gereksiz import edilmişse hata verir.
  //
  // import java.util.List;
  // import java.util.List;   // ← HATA: tekrarlı
  // import java.lang.String; // ← HATA: java.lang otomatik import edilir
  //
  // XML: <module name="RedundantImport"/>
  // ─────────────────────────────────────────────────────────────────────────

  // ═══════════════════════════════════════════════════════════════════════════
  //                         SIZE (Boyut) KURALLARI
  // ═══════════════════════════════════════════════════════════════════════════

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 1: LineLength — Satır uzunluğu (max 100 karakter)
  //
  // import ve URL satırları hariç her satır en fazla 100 karakter.
  // Spotless otomatik düzeltir, Checkstyle sadece kontrol eder.
  //
  // XML: <module name="LineLength">
  //        <property name="max" value="100"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  public void lineLengthExample() {
    String ok = "Bu satır 100 karakterin altında, sorun yok.";
    // String bad = "Bu satır çok uzun ve 100 karakteri aşıyor, Checkstyle bunu hata olarak
    // raporlar çünkü okunabilirliği düşürür.";
    System.out.println(ok);
  }

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 4: FileLength — Dosya uzunluğu (max 500 satır)
  //
  // Tek dosya en fazla 500 satır. Daha uzun dosyalar God Class belirtisi.
  // Çözüm: Sınıfı alt sınıflara veya yardımcı sınıflara böl.
  //
  // XML: <module name="FileLength">
  //        <property name="max" value="500"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 15: MethodLength — Metod uzunluğu (max 50 satır)
  //
  // Bir metod en fazla 50 satır olabilir.
  // Uzun metod = okunabilirlik düşer, test yazmak zorlaşır.
  // Çözüm: Extract Method refactoring.
  //
  // XML: <module name="MethodLength">
  //        <property name="max" value="50"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  public void shortMethod() {
    // Bu metod kısa — 50 satırın altında. DOĞRU.
    System.out.println("Kısa ve okunabilir.");
  }

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 16: ParameterNumber — Parametre sayısı (max 5)
  //
  // Bir metod en fazla 5 parametre alabilir.
  // Daha fazlası → Builder pattern veya DTO kullan.
  //
  // DOĞRU: void create(String name, int age, String email)    — 3 parametre
  // YANLIŞ: void create(String a, int b, String c, int d, String e, int f) — 6!
  //
  // XML: <module name="ParameterNumber">
  //        <property name="max" value="5"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  public void fiveParamsOk(String a, int b, String c, int d, String e) {
    System.out.println(a + b + c + d + e);
  }

  // void sixParamsBad(String a, int b, String c,
  //                   int d, String e, int f) {}  // ← HATA: 6 parametre

  // ═══════════════════════════════════════════════════════════════════════════
  //                     WHITESPACE (Boşluk) KURALLARI
  // ═══════════════════════════════════════════════════════════════════════════

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 2: NewlineAtEndOfFile — Dosya sonunda newline
  //
  // Her dosya \n (newline) karakteriyle bitmelidir.
  // POSIX standardı — Git diff sorunlarını önler.
  // Spotless'ın endWithNewline kuralıyla aynı kontrol.
  //
  // XML: <module name="NewlineAtEndOfFile"/>
  //
  // (Bu dosya Spotless tarafından zaten \n ile bitiriliyor.)
  // ─────────────────────────────────────────────────────────────────────────

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 3: FileTabCharacter — Tab karakteri yasak
  //
  // Girinti için sadece space kullanılmalı.
  // Tab'ın ekrana kaç boşluk olarak yansıdığı IDE'ye bağlıdır → tutarsızlık.
  //
  // XML: <module name="FileTabCharacter">
  //        <property name="eachLine" value="true"/>
  //      </module>
  //
  // (Spotless zaten tab → 2 space dönüşümü yapıyor.)
  // ─────────────────────────────────────────────────────────────────────────

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 17: WhitespaceAround — Operatörler etrafında boşluk
  //
  // +, -, =, ==, &&, ||, {, } vb. etrafında boşluk olmalı.
  //
  // DOĞRU: int x = 1;        if (a == b) {
  // YANLIŞ: int x=1;          if (a==b){
  //
  // Boş constructor/metod/tür istisna: allowEmptyConstructors=true
  //
  // XML: <module name="WhitespaceAround">
  //        <property name="allowEmptyConstructors" value="true"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  public void whitespaceExample() {
    int x = 1; //          ← DOĞRU: = etrafında boşluk
    int y = x + 2; //      ← DOĞRU: + etrafında boşluk
    if (x == y) { //       ← DOĞRU: == ve { etrafında boşluk
      System.out.println("eşit");
    }
    // int x=1;            // ← HATA: = etrafında boşluk yok
    // if(x==y){           // ← HATA: ( ve == ve { etrafında boşluk yok
  }

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 18: GenericWhitespace — Generic parametrelerde boşluk
  //
  // DOĞRU: List<String>        Map<String, Integer>
  // YANLIŞ: List <String>      List< String >
  //
  // < ve > işaretlerinin etrafındaki boşluk kuralları:
  // • Açılış < → öncesinde boşluk YOK, sonrasında YOK
  // • Kapanış > → öncesinde YOK
  //
  // XML: <module name="GenericWhitespace"/>
  // ─────────────────────────────────────────────────────────────────────────
  public void genericExample() {
    List<String> names = List.of("a"); //         ← DOĞRU
    Map<String, Integer> scores = Map.of("a", 1); // ← DOĞRU
    // List <String> bad;                          // ← HATA: < öncesi boşluk
    // Map< String, Integer > bad;                 // ← HATA: < sonrası, > öncesi boşluk
    System.out.println(names.size() + scores.size());
  }

  // ═══════════════════════════════════════════════════════════════════════════
  //                        BLOCK (Blok) KURALLARI
  // ═══════════════════════════════════════════════════════════════════════════

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 19: NeedBraces — Süslü parantez zorunlu
  //
  // Tek satırlık if/else/for/while/do için bile {} zorunlu.
  // Brace olmadan eklenen satırlar scope dışında kalır → bug riski.
  //
  // DOĞRU:                        YANLIŞ:
  //   if (ok) {                     if (ok)
  //     doIt();                       doIt();
  //   }
  //
  // XML: <module name="NeedBraces"/>
  // ─────────────────────────────────────────────────────────────────────────
  public void needBracesExample() {
    boolean ok = true;
    if (ok) { //               ← DOĞRU: brace var
      System.out.println("ok");
    }
    for (int i = 0; i < 1; i++) { // ← DOĞRU: brace var
      System.out.println(i);
    }
    // if (ok)                      // ← HATA: brace yok
    //   System.out.println("ok");
  }

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 20: LeftCurly — Sol brace aynı satırda (K&R stili)
  //
  // DOĞRU (K&R):              YANLIŞ (Allman):
  //   if (x) {                  if (x)
  //     ...                     {
  //   }                           ...
  //                             }
  //
  // Sınıf, metod, if, for, while, switch hepsi K&R stili.
  //
  // XML: <module name="LeftCurly"/>
  // ─────────────────────────────────────────────────────────────────────────
  public void leftCurlyExample() { // ← DOĞRU: { aynı satırda
    if (true) { //                    ← DOĞRU
      System.out.println("K&R stili");
    }
  }

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 21: RightCurly — Sağ brace kuralları (same)
  //
  // } işaretinden sonra else, catch, finally aynı satırda gelir.
  //
  // DOĞRU:                        YANLIŞ:
  //   } else {                      }
  //   } catch (Exception e) {       else {
  //
  // XML: <module name="RightCurly">
  //        <property name="option" value="same"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  public void rightCurlyExample() {
    try {
      System.out.println("try");
    } catch (Exception e) { //     ← DOĞRU: } catch aynı satırda
      System.out.println("catch");
    } finally { //                  ← DOĞRU: } finally aynı satırda
      System.out.println("finally");
    }
  }

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 22: EmptyBlock — Boş blok yasak
  //
  // Boş catch/if/for blokları en azından yorum içermeli.
  //
  // YANLIŞ:                          DOĞRU:
  //   catch (Exception e) {}           catch (Exception e) {
  //                                      // intentionally ignored
  //                                    }
  //
  // XML: <module name="EmptyBlock">
  //        <property name="option" value="text"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  public void emptyBlockExample() {
    try {
      System.out.println("try");
    } catch (RuntimeException e) {
      // intentionally ignored — bilinen durum, aksiyon gerekmiyor
    }
  }

  // ═══════════════════════════════════════════════════════════════════════════
  //                       CODING (Kodlama) KURALLARI
  // ═══════════════════════════════════════════════════════════════════════════

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 23: OneStatementPerLine — Satırda tek statement
  //
  // DOĞRU:                        YANLIŞ:
  //   int x = 1;                    int x = 1; int y = 2;
  //   int y = 2;
  //
  // XML: <module name="OneStatementPerLine"/>
  // ─────────────────────────────────────────────────────────────────────────
  public void oneStatementExample() {
    int x = 1; //                  ← DOĞRU: tek statement
    int y = 2; //                  ← DOĞRU: ayrı satır
    System.out.println(x + y);
    // int a = 1; int b = 2;      // ← HATA: 2 statement aynı satırda
  }

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 24: EqualsHashCode — equals ve hashCode birlikte olmalı
  //
  // HashMap/HashSet doğru çalışması için her ikisi de override edilmeli.
  // Biri varsa diğeri de olmalı.
  //
  // YANLIŞ (sadece equals):         DOĞRU (ikisi birlikte):
  //   @Override                        @Override
  //   public boolean equals(...)       public boolean equals(...)
  //                                    @Override
  //                                    public int hashCode()
  //
  // XML: <module name="EqualsHashCode"/>
  // ─────────────────────────────────────────────────────────────────────────
  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (!(obj instanceof CheckstyleShowcase)) {
      return false;
    }
    CheckstyleShowcase other = (CheckstyleShowcase) obj;
    return Objects.equals(userName, other.userName);
  }

  @Override
  public int hashCode() { // ← DOĞRU: equals varsa hashCode da var
    return Objects.hash(userName);
  }

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 25: StringLiteralEquality — String'i == ile karşılaştırma
  //
  // DOĞRU: if (str.equals("hello"))
  // YANLIŞ: if (str == "hello")
  //
  // == referansları karşılaştırır (aynı nesne mi?).
  // .equals() değerleri karşılaştırır (aynı içerik mi?).
  //
  // XML: <module name="StringLiteralEquality"/>
  // ─────────────────────────────────────────────────────────────────────────
  public void stringEqualityExample() {
    String str = "hello";
    if (str.equals("hello")) { //   ← DOĞRU: .equals() kullanılmış
      System.out.println("eşit");
    }
    // if (str == "hello") {}       // ← HATA: == ile string karşılaştırma
  }

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 26: MissingSwitchDefault — switch'te default zorunlu
  //
  // Her switch-case bloğunda default branch olmalı.
  // Eksik case'lerin sessizce atlanmasını önler.
  //
  // XML: <module name="MissingSwitchDefault"/>
  // ─────────────────────────────────────────────────────────────────────────
  public void switchDefaultExample(int code) {
    switch (code) {
      case 1:
        System.out.println("bir");
        break;
      case 2:
        System.out.println("iki");
        break;
      default: //                   ← DOĞRU: default branch var
        System.out.println("bilinmeyen");
        break;
    }
    // switch (code) {              // ← HATA: default yok
    //   case 1: break;
    // }
  }

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 27: FallThrough — switch-case fall-through yasak
  //
  // Her case bloğu break, return veya throw ile bitmeli.
  // Fall-through: bir case'den diğerine düşmek → genelde bug.
  //
  // YANLIŞ:                          DOĞRU:
  //   case 1:                          case 1:
  //     doA();                           doA();
  //   case 2:    ← fall-through!         break;
  //     doB();                         case 2:
  //                                      doB();
  //                                      break;
  //
  // XML: <module name="FallThrough"/>
  // ─────────────────────────────────────────────────────────────────────────
  public void fallThroughExample(int level) {
    switch (level) {
      case 1:
        System.out.println("seviye 1");
        break; //                   ← DOĞRU: break var
      case 2:
        System.out.println("seviye 2");
        break; //                   ← DOĞRU: break var
      default:
        System.out.println("diğer");
        break;
    }
  }

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 28: MagicNumber — Sihirli sayı yasağı
  //
  // Kod içinde anlamsız sayılar kullanmak yasak.
  //   if (retries > 42) → 42 ne? → YANLIŞ
  //   if (retries > MAX_RETRIES) → anlaşılır → DOĞRU
  //
  // İzin verilen sayılar: -1, 0, 1, 2 (çok yaygın kullanım)
  // Annotation içindeki sayılar da izinli: @Column(length = 255)
  //
  // XML: <module name="MagicNumber">
  //        <property name="ignoreNumbers" value="-1, 0, 1, 2"/>
  //        <property name="ignoreAnnotation" value="true"/>
  //      </module>
  // ─────────────────────────────────────────────────────────────────────────
  private static final int MAX_RETRIES = 3; // ← DOĞRU: sabit tanımla

  public void magicNumberExample() {
    for (int i = 0; i < MAX_RETRIES; i++) { // ← DOĞRU: sabit kullanıldı
      System.out.println("Deneme " + i);
    }
    int offset = 0; //                ← DOĞRU: 0 izinli
    int step = 1; //                  ← DOĞRU: 1 izinli
    // int timeout = 3000;            // ← HATA: 3000 sihirli sayı!
    // double pi = 3.14159;           // ← HATA: sabit tanımla!
    System.out.println(offset + step);
  }

  // ═══════════════════════════════════════════════════════════════════════════
  //                       DESIGN (Tasarım) KURALLARI
  // ═══════════════════════════════════════════════════════════════════════════

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 29: HideUtilityClassConstructor — Utility class
  //
  // Sadece static metod içeren sınıflar (Math, Collections gibi)
  // new ile oluşturulamamalı → private constructor zorunlu.
  //
  // DOĞRU:                          YANLIŞ:
  //   final class MathUtils {         class MathUtils {
  //     private MathUtils() {}          static int add(int a, int b)
  //     static int add(...)           }
  //   }                               // ← new MathUtils() yapılabilir!
  //
  // XML: <module name="HideUtilityClassConstructor"/>
  //
  // NOT: Bu sınıf utility class değil (instance method'ları var),
  // dolayısıyla bu kural burada tetiklenmez.
  // ─────────────────────────────────────────────────────────────────────────

  // ─────────────────────────────────────────────────────────────────────────
  // KURAL 30: OneTopLevelClass — Dosyada tek top-level sınıf
  //
  // Her .java dosyasında sadece bir public top-level sınıf olmalı.
  // Dosya adı sınıf adıyla eşleşmeli: CheckstyleShowcase.java
  //
  // DOĞRU: Bu dosyada sadece CheckstyleShowcase sınıfı var.
  //
  // YANLIŞ:
  //   public class A { }
  //   class B { }             // ← HATA: ikinci top-level sınıf
  //
  // XML: <module name="OneTopLevelClass"/>
  // ─────────────────────────────────────────────────────────────────────────

  // ═══════════════════════════════════════════════════════════════════════════
  //                    KARŞILAŞTIRMA TABLOSU
  // ═══════════════════════════════════════════════════════════════════════════
  //
  // ┌────────────────────────────┬──────────────┬─────────────────────────┐
  // │ Kategori                   │ Kural sayısı │ Örnekler                │
  // ├────────────────────────────┼──────────────┼─────────────────────────┤
  // │ Naming (İsimlendirme)      │ 7            │ TypeName, MethodName    │
  // │ Import                     │ 3            │ AvoidStarImport         │
  // │ Size (Boyut)               │ 4            │ MethodLength, FileLength│
  // │ Whitespace (Boşluk)        │ 2            │ WhitespaceAround        │
  // │ Block (Blok)               │ 4            │ NeedBraces, EmptyBlock  │
  // │ Coding (Kodlama)           │ 5            │ MagicNumber, FallThrough│
  // │ Design (Tasarım)           │ 2            │ OneTopLevelClass        │
  // ├────────────────────────────┼──────────────┼─────────────────────────┤
  // │ GENEL KARŞILAŞTIRMA:                                               │
  // │ • Spotless   → Kodu düzeltir (format)                              │
  // │ • Checkstyle → Kural ihlalini raporlar (ama düzeltmez)             │
  // │ • SonarQube  → Bug, vulnerability, code smell analizi yapar        │
  // │ • PMD        → Copy-paste, complexity, dead code analizi           │
  // └────────────────────────────────────────────────────────────────────-┘
  //
  // Checkstyle 10.17.0'da toplam 200+ kural mevcuttur.
  // Bu dosyada en yaygın 30 tanesi gösterilmiştir.
  //
  // Tüm kurallar: https://checkstyle.org/checks.html
  // ═══════════════════════════════════════════════════════════════════════════
}

