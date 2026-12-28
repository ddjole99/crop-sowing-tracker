package rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.VerificationToken;

@Repository
public class VerificationTokenRepository {
    
    @PersistenceContext
    private EntityManager em;
    
    @Transactional
    public void save(VerificationToken vt) {
        em.persist(vt);
    }
    
    @Transactional
    public VerificationToken find(String token) {
        return em.find(VerificationToken.class, token);
    }
    
    @Transactional
    public void delete(VerificationToken vt) {
        em.remove(em.contains(vt) ? vt : em.merge(vt));
    }
}
