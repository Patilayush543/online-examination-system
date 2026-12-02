@echo off
setlocal

cd /d "%~dp0"

if exist "%LOCALAPPDATA%\Programs\Microsoft\jdk-17\bin\java.exe" (
    set "JAVA_HOME=%LOCALAPPDATA%\Programs\Microsoft\jdk-17"
    set "PATH=%LOCALAPPDATA%\Programs\Microsoft\jdk-17\bin;%PATH%"
)

if exist "%LOCALAPPDATA%\Programs\Apache\Maven\apache-maven-3.9.9\bin\mvn.cmd" (
    set "PATH=%LOCALAPPDATA%\Programs\Apache\Maven\apache-maven-3.9.9\bin;%PATH%"
)

where java >nul 2>nul
if errorlevel 1 (
    echo Java 17 or newer is required. Install a JDK and add it to PATH.
    pause
    exit /b 1
)

for /f "tokens=3" %%V in ('java -XshowSettings:properties -version 2^>^&1 ^| findstr "java.specification.version"') do set "JAVA_VERSION=%%V"
if not defined JAVA_VERSION (
    echo Could not determine the Java version. Install Java 17 or newer.
    pause
    exit /b 1
)
set "JAVA_MAJOR=%JAVA_VERSION%"
if "%JAVA_VERSION:~0,2%"=="1." for /f "tokens=2 delims=." %%V in ("%JAVA_VERSION%") do set "JAVA_MAJOR=%%V"
if %JAVA_MAJOR% LSS 17 (
    echo Java 17 or newer is required. Detected Java %JAVA_VERSION%.
    pause
    exit /b 1
)

where mvn >nul 2>nul
if errorlevel 1 (
    echo Maven is required but was not found on PATH.
    echo Install Maven, or add its bin folder to PATH, then run this file again.
    pause
    exit /b 1
)

echo Starting Online Examination System...
echo The application console will stay open while the server is running.
start "Online Examination System" /D "%~dp0" cmd /k "mvn spring-boot:run"

echo Waiting for Spring Boot to start...
powershell -NoProfile -Command "Start-Sleep -Seconds 10"
start "" "http://localhost:8080"

endlocal
