@echo off
setlocal
set "GRADLE_VERSION=8.14.3"
set "GRADLE_HOME=%USERPROFILE%\.gradle\pv7x-gradle-%GRADLE_VERSION%"
set "GRADLE_EXE=%GRADLE_HOME%\bin\gradle.bat"
if not exist "%GRADLE_EXE%" (
  echo Lade Gradle %GRADLE_VERSION% herunter. Das passiert nur beim ersten Start.
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ErrorActionPreference='Stop'; $zip=Join-Path $env:TEMP 'pv7x-gradle.zip'; Invoke-WebRequest 'https://services.gradle.org/distributions/gradle-%GRADLE_VERSION%-bin.zip' -OutFile $zip; $dest=Join-Path $env:USERPROFILE '.gradle\pv7x-bootstrap'; New-Item -ItemType Directory -Force -Path $dest | Out-Null; Expand-Archive -Force $zip $dest; New-Item -ItemType Directory -Force -Path (Split-Path '%GRADLE_HOME%') | Out-Null; Move-Item -Force (Join-Path $dest 'gradle-%GRADLE_VERSION%') '%GRADLE_HOME%'; Remove-Item $zip -Force"
  if errorlevel 1 (
    echo Gradle konnte nicht geladen werden. Pruefe deine Internetverbindung.
    pause
    exit /b 1
  )
)
call "%GRADLE_EXE%" %*
exit /b %errorlevel%
