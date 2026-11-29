# Практическая работа №2: Spring

Отдельное приложение для офлайн-магазинов. Модель и `database.sql` повторяют первую лабораторную. Сущности `Store`, `Item`, `InventoryEntry` отображаются на таблицы PostgreSQL через Hibernate. `RetailService` — Spring Bean для чтения и изменения данных. `RetailController` и `index.html` — Spring MVC и представление.

## Запуск на этом компьютере

Нужны PostgreSQL и JDK 21. База `offline_retail_spring` уже создана и заполнена, локальный пароль хранится только в игнорируемом файле `.runtime/local.properties`.

Из папки `spring-offline-retail` в PowerShell:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
mvn package
java -jar target\spring-offline-retail-1.0-SNAPSHOT.jar
```

Откройте http://localhost:8081/ . Приложение использует порт 8081, чтобы не мешать GlassFish из первой работы.

## Настройка на другом компьютере

Создайте базу `offline_retail_spring`, выполните в ней `database.sql`. Укажите PostgreSQL-пароль в переменной окружения `SPRING_DATASOURCE_PASSWORD` или в локальном файле `.runtime/local.properties` (строка `spring.datasource.password=...`). При необходимости измените адрес базы в `src/main/resources/application.properties`.
