package rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.Set;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.Dto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Permission;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Role;

public class AdministratorDto implements Dto {

    private Long administratorID; 
    private String username;
    private String email;
    private Role role;

    public AdministratorDto() {
    }

    public AdministratorDto(Long administratorID) {
        this.administratorID = administratorID;
    }

    public AdministratorDto(Long administratorID, String username, String email, Role role) {
        this.administratorID = administratorID;
        this.username = username;
        this.email = email;
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    // Frontend po ovome odlucuje koja dugmad prikazuje
    public Set<Permission> getPermissions() {
        return role == null ? Set.of() : role.getPermissions();
    }

    
    

    public Long getAdministratorID() {
        return administratorID;
    }

    public void setAdministratorID(Long administratorID) {
        this.administratorID = administratorID;
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

}
