# ЛР2 — Spring Boot

Нужны JDK 21, Maven и PostgreSQL. `java -version` и `mvn -version` должны показывать Java 21.

1. Создайте базу `offline_retail_spring` и выполните в ней `database.sql` через pgAdmin.
2. Создайте файл `.runtime/local.properties` в этой папке:

```properties
spring.datasource.password=пароль_postgres
```

По умолчанию подключение идёт к PostgreSQL на `localhost:5432` под пользователем `postgres`. Если у вас другие адрес или логин, измените `src/main/resources/application.properties`.

Запуск из папки `spring-offline-retail`:

```powershell
mvn package
java -jar target\spring-offline-retail-1.0-SNAPSHOT.jar
```

Откройте http://localhost:8081/ . Для проверки добавьте, измените и удалите магазин, товар или остаток.
