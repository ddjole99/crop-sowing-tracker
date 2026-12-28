package rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.impl;

import org.springframework.stereotype.Component;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.AdministratorDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Administrator;
import rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.DtoEntityMapper;

@Component
public class AdministratorMapper implements DtoEntityMapper<AdministratorDto, Administrator> {

    @Override
    public AdministratorDto toDto(Administrator e) {
        if (e == null) {
            return null;
        }
        return new AdministratorDto(e.getAdministratorID(), e.getUsername(),e.getEmail() , e.getRole());
        // password nikada ne setujemo 
    }

    @Override
    public Administrator toEntity(AdministratorDto t) {
        if (t == null) {
            return null;
        }
        Administrator a = new Administrator();
        a.setAdministratorID(t.getAdministratorID());
        a.setUsername(t.getUsername());
        a.setEmail(t.getEmail());
        a.setRole(t.getRole());
        return a;
    }

}
