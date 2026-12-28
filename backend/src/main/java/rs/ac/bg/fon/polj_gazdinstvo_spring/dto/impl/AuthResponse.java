package rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl;

public class AuthResponse {
    private String token;
    private AdministratorDto admin;

    public AuthResponse() {
    }

    public AuthResponse(String token, AdministratorDto admin) {
        this.token = token;
        this.admin = admin;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public AdministratorDto getAdmin() {
        return admin;
    }

    public void setAdmin(AdministratorDto admin) {
        this.admin = admin;
    }
    
    
}
