@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.
@REM ----------------------------------------------------------------------------
@REM Begin all REM://::sym::// sym::endphase::endphase
@echo off

@REM Set the current directory to the location of this script
set MVNW_VERBOSE=false
set "WRAPPER_JAR=%~dp0.mvn\wrapper\maven-wrapper.jar"
set "WRAPPER_PROPERTIES=%~dp0.mvn\wrapper\maven-wrapper.properties"
set "MAVEN_PROJECTBASEDIR=%~dp0"

@REM Download maven-wrapper.jar if it doesn't exist
if not exist "%WRAPPER_JAR%" (
    echo Downloading Maven Wrapper...
    powershell -Command "(New-Object Net.WebClient).DownloadFile('https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar', '%WRAPPER_JAR%')"
)

@REM Run Maven via wrapper
"%JAVA_HOME%\bin\java.exe" -jar "%WRAPPER_JAR%" %*
if not "%JAVA_HOME%"=="" goto javaHomeSet
where java >nul 2>nul
if %ERRORLEVEL% equ 0 (
    java -jar "%WRAPPER_JAR%" %*
) else (
    echo ERROR: JAVA_HOME is not set and java is not in PATH.
    exit /b 1
)
goto end

:javaHomeSet
"%JAVA_HOME%\bin\java.exe" -jar "%WRAPPER_JAR%" %*

:end
