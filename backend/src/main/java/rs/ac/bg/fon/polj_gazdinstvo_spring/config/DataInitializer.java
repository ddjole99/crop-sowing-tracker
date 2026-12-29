package rs.ac.bg.fon.polj_gazdinstvo_spring.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Administrator;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Aktivnost;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Role;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.TipAktivnosti;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.AdministratorRepository;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.AktivnostRepository;

/**
 * Popunjava sifarnik aktivnosti i pravi prvi admin nalog pri pokretanju, da bi
 * aplikacija bila upotrebljiva i nad praznom bazom.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final AktivnostRepository aktivnostRepository;
    private final AdministratorRepository administratorRepository;
    private final PasswordEncoder encoder;

    @Value("${app.admin.username}")
    private String adminUsername;
    @Value("${app.admin.email}")
    private String adminEmail;
    @Value("${app.admin.password}")
    private String adminPassword;

    public DataInitializer(AktivnostRepository aktivnostRepository,
            AdministratorRepository administratorRepository, PasswordEncoder encoder) {
        this.aktivnostRepository = aktivnostRepository;
        this.administratorRepository = administratorRepository;
        this.encoder = encoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        seedAktivnosti();
        seedAdmin();
    }

    private void seedAktivnosti() {
        if (!aktivnostRepository.findAll().isEmpty()) {
            return;
        }
        for (TipAktivnosti tip : TipAktivnosti.values()) {
            aktivnostRepository.save(new Aktivnost(null, tip.name(), tip));
        }
    }

    // Registracija pravi samo VIEWER naloge, pa prvi admin nastaje iz .env vrednosti
    private void seedAdmin() {
        if (adminUsername.isBlank() || adminEmail.isBlank() || adminPassword.isBlank()) {
            return;
        }
        if (administratorRepository.existsByUsername(adminUsername)
                || administratorRepository.existsByEmail(adminEmail)) {
            return;
        }
        Administrator admin = new Administrator();
        admin.setUsername(adminUsername);
        admin.setEmail(adminEmail);
        admin.setPasswordHash(encoder.encode(adminPassword));
        admin.setRole(Role.ADMIN);
        admin.setEnabled(true);
        administratorRepository.save(admin);
    }
}
