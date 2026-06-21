package com.space.repository;

import com.space.entity.*;
import com.space.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.LockModeType;

import java.math.BigDecimal;
import java.util.List;

public class TicketRepository extends GenericRepository<Ticket, Integer> {
    public TicketRepository() {
        super(Ticket.class);
    }

    public List<Ticket> findAllWithDetails() {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("""
                    FROM Ticket t
                    JOIN FETCH t.client
                    JOIN FETCH t.flight f
                    JOIN FETCH f.ship
                    JOIN FETCH t.capsule c
                    JOIN FETCH c.capsuleClass
                    ORDER BY t.id
                    """, Ticket.class).getResultList();
        }
    }

    public int purchaseTicket(int clientId, int flightId, int capsuleId, BigDecimal price) {
        EntityManager em = HibernateUtil.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            Client client = em.find(Client.class, clientId);
            Flight flight = em.find(Flight.class, flightId);
            Capsule capsule = em.find(Capsule.class, capsuleId, LockModeType.PESSIMISTIC_WRITE);

            if (client == null || flight == null || capsule == null) {
                throw new IllegalArgumentException("Client, flight or capsule not found");
            }
            if (!flight.getShip().getId().equals(capsule.getShip().getId())) {
                throw new IllegalArgumentException("Capsule belongs to another ship");
            }

            long occupied = em.createQuery("""
                            SELECT COUNT(t) FROM Ticket t
                            WHERE t.flight.id = :flightId AND t.capsule.id = :capsuleId
                            """, Long.class)
                    .setParameter("flightId", flightId)
                    .setParameter("capsuleId", capsuleId)
                    .getSingleResult();
            if (occupied > 0) {
                throw new IllegalStateException("Capsule is already booked for this flight");
            }

            Ticket ticket = new Ticket(price, client, flight, capsule);
            em.persist(ticket);
            tx.commit();
            return ticket.getId();
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
