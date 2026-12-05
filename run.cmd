@echo off
REM TP15 - GraphQL + Spring Boot (GraphiQL : http://localhost:8082/graphiql)
setlocal
cd /d "%~dp0"
mvn -q -B package -DskipTests
if errorlevel 1 exit /b 1
java -jar target\ms-banque-graphql.jar
endlocal
