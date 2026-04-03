package com.example.tooling;

import java.util.ArrayList;
import java.util.List;

/**
 * Prettier (Java Plugin) kurallarını gösteren örnek sınıf.
 *
 * <p>Spotless yapılandırması: prettier(['prettier': '3.0.3', 'prettier-plugin-java': '2.3.0'])
 * .config(['parser': 'java', 'tabWidth': 4, 'plugins': ['prettier-plugin-java']])
 *
 * <p>Prettier aslında bir frontend formatter'dır (JS/TS/CSS/HTML). Java desteği plugin ile gelir.
 * Multi-dil projelerde aynı araçla her şeyi formatlamak için tercih edilir.
 */
public class PrettierFormatShowcase {

  // ─────────────────────────────────────────────────────────────────────────────
  // 1) tabWidth AYARI — İstediğin indent boyutu
  //    Config: { "tabWidth": 2 } veya { "tabWidth": 4 }
  //    Google: sabit 2 | Prettier: config ile ayarlanır
  //    Her dil için aynı tabWidth geçerli olur.
  // ─────────────────────────────────────────────────────────────────────────────
  public void tabWidthExample() {
    // tabWidth: 2 → 2 boşluk indent
    // tabWidth: 4 → 4 boşluk indent
    // tabWidth: 8 → 8 boşluk indent
    if (true) {
      System.out.println("Indent boyutu tabWidth ile belirlenir");
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 2) printWidth AYARI — Satır uzunluğu
  //    Config: { "printWidth": 80 } (varsayılan)
  //    Google: sabit 100 | Palantir: 120 | Prettier: config ile ayarlanır
  //    Daha küçük değer = daha agresif satır kırma
  // ─────────────────────────────────────────────────────────────────────────────
  public void printWidthExample() {
    // printWidth: 80 (varsayılan) → daha sık kırar
    // printWidth: 100 → Google benzeri
    // printWidth: 120 → Palantir benzeri
    String line =
        "Prettier varsayılan olarak 80 karakter kullanır, bu diğer formatterlardan daha"
            + " kısadır.";
    System.out.println(line);
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 3) useTabs — Tab vs Boşluk
  //    Config: { "useTabs": false } (varsayılan: boşluk)
  //    true → Tab karakteri kullanır
  //    false → Boşluk karakteri kullanır (tabWidth kadar)
  // ─────────────────────────────────────────────────────────────────────────────
  public void useTabsExample() {
    // useTabs: false → boşluk (varsayılan)
    // useTabs: true  → tab karakteri
    // Google/Palantir'de bu seçenek yoktur (her zaman boşluk)
    for (int i = 0; i < 5; i++) {
      System.out.println("Tab veya boşluk: " + i);
    }
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 4) TRAILING COMMA — Son eleman sonrası virgül
  //    Config: { "trailingComma": "all" | "es5" | "none" }
  //    Java'da parametre listelerinde ve enum değerlerinde geçerli.
  //    "all"  → mümkün olan her yerde son virgül
  //    "none" → hiç son virgül yok
  // ─────────────────────────────────────────────────────────────────────────────
  public void trailingCommaExample() {
    // trailingComma: "all" → son elemandan sonra virgül eklenir
    // trailingComma: "none" → son elemandan sonra virgül yok

    // Enum'larda trailing comma:
    // enum Color { RED, GREEN, BLUE, }  ← trailing comma (all modunda)
    // enum Color { RED, GREEN, BLUE }   ← trailing comma yok (none modunda)
    System.out.println("Trailing comma ayarı Java'da enum ve çok satırlı listelerde etkili");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 5) MULTİ-DİL DESTEK — Aynı araçla JS/TS/CSS/Java
  //    Prettier'ın en büyük avantajı: tek araç, çok dil.
  //    Yapılandırma:
  //      spotless {
  //        java { prettier(...).config(['parser': 'java']) }
  //        format 'javascript', { prettier().config(['parser': 'babel']) }
  //        format 'css', { prettier().config(['parser': 'css']) }
  //        format 'html', { prettier().config(['parser': 'html']) }
  //      }
  // ─────────────────────────────────────────────────────────────────────────────
  public void multiLanguageNote() {
    // Java projelerinde genellikle Google/Palantir tercih edilir
    // Full-stack projelerde (Java + React/Angular) Prettier mantıklı olabilir
    // Çünkü frontend ekibi zaten Prettier kullanıyor
    System.out.println("Prettier: tek araç, çok dil");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 6) HTML/JSP EMBEDDED JAVA — İç içe dil formatlama
  //    Prettier HTML parser'ı ile JSP içindeki Java snippet'ları formatlanabilir.
  //    Spotless'ın "inception" özelliği ile:
  //      withinBlocks 'java-in-jsp', '<%', '%>', JavaExtension, {
  //        prettier(['prettier': '3.0.3', 'prettier-plugin-java': '2.3.0'])
  //      }
  // ─────────────────────────────────────────────────────────────────────────────
  public void embeddedJavaNote() {
    // JSP içindeki <% Java kodu %> bloklarını formatlar
    // Thymeleaf template'lerindeki inline Java
    // Markdown içindeki Java code block'ları
    System.out.println("İç içe dil desteği Prettier'ın güçlü yanı");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // 7) .prettierrc CONFIG DOSYASI — Proje bazlı ayarlar
  //    Prettier ayarları .prettierrc dosyasından okunabilir:
  //      prettier().configFile('.prettierrc')
  //    veya inline:
  //      prettier().config(['tabWidth': 4, 'printWidth': 100])
  //
  //    .prettierrc formatları: JSON, YAML, JS, TOML
  //    Örnek .prettierrc:
  //    {
  //      "printWidth": 100,
  //      "tabWidth": 4,
  //      "useTabs": false,
  //      "parser": "java",
  //      "plugins": ["prettier-plugin-java"]
  //    }
  //
  //    NOT: Spotless içinden kullanırken auto-discovery çalışmaz,
  //    configFile ile yolu açıkça belirtmek gerekir.
  // ─────────────────────────────────────────────────────────────────────────────
  public void configFileNote() {
    // .prettierrc → JSON formatında config
    // .prettierrc.yml → YAML formatında config
    // prettier.config.js → JavaScript formatında config
    // Spotless'ta configFile('.prettierrc') ile belirtilir
    System.out.println(".prettierrc dosyası ile proje bazlı ayarlar");
  }

  // ─────────────────────────────────────────────────────────────────────────────
  // ÖZET: PRETTIER vs DİĞERLERİ
  //
  //    | Özellik          | Google | Palantir | Eclipse | Prettier |
  //    |------------------|--------|----------|---------|----------|
  //    | Indent ayarı     | Hayır  | Kısıtlı | Evet    | Evet     |
  //    | Satır uzunluğu   | 100    | 120      | Config  | Config   |
  //    | Brace stili      | K&R    | K&R      | Config  | K&R      |
  //    | Multi-dil        | Hayır  | Hayır    | Hayır   | EVET     |
  //    | Config dosyası   | Yok    | Yok      | XML     | JSON     |
  //    | NodeJS gerekli   | Hayır  | Hayır    | Hayır   | EVET     |
  // ─────────────────────────────────────────────────────────────────────────────
  public void comparisonNote() {
    // Prettier Java desteği community plugin'dir, diğerlerine göre daha az olgun
    // Ama multi-dil projelerde tutarlılık sağlar
    List<String> pros = new ArrayList<>();
    pros.add("Tek araç çok dil");
    pros.add("Frontend ekibiyle aynı config");
    pros.add("Kolay ayarlama");

    List<String> cons = new ArrayList<>();
    cons.add("NodeJS gerektirir");
    cons.add("Java plugin community maintained");
    cons.add("Daha az Java-spesifik kural");

    System.out.println("Artılar: " + pros);
    System.out.println("Eksiler: " + cons);
  }
}

