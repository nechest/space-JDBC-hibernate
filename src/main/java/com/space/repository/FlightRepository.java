package com.space.repository;

import com.space.entity.Flight;
import com.space.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class FlightRepository extends GenericRepository<Flight, Integer> {
    public FlightRepository() {
        super(Flight.class);
    }

    public List<Flight> findAllWithShip() {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery(
                    "FROM Flight f JOIN FETCH f.ship ORDER BY f.startDate", Flight.class).getResultList();
        }
    }

    public Optional<Flight> findByIdWithShip(int id) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery(
                            "FROM Flight f JOIN FETCH f.ship WHERE f.id = :id", Flight.class)
                    .setParameter("id", id)
                    .getResultStream()
                    .findFirst();
        }
    }
}
