package com.space.repository;

import com.space.entity.TestResult;
import com.space.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.util.List;

public class TestResultRepository extends GenericRepository<TestResult, Integer> {
    public TestResultRepository() {
        super(TestResult.class);
    }

    public List<TestResult> findByClientIdWithStage(int clientId) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("""
                            FROM TestResult tr
                            JOIN FETCH tr.client
                            JOIN FETCH tr.stage
                            WHERE tr.client.id = :clientId
                            ORDER BY tr.date
                            """, TestResult.class)
                    .setParameter("clientId", clientId)
                    .getResultList();
        }
    }
}
