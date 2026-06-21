package com.space;

import com.space.entity.Client;
import com.space.service.BusinessQueryService;
import com.space.service.CrudService;
import com.space.util.HibernateUtil;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    private final CrudService crudService = new CrudService();
    private final BusinessQueryService queryService = new BusinessQueryService();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            HibernateUtil.getEntityManagerFactory();
            Main application = new Main();
            if (args.length > 0 && "--demo".equals(args[0])) {
                application.runDemo();
            } else {
                application.runMenu();
            }
        } catch (Exception e) {
            System.err.println("Ошибка приложения: " + e.getMessage());
            e.printStackTrace();
        } finally {
            HibernateUtil.close();
        }
    }

    private void runMenu() {
        boolean running = true;
        while (running) {
            System.out.println("""

                    ╔══════════════════════════════════════╗
                    ║  SPACE TRAVEL — HIBERNATE CONSOLE   ║
                    ╠══════════════════════════════════════╣
                    ║ 1. Показать клиентов                ║
                    ║ 2. Показать рейсы                   ║
                    ║ 3. Показать билеты                  ║
                    ║ 4. CRUD клиентов                    ║
                    ║ 5. Купить билет                     ║
                    ║ 6. Бизнес-запросы                   ║
                    ║ 7. Запустить демонстрацию           ║
                    ║ 0. Выход                            ║
                    ╚══════════════════════════════════════╝
                    """);
            System.out.print("Выбор: ");
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> crudService.printClients();
                    case "2" -> crudService.printFlights();
                    case "3" -> crudService.printTickets();
                    case "4" -> runCrudMenu();
                    case "5" -> purchaseTicket();
                    case "6" -> runBusinessMenu();
                    case "7" -> runDemo();
                    case "0" -> running = false;
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (RuntimeException e) {
                System.out.println("Операция не выполнена: " + e.getMessage());
            }
        }
        System.out.println("Работа завершена.");
    }

    private void runCrudMenu() {
        System.out.println("1. CREATE  2. UPDATE  3. DELETE  4. Полная CRUD-демонстрация");
        System.out.print("Выбор: ");
        switch (scanner.nextLine().trim()) {
            case "1" -> {
                System.out.print("ФИО: ");
                String fio = scanner.nextLine();
                System.out.print("Багаж: ");
                BigDecimal baggage = new BigDecimal(scanner.nextLine());
                System.out.println("Создан: " + crudService.createClient(fio, baggage));
            }
            case "2" -> {
                System.out.print("ID клиента: ");
                int id = Integer.parseInt(scanner.nextLine());
                System.out.print("Новое ФИО: ");
                String fio = scanner.nextLine();
                System.out.print("Новый багаж: ");
                BigDecimal baggage = new BigDecimal(scanner.nextLine());
                System.out.println("Обновлён: " + crudService.updateClient(id, fio, baggage));
            }
            case "3" -> {
                System.out.print("ID клиента: ");
                int id = Integer.parseInt(scanner.nextLine());
                System.out.println("Удалено: " + crudService.deleteClient(id));
            }
            case "4" -> crudService.runCrudDemo();
            default -> System.out.println("Неизвестная команда.");
        }
    }

    private void purchaseTicket() {
        System.out.print("ID клиента: ");
        int clientId = Integer.parseInt(scanner.nextLine());
        System.out.print("ID рейса: ");
        int flightId = Integer.parseInt(scanner.nextLine());
        System.out.print("ID капсулы: ");
        int capsuleId = Integer.parseInt(scanner.nextLine());
        System.out.print("Цена: ");
        BigDecimal price = new BigDecimal(scanner.nextLine());
        int id = crudService.purchaseTicket(clientId, flightId, capsuleId, price);
        System.out.println("Билет куплен, id=" + id);
    }

    private void runBusinessMenu() {
        System.out.println("""
                1. Выручка по направлениям
                2. Загрузка рейсов
                3. Билеты дороже среднего
                4. Популярность классов капсул
                5. Клиенты без билетов
                6. Прогресс подготовки
                7. Ресурсы длительных рейсов
                8. Выполнить все
                """);
        System.out.print("Выбор: ");
        switch (scanner.nextLine().trim()) {
            case "1" -> queryService.revenueByDirection();
            case "2" -> queryService.flightLoad();
            case "3" -> queryService.ticketsAboveAverage();
            case "4" -> queryService.capsuleClassPopularity();
            case "5" -> queryService.clientsWithoutTickets();
            case "6" -> queryService.preparationProgress();
            case "7" -> queryService.longFlightsResourceReport();
            case "8" -> queryService.runAll();
            default -> System.out.println("Неизвестная команда.");
        }
    }

    private void runDemo() {
        crudService.printClients();
        crudService.printFlights();
        crudService.printTickets();
        crudService.runCrudDemo();
        queryService.runAll();
    }
}
