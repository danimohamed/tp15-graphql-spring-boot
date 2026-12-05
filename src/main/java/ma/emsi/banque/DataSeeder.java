package ma.emsi.banque;

import ma.emsi.banque.entity.Compte;
import ma.emsi.banque.entity.TypeCompte;
import ma.emsi.banque.repository.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(CompteRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            Date today = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
            repository.save(new Compte(null, 7500.00, today, TypeCompte.EPARGNE));
            repository.save(new Compte(null, 1250.50, today, TypeCompte.COURANT));
            repository.save(new Compte(null, 4200.75, today, TypeCompte.EPARGNE));
            System.out.println("[SEED] " + repository.count() + " comptes initialises");
        };
    }
}
