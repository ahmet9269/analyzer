package com.example.tooling;

import java.util.List;
import java.util.logging.Logger;

/**
 * SonarLint / SonarQube — CODE SMELL kurallarını gösteren örnek sınıf.
 *
 * <p>Her bölüm bir kuralı açıklar; SORUNLU örnekler yorum satırında,
 * DÜZELTILMIŞ örnekler doğrudan çalışan kod olarak gösterilir.
 *
 * <p>Code smell'ler derleme hatası oluşturmaz; kalite borcunu artırır ve
 * SonarQube Quality Gate puanını düşürür.
 */
public class SonarCodeSmellShowcase {

  private static final Logger LOGGER =
      Logger.getLogger(SonarCodeSmellShowcase.class.getName());

  // ═══════════════════════════════════════════════════════════════════════
  //              CODE SMELL KURALLARI (Maintainability)
  // ═══════════════════════════════════════════════════════════════════════

  // ─────────────────────────────────────────────────────────────────────
  // KURAL S106: System.out / System.err kullanılmamalı
  //
  // Üretim kodunda konsol çıktısı yerine loglama kütüphanesi
  // (java.util.logging, SLF4J, Log4j2) kullanılmalıdır.
  // System.out log seviyesi, konfigürasyon ve filtreleme desteklemez;
  // konsol çıktısı çoğu uygulama sunucusunda kaybolur.
  //
  // SORUNLU:
  //   System.out.println("İşlem başladı"); // ← S106
  //   System.err.println("Hata oluştu");   // ← S106
  //
  // DÜZELTILMIŞ: java.util.logging.Logger kullanıldı.
  // ─────────────────────────────────────────────────────────────────────
  public void startProcessing() {
    // System.out.println("İşlem başladı"); // ← S106: SORUNLU
    LOGGER.info("İşlem başladı"); // ← DOĞRU: loglama kütüphanesi
  }

  // ─────────────────────────────────────────────────────────────────────
  // KURAL S1192: String sabiti 3+ kez tekrarlanıyor (duplicate literal)
  //
  // Aynı string üç veya daha fazla yerde geçiyorsa bir sabit (constant)
  // tanımlanmalıdır. Tekrar, bakım yükünü artırır; yazım hataları
  // birden fazla yerde sessizce var olmaya devam edebilir.
  //
  // SORUNLU:
  //   LOGGER.info("Order status: pending");
  //   if (status.equals("pending")) { ... }
  //   map.put("pending", value);       // ← S1192: "pending" 3 kez
  //
  // DÜZELTILMIŞ: tek kaynağa bağlı sabit tanımlandı.
  // ─────────────────────────────────────────────────────────────────────
  private static final String STATUS_PENDING = "pending"; // ← DOĞRU

  public boolean isPending(String status) {
    return STATUS_PENDING.equals(status); // ← DOĞRU: sabit kullanıldı
  }

  // ─────────────────────────────────────────────────────────────────────
  // KURAL S112: Genel (generic) exception fırlatılmamalı
  //
  // throw new Exception(...) veya throw new RuntimeException(...) yerine
  // amaca özgü exception sınıfı kullanılmalıdır; böylece çağıran taraf
  // doğru exception türünü yakalayabilir ve farklı davranış sergileyebilir.
  //
  // SORUNLU:
  //   throw new Exception("Veri bulunamadı");        // ← S112
  //   throw new RuntimeException("Geçersiz durum");  // ← S112
  //
  // DÜZELTILMIŞ: amaca özgü exception türü kullanıldı.
  // ─────────────────────────────────────────────────────────────────────
  public String findById(int id) {
    if (id <= 0) {
      throw new IllegalArgumentException("ID 0'dan büyük olmalı: " + id);
      // ← DOĞRU: özgün exception türü
    }
    return "item-" + id;
  }

  // ─────────────────────────────────────────────────────────────────────
  // KURAL S1172: Kullanılmayan metod parametresi
  //
  // Metod imzasında yer alan ancak gövdede hiç kullanılmayan parametre
  // eksik implementasyon veya yanlış API tasarımı belirtisidir.
  //
  // SORUNLU:
  //   public String greet(String name, String locale) {
  //     return "Hello"; // ← S1172: locale hiç kullanılmıyor
  //   }
  //
  // DÜZELTILMIŞ: kullanılmayan parametre kaldırıldı.
  // ─────────────────────────────────────────────────────────────────────
  public String greet(String name) {
    return "Merhaba, " + name; // ← DOĞRU: her parametre kullanılıyor
  }

