ЛР3. REST для магазинов, товаров и остатков.

База offline_retail_spring общая с ЛР2. Если базы нет, создать её и выполнить database.sql. Пароль PostgreSQL указать в .runtime/local.properties: spring.datasource.password=...

Запуск из этой папки в PowerShell:
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
mvn package
java -jar target\rest-offline-retail-1.0-SNAPSHOT.jar

Открыть http://localhost:8082/ . API: /api/stores, /api/items, /api/inventory. Работают GET, POST, PUT, DELETE; JSON и XML. Для проверки: http://localhost:8082/api/stores .
