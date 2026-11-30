package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("vehicule")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.save(vehicule);
    }

    @PutMapping("/update/{id}")
    public Vehicule modifierVehicule(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @GetMapping
    public List<Vehicule> getall() {
        return vehiculeService.findAll();
    }

    @GetMapping("/getById/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.findById(id).orElse(null);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ===== Atelier Keywords =====

    // Scénario 1
    @GetMapping("/marque/{marque}")
    public List<Vehicule> getByMarque(@PathVariable String marque) {
        return vehiculeService.getByMarque(marque);
    }

    // Scénario 5
    @GetMapping("/marque-contient")
    public List<Vehicule> getByMarqueContenant(@RequestParam String chaine) {
        return vehiculeService.getByMarqueContenant(chaine);
    }

    // Scénario 8
    @GetMapping("/tarif-superieur")
    public List<Vehicule> getByTarifSuperieur(@RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.getByTarifSuperieur(tarif);
    }

    // Scénario 11
    @GetMapping("/marque-statut")
    public List<Vehicule> getByMarqueEtStatut(@RequestParam String marque,
                                              @RequestParam StatutVehicule statut) {
        return vehiculeService.getByMarqueEtStatut(marque, statut);
    }

    // Scénario 17
    @GetMapping("/disponibles-tries")
    public List<Vehicule> getDisponiblesTriesParTarif() {
        return vehiculeService.getDisponiblesTriesParTarif();
    }
}