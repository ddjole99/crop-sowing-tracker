package rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Parcela;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.MyAppRepository;

@Repository
public class ParcelaRepository implements MyAppRepository<Parcela, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Parcela> findAll() {
        return entityManager.createQuery("SELECT p FROM Parcela p", Parcela.class).getResultList();
    }

    @Override
    public Parcela findById(Long id) throws Exception {
        Parcela parcela = entityManager.find(Parcela.class, id);
        if (parcela == null) {
            throw new Exception("Parcela nije pronadjena");
        }
        return parcela;
    }

    @Override
    public void save(Parcela entity) {
        if (entity.getParcelaID() == null) {
            entityManager.persist(entity);
            entityManager.flush();
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    public void deleteById(Long id) {
        Parcela parcela = entityManager.find(Parcela.class, id);
        if (parcela != null) {
            entityManager.remove(parcela);
        }
    }

    public List<Parcela> findByValue(String value) {
        return entityManager.createQuery(
                "SELECT p FROM Parcela p WHERE LOWER(p.naziv) LIKE LOWER(:val)", Parcela.class)
                .setParameter("val", "%" + value + "%")
                .getResultList();
    }
}
