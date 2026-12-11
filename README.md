# Russian Quest — Rusça Kvest

Turkmen dilindäki interfeýs bilen rus diliniň alty padežini öwretmäge gönükdirilen offline Android RPG okuw oýny.

## Häzirki taslamanyň mümkinçilikleri

- Kotlin we Jetpack Compose esasynda native Android programma.
- Imenitelniý, roditelniý, datelniý, vinitelniý, tvoritelniý we predložnyý padež bölümleri.
- Padež düşündirişleri, mysallar we boss synaglary.
- Oýun kartasy, XP, dereje, teňňe, inventar we üstünlikler.
- Rusça–türkmençe başlangyç sözlük.
- Room arkaly enjamda ýerli maglumat saklamak.
- Esasy okuw we oýun bölümleri internet birikmesini talap etmeýär.

> Bellik: häzirki repository başlangyç işleýän wersiýadyr. Sözlük we okuw mazmuny heniz giňeldilmeli; ähli öňde goýlan 3000 söz / 1000 mysal maksadyna ýetildi diýlip hasap edilmeýär.

## GitHub Actions arkaly APK almak

1. Repository-de Actions bölümine gir.
2. Build Android APK workflow-y saýla.
3. Run workflow düwmesine bas ýa-da main branch-a täze commit iber.
4. Workflow üstünlikli tamamlanandan soň onuň sahypasyny aç.
5. Artifacts bölüminden RussianQuest-debug-apk faýlyny ýükläp al.
6. ZIP arhiwiniň içindäki RussianQuest-debug.apk faýlyny Android telefona geçirip gurna.

## GitHub Release

v1.0.0 ýaly Git tag döredilende Publish Android APK Release workflow-y işe başlaýar. Testler we APK ýygnalyşy üstünlikli geçse, APK GitHub Release-e goşulýar.

Bu release häzirki wagtda debug goly bilen ýygnalýar. Google Play üçin aýratyn release keystore we gizlin açarlar bilen gol çekilen önümçilik build-i gerek.

## Build

Ýerli kompýuterde gradlew testDebugUnitTest we gradlew assembleDebug buýruklaryny ulanyp bolýar.

APK ýoly: app/build/outputs/apk/debug/app-debug.apk.
