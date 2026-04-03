# a_hexagon

Bu proje SonarLint, SonarQube, Checkstyle ve Spotless denemeleri icin hazirlanmis kucuk bir Gradle Java ornegidir.

## Icerik

- `ToolingPlaygroundApp`: temiz bir baslangic sinifi.
- `LintIssueShowcase`: Checkstyle ve Spotless tarafinda kolayca uyari uretecek ornekler.
- `SonarIssueShowcase`: SonarLint ve SonarQube tarafinda code smell gorebileceginiz ornekler.

## Calistirma

Gradle kuruluysa:

```powershell
gradle clean build
gradle spotlessCheck
gradle checkstyleMain
gradle sonar -Dsonar.token=<TOKEN>
```

## VS Code Icin Spotless

`richardwillis.vscode-spotless-gradle` extension'i diagnostics ve formatting ozelliklerini varsayilan olarak kapali acar.
Bu repo icinde `.vscode/settings.json` ile Spotless diagnostics ve format-on-save etkinlestirildi.

IDE icinde beklenen davranis:

- `LintIssueShowcase` gibi bozuk formatli bir Java dosyasini actiginizda Problems panelinde Spotless tanilari gorunur.
- Kayit aninda `source.fixAll.spotlessGradle` calisir ve dosya otomatik duzeltilir.

Gerekirse bir kez su komutu calistirip Spotless entegrasyonunu dogrulayabilirsiniz:

```powershell
.\gradlew.bat spotlessDiagnose
```

Wrapper eklemek icin sisteminizde bir kere Gradle kurulu oldugunda su komutu calistirabilirsiniz:

```powershell
gradle wrapper --gradle-version 8.10.2
```

## SonarQube

Varsayilan olarak `SONAR_HOST_URL` tanimli degilse `http://localhost:9000` kullanilir.

Ornek:

```powershell
$env:SONAR_HOST_URL = 'http://localhost:9000'
gradle sonar -Dsonar.token=<TOKEN>
```

## Beklenen Sonuclar

- `spotlessCheck`: `LintIssueShowcase` uzerinde formatlama farklari bulur.
- `checkstyleMain`: star import, braces eksikligi ve line length gibi ihlaller bulur.
- `sonar`: generic exception catch ve duplicate literal gibi smell'leri raporlar.

Bu proje bilerek bazi kalite sorunlari icerir. Amac, araclardan sonuc uretebilmektir.