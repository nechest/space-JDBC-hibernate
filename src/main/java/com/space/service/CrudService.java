package com.space.service;

import com.space.entity.Client;
import com.space.entity.Flight;
import com.space.entity.Ticket;
import com.space.repository.ClientRepository;
import com.space.repository.FlightRepository;
import com.space.repository.TicketRepository;

import java.math.BigDecimal;
import java.util.List;

public class CrudService {
    private final ClientRepository clientRepository = new ClientRepository();
    private final FlightRepository flightRepository = new FlightRepository();
    private final TicketRepository ticketRepository = new TicketRepository();

    public void printClients() {
        printHeader("Клиенты");
        System.out.printf("%-4s %-25s %-10s%n", "ID", "ФИО", "Багаж");
        for (Client client : clientRepository.findAll()) {
            System.out.printf("%-4d %-25s %-10s%n",
                    client.getId(), client.getFio(), client.getBaggage());
        }
    }

    public void printFlights() {
        printHeader("Рейсы");
        System.out.printf("%-4s %-18s %-10s %-8s %-22s %-8s%n",
                "ID", "Направление", "Минут", "Еда", "Старт", "Корабль");
        for (Flight flight : flightRepository.findAllWithShip()) {
            System.out.printf("%-4d %-18s %-10d %-8d %-22s %-8d%n",
                    flight.getId(), flight.getDirection(), flight.getDuration(), flight.getFood(),
                    flight.getStartDate(), flight.getShip().getId());
        }
    }

    public void printTickets() {
        printHeader("Билеты");
        System.out.printf("%-4s %-22s %-16s %-10s %-12s %-10s%n",
                "ID", "Клиент", "Рейс", "Цена", "Капсула", "Класс");
        for (Ticket ticket : ticketRepository.findAllWithDetails()) {
            System.out.printf("%-4d %-22s %-16s %-10s %-12d %-10s%n",
                    ticket.getId(), ticket.getClient().getFio(), ticket.getFlight().getDirection(),
                    ticket.getPrice(), ticket.getCapsule().getId(),
                    ticket.getCapsule().getCapsuleClass().getName());
        }
    }

    public Client createClient(String fio, BigDecimal baggage) {
        return clientRepository.save(new Client(fio, baggage));
    }

    public Client updateClient(int id, String fio, BigDecimal baggage) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Клиент не найден: " + id));
        client.setFio(fio);
        client.setBaggage(baggage);
        return clientRepository.update(client);
    }

    public boolean deleteClient(int id) {
        return clientRepository.deleteById(id);
    }

    public int purchaseTicket(int clientId, int flightId, int capsuleId, BigDecimal price) {
        return ticketRepository.purchaseTicket(clientId, flightId, capsuleId, price);
    }

    public void runCrudDemo() {
        printHeader("CRUD-демонстрация");
        Client created = createClient("Тестовый Космонавт", new BigDecimal("12.50"));
        System.out.println("CREATE: " + created);

        Client found = clientRepository.findById(created.getId()).orElseThrow();
        System.out.println("READ:   " + found);

        Client updated = updateClient(created.getId(), "Тестовый Космонавт", new BigDecimal("15.00"));
        System.out.println("UPDATE: " + updated);

        boolean deleted = deleteClient(created.getId());
        System.out.println("DELETE: id=" + created.getId() + ", success=" + deleted);
    }

    public List<Client> clientsWithHeavyBaggage(BigDecimal threshold) {
        return clientRepository.findByBaggageGreaterThan(threshold);
    }

    private void printHeader(String title) {
        System.out.println("\n=== " + title + " ===");
    }
}
