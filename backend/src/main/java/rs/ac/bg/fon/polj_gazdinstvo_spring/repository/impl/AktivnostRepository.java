package rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import org.springframework.stereotype.Repository;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Aktivnost;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.MyAppRepository;

@Repository
public class AktivnostRepository implements MyAppRepository<Aktivnost, Long> {

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public List<Aktivnost> findAll() {
        return entityManager.createQuery("SELECT a FROM Aktivnost a", Aktivnost.class).getResultList();
    }

    @Override
    public Aktivnost findById(Long id) throws Exception {
        Aktivnost aktivnost = entityManager.find(Aktivnost.class, id);
        if (aktivnost == null) {
            throw new Exception("Aktivnost nije pronadjena");
        }
        return aktivnost;
    }

    @Override
    public void save(Aktivnost entity) {
        if (entity.getAktivnostID() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    public void deleteById(Long id) {
        Aktivnost aktivnost = entityManager.find(Aktivnost.class, id);
        if (aktivnost != null) {
            entityManager.remove(aktivnost);
        }
    }

}
