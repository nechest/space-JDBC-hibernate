# Материалы для отчёта

## Назначение приложения

Консольное приложение автоматизирует работу системы космических перелётов:
хранит корабли и капсулы, рейсы, клиентов, билеты и результаты подготовки.
Доступ к PostgreSQL выполняется через Hibernate ORM и Jakarta Persistence API.

## Схема базы данных

```mermaid
erDiagram
    SHIP ||--o{ CAPSULE : contains
    SHIP ||--o{ FLIGHT : performs
    CAPSULE_CLASS ||--o{ CAPSULE : classifies
    CLIENT ||--o{ TICKET : buys
    FLIGHT ||--o{ TICKET : includes
    CAPSULE ||--o{ TICKET : assigned
    CLIENT ||--o{ TEST_RESULT : passes
    STAGE ||--o{ TEST_RESULT : contains
```

## Основные технологии Hibernate

- `@Entity` связывает Java-класс с таблицей.
- `@Table(schema = "space")` указывает схему PostgreSQL.
- `@Id` и `@GeneratedValue` описывают первичный ключ.
- `@ManyToOne` и `@JoinColumn` описывают внешние ключи.
- `EntityManager` выполняет сохранение, поиск, изменение и удаление сущностей.
- JPQL работает с Java-сущностями и их полями, а Hibernate генерирует SQL.
- `PESSIMISTIC_WRITE` блокирует капсулу на время транзакционной покупки.
- `hibernate.hbm2ddl.auto=validate` проверяет схему, не удаляя данные.

## Пример JDBC для сравнения с ORM

```java
String sql = """
    SELECT t.id_ticket, c.fio, f.direction, t.price
    FROM space.ticket t
    JOIN space.client c ON c.id_client = t.id_client
    JOIN space.flight f ON f.id_flight = t.id_flight
    ORDER BY t.id_ticket
    """;

try (Connection connection = DriverManager.getConnection(
        "jdbc:postgresql://localhost:5432/postgres", "postgres", "postgres");
     PreparedStatement statement = connection.prepareStatement(sql);
     ResultSet resultSet = statement.executeQuery()) {

    while (resultSet.next()) {
        System.out.printf("%d | %s | %s | %s%n",
                resultSet.getInt("id_ticket"),
                resultSet.getString("fio"),
                resultSet.getString("direction"),
                resultSet.getBigDecimal("price"));
    }
}
```

С JDBC разработчик вручную пишет SQL, устанавливает параметры и преобразует
`ResultSet`. В Hibernate связи описаны в сущностях, поэтому запрос можно написать на JPQL:

```java
SELECT t.id, t.client.fio, t.flight.direction, t.price
FROM Ticket t
ORDER BY t.id
```

## CRUD

- Create: `EntityManager.persist()`
- Read: `EntityManager.find()` и JPQL
- Update: `EntityManager.merge()`
- Delete: `EntityManager.remove()`

## Бизнес-запросы

1. Выручка и средний чек по направлениям.
2. Загрузка рейсов и характеристики кораблей.
3. Билеты дороже средней цены.
4. Популярность классов капсул.
5. Клиенты без билетов.
6. Прогресс прохождения этапов подготовки.
7. Расход ресурсов на длительных рейсах.
