# ЛР4 — JMS

Нужны JDK 21, Maven и PostgreSQL. `java -version` и `mvn -version` должны показывать Java 21. Отдельно устанавливать Artemis не нужно: он запускается вместе с приложением.

1. Создайте базу `offline_retail_spring` и выполните в ней `database.sql` через pgAdmin. Если база осталась после ЛР2/ЛР3, просто выполните скрипт повторно: он добавит таблицу `change_log`.
2. Создайте файл `.runtime/local.properties` в этой папке:

```properties
spring.datasource.password=пароль_postgres
spring.mail.username=адрес_отправителя@gmail.com
spring.mail.password=пароль_приложения_google
lab.mail.to=адрес_получателя@gmail.com
```

Для Gmail нужен пароль приложения Google, не обычный пароль аккаунта. Если пока нет почтовых данных, оставьте только строку PostgreSQL: журнал изменений будет работать, отправка писем — нет.

Запуск из папки `jms-offline-retail`:

```powershell
mvn package
java -jar target\jms-offline-retail-1.0-SNAPSHOT.jar
```

Откройте http://localhost:8083/ . Добавьте магазин и товар, создайте остаток 5, затем измените его на 2. Изменения должны появиться в `change_log` (посмотреть в pgAdmin). При настроенной почте придёт письмо о низком остатке. REST API находится по адресам `/api/stores`, `/api/items`, `/api/inventory`.
