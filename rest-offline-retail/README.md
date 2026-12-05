# ЛР3 — REST

JAX-RS — стандарт Jakarta EE, удобный для приложения на GlassFish. Здесь выбран Spring REST: ЛР2 уже использует Spring MVC и JPA, поэтому REST добавляется без смены платформы.

Нужны JDK 21, Maven и PostgreSQL. `java -version` и `mvn -version` должны показывать Java 21.

1. Создайте базу `offline_retail_spring` и выполните в ней `database.sql` через pgAdmin. Если база уже создана для ЛР2, используйте её.
2. Создайте файл `.runtime/local.properties` в этой папке:

```properties
spring.datasource.password=пароль_postgres
```

По умолчанию подключение идёт к PostgreSQL на `localhost:5432` под пользователем `postgres`. Если у вас другие адрес или логин, измените `src/main/resources/application.properties`.

Запуск из папки `rest-offline-retail`:

```powershell
mvn package
java -jar target\rest-offline-retail-1.0-SNAPSHOT.jar
```

Страница: http://localhost:8082/ . REST: `/api/stores`, `/api/items`, `/api/inventory`. Для списков используйте GET, для создания POST, для изменения PUT и для удаления DELETE с адресом вида `/api/stores/1`. Поддерживаются JSON и XML (`Accept: application/xml`). Для быстрой проверки откройте http://localhost:8082/api/stores .
