package rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import org.springframework.stereotype.Repository;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Kultura;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.MyAppRepository;

@Repository
public class KulturaRepository implements MyAppRepository<Kultura, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Kultura> findAll() {
        return entityManager.createQuery("SELECT k FROM Kultura k", Kultura.class).getResultList();
    }

    @Override
    public Kultura findById(Long id) throws Exception {
        Kultura kultura = entityManager.find(Kultura.class, id);
        if (kultura == null) {
            throw new Exception("Kultura nije pronadjena");
        }
        return kultura;
    }

    @Override
    public void save(Kultura entity) {
        if (entity.getKulturaID() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    public void deleteById(Long id) {
        Kultura kultura = entityManager.find(Kultura.class, id);
        if (kultura != null) {
            entityManager.remove(kultura);
        }
    }

    public List<Kultura> findByValue(String value) {
        return entityManager.createQuery(
                "SELECT k FROM Kultura k WHERE LOWER(k.naziv) LIKE LOWER(:val)", Kultura.class)
                .setParameter("val", "%" + value + "%")
                .getResultList();
    }
    
    
}
