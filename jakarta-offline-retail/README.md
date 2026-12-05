# ЛР1 — Jakarta EE

Нужны JDK 21, Maven, PostgreSQL, GlassFish 7 и PostgreSQL JDBC Driver (JAR). Укажите JDK 21 в `JAVA_HOME`, добавьте `bin` Maven и GlassFish в `PATH`.

1. Создайте базу `offline_retail` и выполните в ней `database.sql` через pgAdmin.
2. Скопируйте JAR драйвера PostgreSQL в `glassfish/domains/domain1/lib` внутри папки GlassFish и запустите сервер: `asadmin start-domain domain1`.
3. Откройте http://localhost:4848/ . В Resources → JDBC → JDBC Connection Pools создайте пул `OfflineRetailPool`: Resource Type — `javax.sql.DataSource`, Datasource Classname — `org.postgresql.ds.PGSimpleDataSource`. Свойства: `user`, `password`, `serverName=localhost`, `portNumber=5432`, `databaseName=offline_retail`. Проверьте соединение кнопкой Ping.
4. В Resources → JDBC → JDBC Resources создайте ресурс `jdbc/OfflineRetailDS` для этого пула.

Из папки `jakarta-offline-retail` соберите приложение:

```powershell
mvn package
```

В админке GlassFish откройте Applications → Deploy и выберите `target/offline-retail.war`. Затем откройте http://localhost:8080/offline-retail/ и попробуйте добавить, изменить и удалить магазин, товар или остаток.