  // ─────────────────────────────────────────────────────────────────────
  // KURAL S1481: Kullanılmayan yerel değişken
  //
  // Bir değer hesaplanıp yerel değişkene atanmış fakat sonradan hiç
  // okunmamışsa hem hafıza hem işlem anlamsız harcanır.
  //
  // SORUNLU:
  //   int unused = heavyCompute(); // ← S1481: hiç okunmuyor
  //   return "done";
  //
  // DÜZELTILMIŞ: hesaplanan değer kullanılıyor.
  // ─────────────────────────────────────────────────────────────────────
  public int computeSum(int a, int b) {
    int result = a + b; // ← DOĞRU: değişken kullanılıyor
    return result;
    // int dead = a * b; // ← S1481: SORUNLU — hiç kullanılmıyor
  }

  // ─────────────────────────────────────────────────────────────────────
  // KURAL S1854: Ölü atama (dead store)
  //
  // Değişkene değer atandıktan hemen sonra farklı bir değer atanırsa
  // ilk atama hiçbir zaman okunmaz; bu durum genellikle mantık hatasına
  // işaret eder veya gereksiz hesaplamaya yol açar.
  //
  // SORUNLU:
  //   int x = 10;  // ← S1854: okunmadan üzerine yazılıyor
  //   x = 20;
  //   return x;
  //
  // DÜZELTILMIŞ: tek, anlamlı atama.
  // ─────────────────────────────────────────────────────────────────────
  public int deadStoreFixed() {
    int x = 20; // ← DOĞRU: tek atama, hemen okunuyor
    // int x = 10; x = 20; // ← S1854: ilk atama ölü
    return x;
  }

  // ─────────────────────────────────────────────────────────────────────
  // KURAL S3776: Bilişsel Karmaşıklık (Cognitive Complexity) yüksek
  //
  // SonarQube varsayılan eşiği 15'tir. İç içe if/for/while/try blokları
  // her derinlik düzeyi için ek puan ekler. Eşik aşılınca metod küçük
  // yardımcı metodlara bölünmelidir.
  //
  // SORUNLU (sözde kod — yüksek karmaşıklık):
  //   if (a) {            // +1
  //     for (...) {       // +2  (iç içe)
  //       if (b) {        // +3
  //         while (...) { // +4
  //         }
  //       }
  //     }
  //   }                   // toplam: ≥10 sadece bu bloktan
  //
  // DÜZELTILMIŞ: guard clause'larla düzleştirilmiş yapı.
  // ─────────────────────────────────────────────────────────────────────
  public String categorize(int score) {
    if (score >= 90) {
      return "excellent"; // ← guard clause, iç içe blok yok
    }
    if (score >= 70) {
      return "good";
    }
    if (score >= 50) {
      return "average";
    }
    return "failing"; // ← DOĞRU: karmaşıklık düşük, okunabilirlik yüksek
  }

  // ─────────────────────────────────────────────────────────────────────
  // KURAL S2301: Boolean parametreli metod tasarım sorunu
  //
  // Metod yalnızca bir boolean parametresine göre iki tamamen farklı iş
  // yapıyorsa iki ayrı metoda bölünmelidir. Çağrı yerinde niyeti gizler
  // ve tek sorumluluk ilkesini (SRP) ihlal eder.
  //
  // SORUNLU:
  //   public void export(boolean isPdf) {
  //     if (isPdf) exportPdf();
  //     else       exportHtml(); // ← S2301: boolean'la dal ayrımı
  //   }
  //   // Çağrı: export(true) ← isPdf mi? ne kastedildi bilinmiyor
  //
  // DÜZELTILMIŞ: iki ayrı, adı açıklayan metod.
  // ─────────────────────────────────────────────────────────────────────
  public void exportAsPdf(List<String> data) {
    LOGGER.info("PDF dışa aktarımı: " + data.size() + " satır");
    // ← DOĞRU: tek sorumluluk, açık isim
  }

  public void exportAsHtml(List<String> data) {
    LOGGER.info("HTML dışa aktarımı: " + data.size() + " satır");
    // ← DOĞRU: ayrı metod, boolean parametre yok
  }

  // ─────────────────────────────────────────────────────────────────────
  // KURAL S1130: Gereksiz throws bildirimi (unchecked exception)
  //
  // RuntimeException türevleri (unchecked) throws listesinde bildirilmek
  // zorunda değildir; zorunlu olmayan bildirim kodu kirleten ve yanıltıcı
  // bir API sözleşmesi oluşturur.
  //
  // SORUNLU:
  //   public void run() throws NullPointerException { // ← S1130
  //     ...
  //   }
  //
  // DÜZELTILMIŞ: unchecked exception throws bildiriminden kaldırıldı.
  // ─────────────────────────────────────────────────────────────────────
  public void processItem(String item) {
    // SORUNLU imza örneği (yorum halinde — gösterim amaçlı):
    // public void processItem(String item) throws IllegalStateException
    // ← IllegalStateException unchecked → throws bildirimi gereksiz (S1130)

    if (item == null) {
      throw new IllegalStateException("item null olamaz");
      // ← DOĞRU: throws bildirimi olmadan fırlatılıyor
    }
    LOGGER.info("İşleniyor: " + item);
  }

