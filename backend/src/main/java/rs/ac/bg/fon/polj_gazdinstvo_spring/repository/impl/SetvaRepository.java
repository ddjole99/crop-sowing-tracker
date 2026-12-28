package rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import org.springframework.stereotype.Repository;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Setva;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.MyAppRepository;

@Repository
public class SetvaRepository implements MyAppRepository<Setva, Long> {

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public List<Setva> findAll() {
        return entityManager.createQuery("SELECT s FROM Setva s", Setva.class).getResultList();
    }

    @Override
    public Setva findById(Long id) throws Exception {
        Setva setva = entityManager.find(Setva.class, id);
        if (setva == null) {
            throw new Exception("Setva nije pronadjena");
        }
        return setva;
    }

    @Override
    public void save(Setva entity) {
        if (entity.getSetvaID() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    public void deleteById(Long id) {
        Setva setva = entityManager.find(Setva.class, id);
        if (setva != null) {
            entityManager.remove(setva);
        }
    }
   
    public List<Setva> findAllWithStavke() {
    return entityManager.createQuery("""
        select distinct s
        from Setva s
        left join fetch s.parcela p
        left join fetch s.kultura k
        left join fetch s.stavke st
        left join fetch st.aktivnost a
    """, Setva.class).getResultList();
}
}
