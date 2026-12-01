@echo off
setlocal
set "DEOBF_HOME=%~dp0"
if "%DEOBF_HOME:~-1%"=="\" set "DEOBF_HOME=%DEOBF_HOME:~0,-1%"
set "DEOBF_JAVA=java"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "DEOBF_JAVA=%JAVA_HOME%\bin\java.exe"
"%DEOBF_JAVA%" -version >nul 2>nul
if errorlevel 1 (
  echo Java was not found. Install JDK 17 or newer and put it on PATH or set JAVA_HOME.
  exit /b 1
)
"%DEOBF_JAVA%" %DEOBF_JAVA_OPTS% "-Ddeobf.home=%DEOBF_HOME%" "%DEOBF_HOME%\Launcher.java" %*
exit /b %errorlevel%
