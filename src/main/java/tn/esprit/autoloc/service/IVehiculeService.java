package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IVehiculeService {
    Vehicule save(Vehicule vehicule);
    List<Vehicule> findAll();
    Optional<Vehicule> findById(Long id);
    Vehicule update(Long id, Vehicule vehicule);
    void deleteById(Long id);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Atelier Keywords
    List<Vehicule> getByMarque(String marque);                                 // Scénario 1
    List<Vehicule> getByMarqueContenant(String chaine);                        // Scénario 5
    List<Vehicule> getByTarifSuperieur(BigDecimal tarif);                      // Scénario 8
    List<Vehicule> getByMarqueEtStatut(String marque, StatutVehicule statut);  // Scénario 11
    List<Vehicule> getDisponiblesTriesParTarif();                              // Scénario 17
}