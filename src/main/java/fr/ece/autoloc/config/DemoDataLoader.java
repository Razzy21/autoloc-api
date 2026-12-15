package fr.ece.autoloc.config;

import fr.ece.autoloc.domain.CategorieVehicule;
import fr.ece.autoloc.domain.StatutVehicule;
import fr.ece.autoloc.domain.Vehicule;
import fr.ece.autoloc.repository.VehiculeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.math.BigDecimal;

@Configuration
@Profile("dev")
public class DemoDataLoader {

    @Bean
    CommandLineRunner loadDemoVehicules(VehiculeRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            repository.save(createVehicule("AB-123-CD", "Renault", "Clio",
                    CategorieVehicule.CITADINE, "35.00"));
            repository.save(createVehicule("EF-456-GH", "Peugeot", "508",
                    CategorieVehicule.BERLINE, "60.00"));
            repository.save(createVehicule("IJ-789-KL", "Dacia", "Duster",
                    CategorieVehicule.SUV, "50.00"));
        };
    }

    private Vehicule createVehicule(String immatriculation, String marque, String modele,
                                    CategorieVehicule categorie, String tarif) {
        Vehicule v = new Vehicule();
        v.setImmatriculation(immatriculation);
        v.setMarque(marque);
        v.setModele(modele);
        v.setCategorie(categorie);
        v.setTarifJournalier(new BigDecimal(tarif));
        v.setStatut(StatutVehicule.DISPONIBLE);
        return v;
    }
}