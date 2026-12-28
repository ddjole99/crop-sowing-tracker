package rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;
import org.hibernate.annotations.ManyToAny;

@Entity
@Table(name="verification_tokens")
public class VerificationToken {
    
    @Id
    private String token; // saving uuid as primary key
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "administratorid", nullable = false, unique = true)
    private Administrator admin;
    
    @Column(nullable = false)
    private Instant expiresAt;

    public VerificationToken() {
    }
    
    
    public static VerificationToken of(Administrator a, long ttlSeconds){
        VerificationToken t=new VerificationToken();
        t.token=UUID.randomUUID().toString();
        t.admin=a;
        t.expiresAt=Instant.now().plusSeconds(ttlSeconds);
        return t;
        
    }
    
    public boolean isExpired(){
        return Instant.now().isAfter(expiresAt);
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Administrator getAdmin() {
        return admin;
    }

    public void setAdmin(Administrator admin) {
        this.admin = admin;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }
    
    
}
