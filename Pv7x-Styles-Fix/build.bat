@echo off
setlocal
where java >nul 2>nul
if errorlevel 1 (
  echo Java 21 wurde nicht gefunden. Bitte ein Java-21-JDK installieren.
  pause
  exit /b 1
)
call gradlew.bat build
if errorlevel 1 (
  echo Build fehlgeschlagen. Bitte die Fehlermeldung pruefen.
) else (
  echo Fertig! Die Mod liegt unter build\libs.
)
pause
