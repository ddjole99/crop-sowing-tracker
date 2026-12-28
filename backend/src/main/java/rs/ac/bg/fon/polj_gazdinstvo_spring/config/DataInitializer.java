package rs.ac.bg.fon.polj_gazdinstvo_spring.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Aktivnost;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.TipAktivnosti;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.AktivnostRepository;

/**
 * Popunjava sifarnik aktivnosti pri prvom pokretanju, da bi aplikacija
 * bila upotrebljiva i nad praznom bazom.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final AktivnostRepository aktivnostRepository;

    public DataInitializer(AktivnostRepository aktivnostRepository) {
        this.aktivnostRepository = aktivnostRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (!aktivnostRepository.findAll().isEmpty()) {
            return;
        }
        for (TipAktivnosti tip : TipAktivnosti.values()) {
            aktivnostRepository.save(new Aktivnost(null, tip.name(), tip));
        }
    }
}
