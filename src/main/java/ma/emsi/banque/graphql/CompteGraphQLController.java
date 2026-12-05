package ma.emsi.banque.graphql;

import ma.emsi.banque.entity.Compte;
import ma.emsi.banque.entity.TypeCompte;
import ma.emsi.banque.repository.CompteRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

/**
 * Resolvers GraphQL (Spring for GraphQL) pour l'API bancaire.
 */
@Controller
public class CompteGraphQLController {

    private final CompteRepository compteRepository;

    public CompteGraphQLController(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @QueryMapping
    public List<Compte> comptes() {
        return compteRepository.findAll();
    }

    @QueryMapping
    public Compte compte(@Argument Long id) {
        return compteRepository.findById(id).orElse(null);
    }

    @QueryMapping
    public List<Compte> comptesByType(@Argument TypeCompte type) {
        return compteRepository.findByType(type);
    }

    @QueryMapping
    public double soldeTotal() {
        return Math.round(compteRepository.findAll().stream().mapToDouble(Compte::getSolde).sum() * 100.0) / 100.0;
    }

    @MutationMapping
    public Compte addCompte(@Argument Double solde, @Argument TypeCompte type) {
        Compte compte = new Compte(null, solde == null ? 0 : solde,
                Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()),
                type == null ? TypeCompte.COURANT : type);
        System.out.println("[GraphQL] addCompte -> " + compte.getSolde() + " " + compte.getType());
        return compteRepository.save(compte);
    }

    @MutationMapping
    public Compte updateSolde(@Argument Long id, @Argument Double solde) {
        Compte compte = compteRepository.findById(id).orElse(null);
        if (compte == null) {
            return null;
        }
        compte.setSolde(solde);
        System.out.println("[GraphQL] updateSolde -> #" + id + " = " + solde);
        return compteRepository.save(compte);
    }

    @MutationMapping
    public boolean deleteCompte(@Argument Long id) {
        if (!compteRepository.existsById(id)) {
            return false;
        }
        compteRepository.deleteById(id);
        System.out.println("[GraphQL] deleteCompte -> #" + id);
        return true;
    }
}
