package com.space.repository;

import com.space.entity.Client;
import com.space.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.math.BigDecimal;
import java.util.List;

public class ClientRepository extends GenericRepository<Client, Integer> {
    public ClientRepository() {
        super(Client.class);
    }

    public List<Client> findByBaggageGreaterThan(BigDecimal value) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery(
                            "FROM Client c WHERE c.baggage > :value ORDER BY c.baggage DESC", Client.class)
                    .setParameter("value", value)
                    .getResultList();
        }
    }
}
