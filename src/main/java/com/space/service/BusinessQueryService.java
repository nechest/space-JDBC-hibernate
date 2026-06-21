package com.space.service;

import com.space.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.math.BigDecimal;
import java.util.List;

public class BusinessQueryService {

    public void revenueByDirection() {
        printHeader("1. Выручка по направлениям");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT t.flight.direction, COUNT(t), SUM(t.price), AVG(t.price)
                    FROM Ticket t
                    GROUP BY t.flight.direction
                    ORDER BY SUM(t.price) DESC
                    """, Object[].class).getResultList();
            System.out.printf("%-18s %-9s %-12s %-12s%n", "Направление", "Билетов", "Выручка", "Средний чек");
            for (Object[] row : rows) {
                System.out.printf("%-18s %-9d %-12s %-12s%n",
                        row[0], (long) row[1], row[2], row[3]);
            }
        }
    }

    public void flightLoad() {
        printHeader("2. Загрузка рейсов и кораблей");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT f.id, f.direction, f.ship.capacity, f.ship.quantity, COUNT(t)
                    FROM Flight f
                    LEFT JOIN Ticket t ON t.flight = f
                    GROUP BY f.id, f.direction, f.ship.capacity, f.ship.quantity
                    ORDER BY f.startDate
                    """, Object[].class).getResultList();
            System.out.printf("%-4s %-18s %-12s %-10s %-9s%n",
                    "ID", "Направление", "Вместимость", "Кораблей", "Билетов");
            for (Object[] row : rows) {
                System.out.printf("%-4d %-18s %-12s %-10d %-9d%n",
                        row[0], row[1], row[2], row[3], row[4]);
            }
        }
    }

    public void ticketsAboveAverage() {
        printHeader("3. Билеты дороже средней цены");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT t.id, t.client.fio, t.flight.direction, t.price
                    FROM Ticket t
                    WHERE t.price > (SELECT AVG(t2.price) FROM Ticket t2)
                    ORDER BY t.price DESC
                    """, Object[].class).getResultList();
            System.out.printf("%-4s %-24s %-18s %-10s%n", "ID", "Клиент", "Направление", "Цена");
            for (Object[] row : rows) {
                System.out.printf("%-4d %-24s %-18s %-10s%n", row[0], row[1], row[2], row[3]);
            }
        }
    }

    public void capsuleClassPopularity() {
        printHeader("4. Популярность классов капсул");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT cc.name, COUNT(t), AVG(t.price)
                    FROM CapsuleClass cc
                    LEFT JOIN Ticket t ON t.capsule.capsuleClass = cc
                    GROUP BY cc.name
                    ORDER BY COUNT(t) DESC
                    """, Object[].class).getResultList();
            System.out.printf("%-12s %-9s %-12s%n", "Класс", "Билетов", "Средняя цена");
            for (Object[] row : rows) {
                System.out.printf("%-12s %-9d %-12s%n", row[0], row[1], row[2]);
            }
        }
    }

    public void clientsWithoutTickets() {
        printHeader("5. Клиенты без билетов");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT c.id, c.fio, c.baggage
                    FROM Client c
                    WHERE NOT EXISTS (SELECT t.id FROM Ticket t WHERE t.client = c)
                    ORDER BY c.fio
                    """, Object[].class).getResultList();
            if (rows.isEmpty()) {
                System.out.println("Все клиенты имеют билеты.");
            }
            for (Object[] row : rows) {
                System.out.printf("id=%d, %s, багаж=%s%n", row[0], row[1], row[2]);
            }
        }
    }

    public void preparationProgress() {
        printHeader("6. Прогресс подготовки клиентов");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT c.fio, COUNT(tr), MAX(tr.date)
                    FROM Client c
                    LEFT JOIN TestResult tr ON tr.client = c
                    GROUP BY c.id, c.fio
                    ORDER BY COUNT(tr) DESC, c.fio
                    """, Object[].class).getResultList();
            System.out.printf("%-24s %-10s %-14s%n", "Клиент", "Этапов", "Последний этап");
            for (Object[] row : rows) {
                System.out.printf("%-24s %-10d %-14s%n", row[0], row[1], row[2]);
            }
        }
    }

    public void longFlightsResourceReport() {
        printHeader("7. Ресурсы длительных рейсов");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT f.direction, f.duration, f.food, f.ship.capacity,
                           CAST(f.food AS double) / f.duration
                    FROM Flight f
                    WHERE f.duration > 200
                    ORDER BY f.duration DESC
                    """, Object[].class).getResultList();
            System.out.printf("%-18s %-8s %-8s %-12s %-12s%n",
                    "Направление", "Минут", "Еда", "Вместимость", "Еда/мин");
            for (Object[] row : rows) {
                System.out.printf("%-18s %-8d %-8d %-12s %-12.3f%n",
                        row[0], row[1], row[2], row[3], row[4]);
            }
        }
    }

    public void runAll() {
        revenueByDirection();
        flightLoad();
        ticketsAboveAverage();
        capsuleClassPopularity();
        clientsWithoutTickets();
        preparationProgress();
        longFlightsResourceReport();
    }

    private void printHeader(String title) {
        System.out.println("\n=== " + title + " ===");
    }
}
