# Miqat Metrics

Android telefonlar ve Wear OS akıllı saatler için geliştirilen **tamamen ücretsiz, reklamsız ve gizlilik odaklı** uygulama.

## İlkeler

- **%100 Ücretsiz ve Reklamsız:** Reklam SDK'sı, üçüncü taraf izleyici (tracker) veya gizli ücret içermez.
- **Bağımsız Wear OS Uygulaması:** Saat uygulaması telefondan bağımsız olarak çalışabilir (`standalone = true`).
- **İsteğe Bağlı Telefon–Saat Eşzamanlama:** İleride telefon üzerinden kurulan alarmların saatte de gösterilmesi gibi isteğe bağlı senkronizasyon özellikleri için ortak veri katmanı hazırdır.
- **Geniş Cihaz Desteği:** Telefon tarafında Android 8.0+ (`minSdk = 26`), saat tarafında Wear OS 3+ (`minSdk = 30`).

## Proje Yapısı

```text
MiqatMetrics/
├── mobile/   # Android telefon uygulaması (Jetpack Compose Material 3, minSdk 26)
├── wear/     # Bağımsız Wear OS uygulaması (Wear Compose Material 3, Tiles, Complications, minSdk 30)
└── shared/   # Telefon ve saat arasında paylaşılan modeller ve Data Layer sabitleri (minSdk 26)
```

## Gereksinimler

- Android Studio (güncel sürüm)
- Android SDK `compileSdk = 37`
- JDK 25 (Gradle daemon toolchain)

## Derleme ve Test

```bash
# Tüm modüller için unit testler
./gradlew testDebugUnitTest

# Telefon ve saat debug APK derlemeleri
./gradlew :mobile:assembleDebug :wear:assembleDebug
```

## Lisans

Bu proje [GNU Genel Kamu Lisansı v3.0 (GPL-3.0)](LICENSE) altında açık kaynak olarak sunulmaktadır. Türetilmiş çalışmaların da aynı özgür lisans altında açık kaynak kalması zorunludur.
