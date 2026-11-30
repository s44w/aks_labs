ЛР4. JMS, Artemis, аудит изменений и письма при остатке 3 или меньше.

База общая с ЛР2 и ЛР3: offline_retail_spring. Выполнить database.sql. В .runtime/local.properties указать spring.datasource.password, spring.mail.username, spring.mail.password и lab.mail.to. Для Gmail нужен пароль приложения. Без него аудит работает, письма не отправляются.

Запуск из этой папки в PowerShell:
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
mvn package
java -jar target\jms-offline-retail-1.0-SNAPSHOT.jar

Открыть http://localhost:8083/ . Для проверки добавить остаток 5, изменить на 2 и посмотреть таблицу change_log в pgAdmin. При настроенной почте придёт письмо.
