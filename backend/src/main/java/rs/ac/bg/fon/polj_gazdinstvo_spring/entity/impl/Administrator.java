package rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.util.List;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.MainEntity;

@Entity
@Table(name = "administrator",
        uniqueConstraints = {
            @UniqueConstraint(name = "admin_username", columnNames ="username"),
            @UniqueConstraint(name = "admin_email", columnNames ="email")
        })
public class Administrator implements MainEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long administratorID;
    
    @Column(nullable = false, length = 50)
    private String email;
    
    @Column(nullable = false, length = 100)
    private String username;
    
    @Column(nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
     private Role role=Role.VIEWER;
    
    @Column (nullable = false)
    private boolean enabled=false;
    
    @OneToMany(mappedBy = "admin", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VerificationToken> tokens;
    
    public Administrator() {
    }

    public Administrator(Long administratorID) {
        this.administratorID = administratorID;
    }

    public Administrator(Long administratorID, String email, String username, Role role) {
        this.administratorID = administratorID;
        this.email = email;
        this.username = username;
        this.role=role;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    

    
    public Long getAdministratorID() {
        return administratorID;
    }

    public void setAdministratorID(Long administratorID) {
        this.administratorID = administratorID;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return passwordHash;
    }

    public void setPassword(String password) {
        this.passwordHash = password;
    }

 
}
