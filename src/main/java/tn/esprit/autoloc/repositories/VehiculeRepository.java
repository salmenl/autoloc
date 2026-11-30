package tn.esprit.autoloc.repositories;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Scénario 1 : véhicules d'une marque précise
    List<Vehicule> findByMarque(String marque);

    // Scénario 5 : marque contient une chaîne
    List<Vehicule> findByMarqueContainingIgnoreCase(String chaine);

    // Scénario 8 : tarif supérieur à une valeur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 11 : marque ET statut
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Scénario 17 : par statut, triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
}