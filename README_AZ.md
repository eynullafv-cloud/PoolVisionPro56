# PoolVision Pro 56 — ilkin Android layihəsi

Bu layihə Kotlin ilə hazırlanmış Android Studio başlanğıc layihəsidir.

## Hazır olanlar
- Qırmızı-qara əsas interfeys
- Kamera icazəsi və CameraX canlı önizləmə
- 8 Ball / 9 Ball məşq rejimi seçimi
- Zərbə analizi üçün başlanğıc bölməsi

## Hələ hazır olmayanlar
- Avtomatik top tanıma
- Topların dəqiq koordinatlarının çıxarılması
- Fiziki trayektoriya simulyasiyası
- APK build və cihaz sınağı

Bu tətbiq müstəqil məşq üçündür. 8 Ball Pool-un daxili işinə müdaxilə, gizli ESP, rəqibə qarşı avtomatik zərbə və oyun qaydalarını pozan funksiyalar nəzərdə tutulmur.

## APK necə yığılır
1. Android Studio quraşdır.
2. `PoolVisionPro56` qovluğunu aç.
3. Gradle sync tamamlanana qədər gözlə.
4. Build > Build Bundle(s) / APK(s) > Build APK(s) seç.
5. APK `app/build/outputs/apk/debug/` qovluğunda yaranacaq.

Tövsiyə: Android SDK 35 və JDK 17 istifadə et.
