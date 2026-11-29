# Практическая работа №3: REST

Продолжение приложения из ЛР2. Spring REST выбран потому, что бизнес-слой, JPA/Hibernate и конфигурация PostgreSQL уже работают в Spring Boot. JAX-RS решает ту же задачу как стандарт Jakarta EE, но для этого проекта потребовал бы сменить веб-стек или добавить отдельную интеграцию.

Приложение использует ту же базу `offline_retail_spring`, без изменений схемы. Изменения через REST видны и в приложении ЛР2. `database.sql` оставлен для запуска на другом компьютере.

## Запуск

В PowerShell из папки `rest-offline-retail`:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
mvn package
java -jar target\rest-offline-retail-1.0-SNAPSHOT.jar
```

Здесь локальный пароль PostgreSQL уже задан в игнорируемом `.runtime/local.properties`. На другом компьютере создайте базу `offline_retail_spring`, выполните `database.sql` и укажите пароль через `SPRING_DATASOURCE_PASSWORD` либо в этом локальном файле (`spring.datasource.password=...`).

Приложение работает на порту 8082. Страница ЛР2 доступна по адресу http://localhost:8082/ .

## API

Для магазинов, товаров и остатков доступны одинаковые операции:

| Действие | Адрес |
| --- | --- |
| Список и создание (`GET`, `POST`) | `/api/stores`, `/api/items`, `/api/inventory` |
| Просмотр, изменение, удаление (`GET`, `PUT`, `DELETE`) | `/api/stores/{id}`, `/api/items/{id}`, `/api/inventory/{id}` |

Для JSON укажите `Accept: application/json`, для XML — `Accept: application/xml`. При `POST` и `PUT` передайте тело с `Content-Type: application/json` или `application/xml`. Spring MVC читает оба формата через Jackson; ответы сериализуются по `Accept`, чтобы перед XML добавить ссылку на XSL. Для остатков нужны `storeId`, `itemId`, `quantity`, `unitPrice`. XML-тело остатка имеет корень `<InventoryForm>`.

Пример просмотра XML: `curl.exe -H "Accept: application/xml" http://localhost:8082/api/stores`. В начале XML-ответа есть ссылка на `/retail.xsl`: XSL показывает объекты и ссылки на списки и связанные сущности в браузере.
