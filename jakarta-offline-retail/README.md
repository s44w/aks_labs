# Практическая работа №1: Jakarta EE

Простое приложение для офлайн-магазинов: магазины, товары и остатки с ценой в каждом магазине.

## Слои приложения

- `model` — Java Beans и JPA-сущности `Store`, `Item`, `InventoryEntry`.
- `service` — сессионные EJB с операциями добавления, просмотра, изменения и удаления.
- `web` — одна JSF-страница для работы с магазинами, товарами и остатками.
- `database.sql` — таблицы и несколько начальных записей для PostgreSQL.

## Что нужно

- JDK 21 (на этом компьютере он находится в `C:\Program Files\Java\jdk-21`).
- PostgreSQL.
- Eclipse GlassFish 7.1.1 с поддержкой Jakarta EE 10 (распакован в `.runtime\glassfish7`).
- PostgreSQL JDBC driver 42.7.15 (уже лежит в каталоге домена GlassFish).

GlassFish взят с официальной страницы проекта. Папка `.runtime` локальная и не попадает в Git.

## Быстрый запуск на этом компьютере

База `offline_retail`, пул `OfflineRetailPool`, ресурс `jdbc/OfflineRetailDS` и приложение уже настроены. Из папки проекта в PowerShell:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
$gfHome = (Resolve-Path '.runtime\glassfish7').Path
$cliHome = (Resolve-Path '.runtime\asadmin-home').Path
$env:JAVA_TOOL_OPTIONS = "-Duser.home=`"$cliHome`""
& "$gfHome\bin\asadmin.bat" start-domain domain1
```

Откройте http://localhost:8080/offline-retail/ . На странице должны быть два магазина, два товара и два остатка. Попробуйте добавить, изменить и удалить магазин или товар. Для остановки: `& "$gfHome\bin\asadmin.bat" stop-domain domain1`.

## Сборка

В PowerShell из папки проекта:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
mvn clean package
```

Получится `target\offline-retail.war`.

## База и подключение

1. Создайте базу PostgreSQL `offline_retail`.
2. Выполните `database.sql` в этой базе (например, в Query Tool pgAdmin).
3. В Admin Console откройте **Resources → JDBC → JDBC Connection Pools** и создайте пул:
   - Pool Name: `OfflineRetailPool`
   - Resource Type: `javax.sql.DataSource`
   - Datasource Classname: `org.postgresql.ds.PGSimpleDataSource`
   - Properties: `user`, `password`, `serverName=localhost`, `portNumber=5432`, `databaseName=offline_retail`.
4. В **Resources → JDBC → JDBC Resources** создайте ресурс `jdbc/OfflineRetailDS`, связанный с пулом `OfflineRetailPool`.

Если логин, пароль или порт PostgreSQL отличаются, укажите свои значения в свойствах пула.

## Развёртывание

Перед запуском задайте JDK и локальную папку GlassFish для настроек CLI:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
$gfHome = (Resolve-Path '.runtime\glassfish7').Path
$cliHome = (Resolve-Path '.runtime\asadmin-home').Path
$env:JAVA_TOOL_OPTIONS = "-Duser.home=`"$cliHome`""
& "$gfHome\bin\asadmin.bat" start-domain domain1
```

Откройте Admin Console (`http://localhost:4848`), выберите **Applications → Deploy**, укажите `target\offline-retail.war` и нажмите Deploy. Затем откройте `http://localhost:8080/offline-retail/`. Для остановки выполните `& "$gfHome\bin\asadmin.bat" stop-domain domain1`.
