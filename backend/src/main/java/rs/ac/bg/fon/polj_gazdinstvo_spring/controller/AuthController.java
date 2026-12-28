package rs.ac.bg.fon.polj_gazdinstvo_spring.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.eclipse.angus.mail.imap.ACL;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.AdministratorDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.AuthResponse;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.LoginRequest;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.RegisterRequest;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Administrator;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.VerificationToken;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.AdministratorRepository;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.VerificationTokenRepository;
import rs.ac.bg.fon.polj_gazdinstvo_spring.service.AuthService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Auth")
public class AuthController {

    private final AuthService authService;
    private final VerificationTokenRepository tokens;
    private final AdministratorRepository admini;

    public AuthController(AuthService authService, VerificationTokenRepository tokens, AdministratorRepository admini) {
        this.authService = authService;
        this.tokens = tokens;
        this.admini = admini;
    }

    @PostMapping("/register")
    public ResponseEntity<AdministratorDto> register(@Valid @RequestBody RegisterRequest req) throws Exception {
        return ResponseEntity.ok(authService.register(req));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.login(req));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        // JWT je stateless — logout se obavlja na klijentskoj strani (brisanje tokena)
        return ResponseEntity.ok().build();
    }

    public ResponseEntity<AdministratorDto> me(Authentication auth) {

        Administrator a = admini.findByUsername(auth.getName());
        AdministratorDto adto = new AdministratorDto(a.getAdministratorID(), a.getUsername(), a.getEmail(), a.getRole());

        return ResponseEntity.ok(adto);
    }

    @GetMapping("/verify")
    public ResponseEntity<?> verify(@RequestParam String token) {
        VerificationToken vt = tokens.find(token);
        if (vt == null) {
            return ResponseEntity.badRequest().body("Neispravan token.");
        }

        if (vt.isExpired()) {
            tokens.delete(vt);
            return ResponseEntity.badRequest().body("Token je istekao.");
        }

        Administrator a = vt.getAdmin();
        a.setEnabled(true);
        admini.save(a); // merge/update po tvom repou
        tokens.delete(vt); // potroši token

        // možeš vratiti plain tekst, ili redirect na frontend
        return ResponseEntity.ok("Nalog aktiviran. Sada se možete prijaviti.");
//        return ResponseEntity.status(302)
//                .header("Location", frontendUrl + "/login?verified=1")
//                .build();
//    }
    }
}
