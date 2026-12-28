package rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Administrator;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.MyAppRepository;

@Repository
public class AdministratorRepository implements MyAppRepository<Administrator, Long> {

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public List<Administrator> findAll() {
        return entityManager.createQuery("SELECT a FROM Administrator a", Administrator.class).getResultList();
    }

    @Override
    public Administrator findById(Long id) throws Exception {
        Administrator administrator = entityManager.find(Administrator.class, id);
        if (administrator == null) {
            throw new Exception("Administrator nije pronadjen");
        }
        return administrator;
    }
    @Transactional
    @Override
    public void save(Administrator entity) {
        if (entity.getAdministratorID() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }
    @Transactional
    @Override
    public void deleteById(Long id) {
        Administrator administrator = entityManager.find(Administrator.class, id);
        if (administrator != null) {
            entityManager.remove(administrator);
        }
    }
    
    public Administrator findByUsername(String username) {
        try {
            return entityManager.createQuery("SELECT a FROM Administrator a WHERE a.username = :username", Administrator.class)
                    .setParameter("username", username)
                    .getSingleResult();
        } catch (NoResultException ex) {
            return null;
        }
    }
    
    public boolean existsByUsername(String username) {
        Long count = entityManager.createQuery(
                "SELECT COUNT(a) FROM Administrator a WHERE a.username = :un", Long.class)
                .setParameter("un", username)
                .getSingleResult();
        return count > 0;
    }

    public boolean existsByEmail(String email) {
        Long count = entityManager.createQuery(
                "SELECT COUNT(a) FROM Administrator a WHERE a.email = :em", Long.class)
                .setParameter("em", email)
                .getSingleResult();
        return count > 0;
    }

}
