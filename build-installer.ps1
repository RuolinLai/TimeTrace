# Builds output\TimeTrace-Setup-<version>.exe, a Windows installer for TimeTrace.
# Needs: JDK 17+ (for jpackage), Maven, and WiX Toolset v3 (for the installer).
# Run from the project root:  powershell -ExecutionPolicy Bypass -File .\build-installer.ps1

$ErrorActionPreference = "Stop"
$Version = "1.0.0"

$env:JAVA_HOME = "C:\Program Files\Java\jdk-25.0.2"
$Mvn = "$env:USERPROFILE\.vscode\extensions\oracle.oracle-java-27.0.1\nbcode\java\maven\bin\mvn.cmd"
$env:PATH = "C:\Program Files (x86)\WiX Toolset v3.14\bin;$env:PATH"

# 1. Build the all-in-one jar
& $Mvn -q clean package
if ($LASTEXITCODE -ne 0) { throw "Maven build failed" }

# 2. Stage only that jar for jpackage
$Input = "target\jpackage-input"
if (Test-Path $Input) { Remove-Item -Recurse -Force $Input }
New-Item -ItemType Directory -Force $Input | Out-Null
Copy-Item "target\TimeTrace-1.0-SNAPSHOT.jar" "$Input\TimeTrace.jar"
New-Item -ItemType Directory -Force "output" | Out-Null

# 3. Make the installer. Keep the upgrade UUID the same forever, so a newer
#    installer replaces the old install instead of adding a second copy.
#    Raise $Version for each new release.
& "$env:JAVA_HOME\bin\jpackage.exe" `
    --type exe `
    --input $Input `
    --main-jar TimeTrace.jar `
    --name TimeTrace `
    --app-version $Version `
    --icon icon.ico `
    --dest output `
    --java-options "--enable-native-access=ALL-UNNAMED" `
    --win-per-user-install `
    --win-dir-chooser `
    --win-shortcut `
    --win-menu `
    --win-upgrade-uuid "6b1f3c2e-8d4a-4f7b-9e21-5a0c7d3e9b14"
if ($LASTEXITCODE -ne 0) { throw "jpackage failed" }

$Setup = "output\TimeTrace-Setup-$Version.exe"
if (Test-Path $Setup) { Remove-Item -Force $Setup }
Rename-Item "output\TimeTrace-$Version.exe" "TimeTrace-Setup-$Version.exe"
Write-Host "Installer ready: $Setup"
