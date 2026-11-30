# Лабораторная работа 4: JMS

Продолжение ЛР3. Магазины, товары и остатки доступны через прежнюю страницу и REST API. При добавлении, изменении и удалении сервис отправляет JSON-сообщение в тему Artemis `retail.changes`. Первый слушатель проверяет сообщение и записывает его в `change_log`. Второй слушатель проверяет то же сообщение и отправляет письмо, если остаток товара после добавления или изменения не больше 3 штук.

Сообщение содержит `eventId`, `operation` (`INSERT`, `UPDATE`, `DELETE`), `entityType`, `entityId`, `details`, `quantity`, `occurredAt`. Слушатели принимают только текстовое сообщение с этими полями и допустимыми значениями. Таблица аудита хранит тип операции, сущность, ее ID, значения и время изменения. `eventId` защищает от повторной записи одного события.

Artemis запускается внутри приложения. Тема и два слушателя настроены в Spring Boot, отдельный сервер устанавливать не нужно. Изменения через приложение ЛР2 или ЛР3 не публикуются в JMS: для демонстрации ЛР4 используйте порт 8083.

## Запуск

Нужны JDK 21, Maven и PostgreSQL. Используется общая с ЛР2 и ЛР3 база `offline_retail_spring`. Выполните `database.sql`: он добавит таблицу `change_log`, не удаляя прежние данные.

В `jms-offline-retail/.runtime/local.properties` укажите свои данные (папка исключена из Git):

```properties
spring.datasource.password=...
spring.mail.username=...@gmail.com
spring.mail.password=...
lab.mail.to=...@gmail.com
```

Для Gmail нужен включенный двухэтапный вход и пароль приложения Google. Обычный пароль от Gmail не подходит.
Без пароля приложение и журнал изменений работают, но уведомление о низком остатке не сможет отправиться.

В PowerShell из этой папки:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
mvn package
java -jar target\jms-offline-retail-1.0-SNAPSHOT.jar
```

Приложение: http://localhost:8083/ . REST API: `/api/stores`, `/api/items`, `/api/inventory` с методами `GET`, `POST`, `PUT`, `DELETE` (как в ЛР3). Для остатков передайте `storeId`, `itemId`, `quantity`, `unitPrice`.

## Проверка

Создайте магазин и товар через страницу или REST API. Добавьте остаток 5: должна появиться запись в `change_log`, письмо не отправится. Измените количество на 2: появится новая запись и придет письмо на `lab.mail.to`. Удалите остаток: появится запись `DELETE`. Проверить журнал в pgAdmin:

```sql
SELECT operation, entity_type, entity_id, details, occurred_at
FROM change_log ORDER BY id DESC;
```
