package rs.ac.bg.fon.polj_gazdinstvo_spring.repository;

import java.util.List;

public interface MyAppRepository<E, ID> {
     
    List<E> findAll();
    
    E findById(ID id) throws Exception;
    
    void save(E entity);
    // za kreiranje i azuriranje
    
    void deleteById(ID id);
}
