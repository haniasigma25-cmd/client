BUDOWANIE BOSS CLIENT ONLINE (GitHub, bez Javy)

1. Zaloz darmowe konto na github.com i kliknij New repository (nazwa np. boss-client).
2. W repozytorium: Add file > Upload files. Przeciagnij CALA zawartosc tego folderu
   (src, build.gradle, settings.gradle, gradle.properties, folder .github).
   Jesli folder .github sie nie wgral: Add file > Create new file, jako nazwe wpisz
   .github/workflows/build.yml i wklej zawartosc pliku build_workflow.yml.
3. Kliknij Commit changes.
4. Wejdz w zakladke Actions - ruszy "Build Boss Client" (ok. 3-5 minut).
5. Gdy bedzie zielony znaczek, wejdz w ten przebieg i na dole w Artifacts pobierz
   "bossclient-jar" (ZIP). Rozpakuj - w srodku jest bossclient-1.0.0.jar.
6. Wrzuc ten .jar do BossClient/launcher/local_mods/ i odpal launcher.
