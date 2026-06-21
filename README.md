# Space Travel Hibernate Console

Консольное приложение для управления космическими перелётами. Приложение работает
с существующей PostgreSQL-базой `postgres`, схема `space`, через Hibernate ORM.

## Возможности

- просмотр клиентов, рейсов и билетов;
- CRUD-операции над клиентами;
- транзакционная покупка билета;
- проверка соответствия капсулы кораблю рейса;
- пессимистическая блокировка капсулы при покупке;
- 7 аналитических JPQL-запросов;
- существующая схема проверяется через `hibernate.hbm2ddl.auto=validate`.

## Таблицы

- `space.ship`
- `space.capsule_class`
- `space.capsule`
- `space.client`
- `space.flight`
- `space.ticket`
- `space.stage`
- `space.test_result`

## Запуск

1. Запустить Docker Desktop.
2. Запустить существующий контейнер PostgreSQL:

```bash
docker start lab-psql
```

3. Запустить `com.space.Main` из IntelliJ IDEA или:

```bash
mvn clean compile exec:java
```

Параметры подключения:

```text
host: localhost
port: 5432
database: postgres
schema: space
user: postgres
password: postgres
```

## Автоматическая демонстрация

```bash
mvn exec:java -Dexec.args="--demo"
```

Материалы для отчёта находятся в [REPORT_MATERIALS.md](REPORT_MATERIALS.md).
