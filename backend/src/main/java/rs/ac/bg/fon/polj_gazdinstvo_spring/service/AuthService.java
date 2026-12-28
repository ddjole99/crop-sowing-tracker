package rs.ac.bg.fon.polj_gazdinstvo_spring.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import java.util.Map;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.AdministratorDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.AuthResponse;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.LoginRequest;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.RegisterRequest;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Administrator;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Role;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.VerificationToken;
import rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.impl.AdministratorMapper;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.AdministratorRepository;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.VerificationTokenRepository;
import rs.ac.bg.fon.polj_gazdinstvo_spring.security.JwtService;

@Service
public class AuthService {

    private final AuthenticationManager authManager;
    private final JwtService jwt;
    private final AdministratorRepository adminRepo;
    private final VerificationTokenRepository tokens;
    private final PasswordEncoder encoder;
    private final AdministratorMapper adminMapper;
    
    private final MailService mailService;

    @Value("${app.backend.url}")
    private String backendUrl;

    public AuthService(AuthenticationManager authManager, JwtService jwt, AdministratorRepository adminRepo, VerificationTokenRepository tokens, PasswordEncoder encoder, AdministratorMapper adminMapper, MailService mailService) {
        this.authManager = authManager;
        this.jwt = jwt;
        this.adminRepo = adminRepo;
        this.tokens = tokens;
        this.encoder = encoder;
        this.adminMapper = adminMapper;
        this.mailService = mailService;
    }

    

    // Ako slanje mejla ne uspe, nalog se ne cuva
    @Transactional
    public AdministratorDto register(RegisterRequest req) throws Exception {

        if (adminRepo.existsByUsername(req.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Korisničko ime već postoji!");
        }

        if (adminRepo.existsByEmail(req.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email adresa već postoji!");
        }

        Administrator a = new Administrator();
        a.setUsername(req.getUsername());
        a.setEmail(req.getEmail());
        a.setPasswordHash(encoder.encode(req.getPassword()));
        a.setRole(Role.VIEWER);
        adminRepo.save(a);

        var vt = VerificationToken.of(a, 86400);
        tokens.save(vt);

        String verifyURL = backendUrl + "/api/auth/verify?token=" + vt.getToken();
        String body = """
                      Zdravo %s, 
                    
                      Hvala na registraciji. Klikom na link potvrdjuje se registracija:
                    
                      %s
                    
                      Link je validan narednih 24h.
                                        
                      """.formatted(a.getUsername(), verifyURL);

        mailService.send(a.getEmail(), "Potvrda naloga", body);
        return adminMapper.toDto(a);
    }

    public AuthResponse login(LoginRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
        );

        
        org.springframework.security.core.userdetails.User user
                = (org.springframework.security.core.userdetails.User) auth.getPrincipal();

        Administrator me = adminRepo.findByUsername(req.getUsername());
        String token = jwt.generate(user, Map.of("role", me.getRole().name()));

        return new AuthResponse(token, adminMapper.toDto(me));
    }
}
