package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @GetMapping
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }

    @DeleteMapping("/{id}")
    public void supprimerVehiculeById(@PathVariable Long id) {
        vehiculeService.supprimerVehiculeById(id);
    }

    @PutMapping("/{idVehicule}/affecter-equipement/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/{idVehicule}/desaffecter-equipement/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ===== Partie I : Recherches simples =====
    @GetMapping("/recherche/marque")
    public List<Vehicule> getVehiculesByMarque(@RequestParam String marque) {
        return vehiculeService.getVehiculesByMarque(marque);
    }

    @GetMapping("/recherche/categorie")
    public List<Vehicule> getVehiculesByCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }

    // ===== Partie II : Recherches partielles =====
    @GetMapping("/recherche/marque-contient")
    public List<Vehicule> getVehiculesByMarqueContenant(@RequestParam String chaine) {
        return vehiculeService.getVehiculesByMarqueContenant(chaine);
    }

    @GetMapping("/recherche/modele-commence-par")
    public List<Vehicule> getVehiculesByModeleCommencantPar(@RequestParam String prefixe) {
        return vehiculeService.getVehiculesByModeleCommencantPar(prefixe);
    }

    // ===== Partie III : Comparaisons numériques =====
    @GetMapping("/recherche/tarif-superieur")
    public List<Vehicule> getVehiculesTarifSuperieurA(@RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurA(tarif);
    }

    @GetMapping("/recherche/tarif-inferieur")
    public List<Vehicule> getVehiculesTarifInferieurA(@RequestParam(defaultValue = "50") BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifInferieurA(tarif);
    }

    @GetMapping("/recherche/tarif-superieur-ou-egal")
    public List<Vehicule> getVehiculesTarifSuperieurOuEgalA(@RequestParam(defaultValue = "80") BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurOuEgalA(tarif);
    }

    // ===== Partie IV : Combinaison de plusieurs critères =====
    @GetMapping("/recherche/marque-statut")
    public List<Vehicule> getVehiculesByMarqueEtStatut(@RequestParam String marque,
                                                       @RequestParam(defaultValue = "DISPONIBLE") StatutVehicule statut) {
        return vehiculeService.getVehiculesByMarqueEtStatut(marque, statut);
    }

    @GetMapping("/recherche/categorie-ou-categorie")
    public List<Vehicule> getVehiculesByCategorieOuCategorie(@RequestParam(defaultValue = "SUV") CategorieVehicule categorie1,
                                                             @RequestParam(defaultValue = "BERLINE") CategorieVehicule categorie2) {
        return vehiculeService.getVehiculesByCategorieOuCategorie(categorie1, categorie2);
    }

    @GetMapping("/recherche/marque-tarif-inferieur")
    public List<Vehicule> getVehiculesByMarqueEtTarifInferieurA(@RequestParam String marque,
                                                                @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.getVehiculesByMarqueEtTarifInferieurA(marque, tarif);
    }

    // ===== Partie VI : Tri des résultats =====
    @GetMapping("/tri/disponibles-tarif-croissant")
    public List<Vehicule> getVehiculesDisponiblesTriesParTarifCroissant() {
        return vehiculeService.getVehiculesDisponiblesTriesParTarifCroissant();
    }

    @GetMapping("/tri/tarif-decroissant")
    public List<Vehicule> getVehiculesTriesParTarifDecroissant() {
        return vehiculeService.getVehiculesTriesParTarifDecroissant();
    }

    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
}
