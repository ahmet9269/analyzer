package com.example.tooling;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * CleanThat kurallarını gösteren örnek sınıf.
 *
 * <p>Spotless yapılandırması: cleanthat().sourceCompatibility('11').addMutator('SafeAndConsensual')
 *
 * <p>CleanThat bir FORMATTER değil, REFACTORING aracıdır. Kodu modernize eder: eski Java
 * kalıplarını yeni dil özelliklerine dönüştürür. Genellikle bir formatter'dan ÖNCE çalıştırılır.
 *
 * <p>Yapılandırma sırası: cleanthat() → googleJavaFormat()
 */
public class CleanthatShowcase {

  // ─────────────────────────────────────────────────────────────────────────────
  // 1) DIAMOND OPERATÖR
  //    new ArrayList<String>() → new ArrayList<>()
  //    Java 7+ özelliği. Gereksiz tip tekrarını kaldırır.
  //    Mutator: DiamondOperatorMutator
  // ─────────────────────────────────────────────────────────────────────────────
  public void diamondOperatorExample() {
    // ÖNCE (eski stil):
    // List<String> names = new ArrayList<String>();
    // Map<String, List<Integer>> data = new HashMap<String, List<Integer>>();

    // SONRA (CleanThat dönüştürür):
    List<String> names = new ArrayList<>();
    // Map<String, List<Integer>> data = new HashMap<>();

    names.add("örnek");
    System.out.println(names);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 2) LAMBDA DÖNÜŞÜMÜ
  //    Anonim sınıf → Lambda ifadesi
  //    Java 8+ özelliği. Tek metotlu interface'ler lambda'ya dönüşür.
  //    Mutator: LambdaExpressionMutator
  // ─────────────────────────────────────────────────────────────────────────────
  public void lambdaConversionExample() {
    List<String> names = Arrays.asList("ali", "veli", "ayşe");

    // ÖNCE (anonim sınıf):
    // Collections.sort(names, new Comparator<String>() {
    //     @Override
    //     public int compare(String a, String b) {
    //         return a.compareTo(b);
    //     }
    // });

    // SONRA (CleanThat dönüştürür):
    Collections.sort(names, (a, b) -> a.compareTo(b));

    System.out.println(names);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 3) METHOD REFERENCE
  //    Lambda → Method reference
  //    x -> x.toString() → Object::toString
  //    x -> System.out.println(x) → System.out::println
  //    Mutator: MethodReferencesMutator
  // ─────────────────────────────────────────────────────────────────────────────
  public void methodReferenceExample() {
    List<String> names = Arrays.asList("ali", "veli", "ayşe");

    // ÖNCE (lambda):
    // names.forEach(name -> System.out.println(name));
    // names.stream().map(name -> name.toUpperCase())

    // SONRA (CleanThat dönüştürür):
    names.forEach(System.out::println);
    List<String> upper = names.stream().map(String::toUpperCase).collect(Collectors.toList());

    System.out.println(upper);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 4) isEmpty() KULLANIMI
  //    .size() == 0 → .isEmpty()
  //    .size() > 0  → !.isEmpty()
  //    .size() != 0 → !.isEmpty()
  //    Mutator: UseCollectionIsEmpty
  // ─────────────────────────────────────────────────────────────────────────────
  public void isEmptyExample() {
    List<String> items = new ArrayList<>();

    // ÖNCE (eski stil):
    // if (items.size() == 0) { ... }
    // if (items.size() > 0) { ... }
    // if (items.size() != 0) { ... }

    // SONRA (CleanThat dönüştürür):
    if (items.isEmpty()) {
      System.out.println("Liste boş");
    }
    if (!items.isEmpty()) {
      System.out.println("Liste dolu");
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 5) STREAM API DÖNÜŞÜMÜ
  //    For-loop → Stream
  //    Basit for döngülerini stream API'ye dönüştürür.
  //    Mutator: StreamMutators
  // ─────────────────────────────────────────────────────────────────────────────
  public void streamConversionExample() {
    List<String> names = Arrays.asList("ali", "veli", "ayşe", "fatma");

    // ÖNCE (for-loop):
    // List<String> filtered = new ArrayList<>();
    // for (String name : names) {
    //     if (name.length() > 3) {
    //         filtered.add(name.toUpperCase());
    //     }
    // }

    // SONRA (CleanThat dönüştürebilir):
    List<String> filtered =
        names.stream()
            .filter(name -> name.length() > 3)
            .map(String::toUpperCase)
            .collect(Collectors.toList());

    System.out.println(filtered);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 6) var KULLANIMI (Java 10+)
  //    Açık tip → var (local variable type inference)
  //    sourceCompatibility('10') veya üstü gerektirir.
  //    Mutator: LocalVariableTypeInference
  // ─────────────────────────────────────────────────────────────────────────────
  public void varExample() {
    // ÖNCE (açık tip):
    // ArrayList<String> names = new ArrayList<>();
    // String message = "merhaba";
    // int count = 42;

    // SONRA (CleanThat dönüştürebilir, sourceCompatibility >= 10 ise):
    // var names = new ArrayList<String>();
    // var message = "merhaba";
    // var count = 42;

    // NOT: var kullanımı tartışmalıdır, bazı takımlar kapatır
    // excludeMutator('LocalVariableTypeInference') ile devre dışı bırakılabilir
    var names = new ArrayList<String>();
    var message = "merhaba";
    names.add(message);
    System.out.println(names);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 7) GEREKSİZ BOXING KALDIRMA
  //    Integer.valueOf(5) → 5
  //    Boolean.valueOf(true) → true
  //    new Integer(5) → 5 (deprecated constructor kaldırma)
  //    Mutator: UnnecessaryBoxing
  // ─────────────────────────────────────────────────────────────────────────────
  public void unnecessaryBoxingExample() {
    // ÖNCE:
    // Integer x = Integer.valueOf(5);
    // Boolean flag = Boolean.valueOf(true);
    // Double pi = new Double(3.14); // deprecated

    // SONRA (CleanThat dönüştürür):
    Integer x = 5; // autoboxing yeterli
    Boolean flag = true;
    Double pi = 3.14;

    System.out.println(x + " " + flag + " " + pi);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 8) STRING BİRLEŞTİRME İYİLEŞTİRME
  //    "" + x → String.valueOf(x)
  //    "a" + "b" → "ab" (derleme zamanı birleştirme)
  //    Mutator: StringConcatMutator
  // ─────────────────────────────────────────────────────────────────────────────
  public void stringConcatExample() {
    int number = 42;

    // ÖNCE:
    // String text = "" + number;

    // SONRA (CleanThat dönüştürebilir):
    String text = String.valueOf(number);

    System.out.println(text);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 9) MUTATOR SEÇİMİ — SafeAndConsensual / Draft profilleri
  //    Yapılandırma:
  //      cleanthat()
  //        .addMutator('SafeAndConsensual')   // güvenli, çoğunluğun kabul ettiği
  //        .addMutator('Draft')               // deneysel, daha agresif
  //        .excludeMutator('UseCollectionIsEmpty')  // tek kural çıkar
  //        .includeDraft(false)               // draft kuralları dahil etme
  //
  //    SafeAndConsensual içeriği:
  //      - DiamondOperatorMutator
  //      - LambdaExpressionMutator
  //      - MethodReferencesMutator
  //      - UseCollectionIsEmpty
  //      - UnnecessaryBoxing
  //      - ve daha fazlası...
  // ─────────────────────────────────────────────────────────────────────────────
  public void mutatorSelectionNote() {
    // SafeAndConsensual → güvenli dönüşümler, kodu bozmaz
    // Draft → daha agresif, test ile doğrulanmalı
    // Custom → addMutator('your.custom.Mutator') ile özel kural
    System.out.println("Mutator profili: SafeAndConsensual (güvenli varsayılan)");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 10) KAYNAK UYUMLULUK — Java 7-17+ arası hedef seçimi
  //     Yapılandırma: cleanthat().sourceCompatibility('11')
  //     Hedef Java versiyonuna göre hangi dönüşümlerin yapılacağı belirlenir:
  //       Java 7  → Diamond operatör
  //       Java 8  → Lambda, method reference, stream
  //       Java 9  → List.of(), Map.of()
  //       Java 10 → var (local variable type inference)
  //       Java 11 → var in lambda parameters
  //       Java 14 → switch expressions
  //       Java 16 → pattern matching instanceof
  //       Java 17 → sealed classes
  // ─────────────────────────────────────────────────────────────────────────────
  public void sourceCompatibilityExample() {
    // sourceCompatibility('8') → sadece Java 8 ve altı dönüşümler
    // sourceCompatibility('11') → Java 11'e kadar olan dönüşümler
    // sourceCompatibility('17') → Java 17'ye kadar tüm dönüşümler

    // Java 9+ örneği: List.of()
    // ÖNCE: Collections.unmodifiableList(Arrays.asList("a", "b", "c"))
    // SONRA: List.of("a", "b", "c")

    // Java 16+ örneği: pattern matching instanceof
    // ÖNCE: if (obj instanceof String) { String s = (String) obj; ... }
    // SONRA: if (obj instanceof String s) { ... }

    List<String> immutable = List.of("a", "b", "c");
    System.out.println("sourceCompatibility Java versiyonuna göre dönüşüm: " + immutable);
  }
}