  // ─────────────────────────────────────────────────────────────────────
  // KURAL S1135: TODO/FIXME yorumları teknik borç olarak izlenir
  //
  // SonarQube, TODO ve FIXME yorumlarını maintainability issue olarak
  // raporlar ve kalite geçidi (Quality Gate) puanını düşürür.
  // Her TODO ya gerçek bir ticket'a dönüştürülmeli ya da hemen
  // uygulanmalıdır.
  //
  // SORUNLU:
  //   // TODO: validasyonu ekle         ← S1135: teknik borç
  //   // FIXME: off-by-one hatası var   ← S1135
  //
  // DÜZELTILMIŞ: TODO kaldırılmış, validasyon gerçekten eklenmiş.
  // ─────────────────────────────────────────────────────────────────────
  public boolean validateAge(int age) {
    // TODO: maksimum yaşı konfigürasyondan oku  // ← S1135: SORUNLU
    int maxAge = 150;
    return age >= 0 && age <= maxAge; // ← DOĞRU: validasyon uygulandı
  }

  // ─────────────────────────────────────────────────────────────────────
  // KURAL S125: Yorum satırına alınmış kod (commented-out code)
  //
  // Yorum hâline getirilmiş kod blokları gereksiz bilgi kirliliği
  // yaratır; versiyon kontrol sistemi (Git) zaten geçmiş kodu saklar.
  // SonarQube bu blokları maintainability issue olarak raporlar.
  //
  // SORUNLU:
  //   // String oldPath = "/api/v1/users";
  //   // List<User> list = userService.findAll();
  //   // for (User u : list) { process(u); }
  //   return compute(input); // ← S125: üstündeki blok silinmeli
  //
  // DÜZELTILMIŞ: eski kod git geçmişine bırakıldı, dosyadan silindi.
  // ─────────────────────────────────────────────────────────────────────
  public int compute(int input) {
    return input * 2; // ← DOĞRU: temiz kod, yorum hâlindeki blok yok
  }

  // ═══════════════════════════════════════════════════════════════════════
  //                    KARŞILAŞTIRMA TABLOSU
  // ═══════════════════════════════════════════════════════════════════════
  //
  // ┌─────────────────────┬────────────────┬────────────────────────────────┐
  // │ Kural ID            │ Alt Başlık     │ Özet                           │
  // ├─────────────────────┼────────────────┼────────────────────────────────┤
  // │ S106                │ Code Smell     │ System.out yerine logger       │
  // │ S1192               │ Code Smell     │ Tekrarlı string literal        │
  // │ S112                │ Code Smell     │ Generic exception fırlatma     │
  // │ S1172               │ Code Smell     │ Kullanılmayan parametre        │
  // │ S1481               │ Code Smell     │ Kullanılmayan yerel değişken   │
  // │ S1854               │ Code Smell     │ Ölü atama (dead store)         │
  // │ S3776               │ Code Smell     │ Cognitive Complexity yüksek    │
  // │ S2301               │ Code Smell     │ Boolean parametreli metod      │
  // │ S1130               │ Code Smell     │ Gereksiz throws bildirimi      │
  // │ S1135               │ Code Smell     │ TODO/FIXME teknik borç         │
  // │ S125                │ Code Smell     │ Yorum hâlindeki kod bloğu      │
  // ├─────────────────────┴────────────────┴────────────────────────────────┤
  // │ GENEL KARŞILAŞTIRMA:                                                  │
  // │ • BUG        → çalışma zamanında hata; bkz. SonarBugAndVuln...       │
  // │ • VULN       → güvenlik açığı; bkz. SonarBugAndVuln...               │
  // │ • CODE SMELL → kalite borcu; derleme başarılı ama bakım zorlaşır     │
  // │                                                                        │
  // │ SonarQube Quality Gate (varsayılan):                                  │
  // │   Yeni kod: 0 bug, 0 vuln, ≤%3 code smell, ≥%80 coverage            │
  // └────────────────────────────────────────────────────────────────────-─┘
  //
  // Tüm Java kuralları: https://rules.sonarsource.com/java/
  // ═══════════════════════════════════════════════════════════════════════
}
