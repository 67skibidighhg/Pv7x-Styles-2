# Pv7x Styles (Fabric / Minecraft Java 1.21.11)

## Enthalten
- Eigenes Pv7x-Styles-Menü, geöffnet mit **Rechte Strg-Taste (Right Control)**
- Kategorien: Totems, Sounds, Partikel, Capes und Texturpakete
- Kachel-Auswahl, Suchfeld, Vorschau-Bereich und Aktivieren/Deaktivieren-Schaltfläche
- Texturpaket-Kategorie liest `.zip`-Dateien und Ordner aus `resourcepacks`
- **Explorer öffnen** öffnet den tatsächlichen Minecraft-Ordner `resourcepacks`

## Wichtiger Funktionsumfang-Hinweis
Diese erste Projektfassung ist ein funktionsfähiges Menü-Grundgerüst. Die Auswahl-Schaltflächen verwalten zunächst die Menüauswahl; sie erzeugen noch keine echten serverseitig sichtbaren Capes, Totem-Animationen oder Sound-Ersetzungen. Auch das Aktivieren eines gefundenen Resourcepacks erfolgt noch über Minecrafts Ressourcenpaket-Menü. Eigene Cosmetics benötigen passende Assets und je nach Funktion weitere Render-/Sound-Hooks.

## Bauen
Benötigt Java 21 sowie Internetzugriff zum erstmaligen Laden von Gradle und den Fabric-Abhängigkeiten.

Unter Windows im Projektordner `build.bat` doppelklicken. Das Skript lädt Gradle beim ersten Start automatisch herunter und baut die Mod. Alternativ im Terminal:
```bash
.\\gradlew.bat build
```
Die JAR liegt danach in `build/libs/`.

## Installieren
Die gebaute JAR nach `.minecraft/mods` kopieren. Fabric Loader und Fabric API für Minecraft 1.21.11 müssen installiert sein.
