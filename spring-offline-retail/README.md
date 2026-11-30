ЛР2. Spring Boot, магазины, товары и остатки.

Создать базу offline_retail_spring и выполнить database.sql. Пароль PostgreSQL указать в .runtime/local.properties: spring.datasource.password=...

Запуск из этой папки в PowerShell:
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
mvn package
java -jar target\spring-offline-retail-1.0-SNAPSHOT.jar

Открыть http://localhost:8081/ и попробовать добавить, изменить и удалить запись.
