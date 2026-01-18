@echo off
rem Maven Wrapper batch script (customized for local installation)
rem This script forwards to the local Maven installation found in the project.

set MAVEN_CMD=maven\apache-maven-3.9.12\bin\mvn.cmd

if exist "%MAVEN_CMD%" (
  call "%MAVEN_CMD%" %*
) else (
  echo Local Maven not found at %MAVEN_CMD%. 
  echo Please check the path or install Maven.
  exit /b 1
)
