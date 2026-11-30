ЛР1. Jakarta EE, GlassFish, PostgreSQL. Магазины, товары и остатки.

На этом компьютере база offline_retail и ресурс jdbc/OfflineRetailDS уже настроены. Таблицы лежат в database.sql.

Запуск из этой папки в PowerShell:
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
$gfHome = (Resolve-Path '.runtime\glassfish7').Path
$cliHome = (Resolve-Path '.runtime\asadmin-home').Path
$env:JAVA_TOOL_OPTIONS = "-Duser.home=`"$cliHome`""
& "$gfHome\bin\asadmin.bat" start-domain domain1

Открыть http://localhost:8080/offline-retail/ . Для пересборки: mvn package, затем развернуть target\offline-retail.war через http://localhost:4848/ (Applications -> Deploy).
