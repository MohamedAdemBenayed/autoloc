package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.service.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    @PostMapping
    public Agence ajouterAgence(@RequestBody Agence agence) {
        return agenceService.ajouterAgence(agence);
    }

    @PutMapping
    public Agence modifierAgence(@RequestBody Agence agence) {
        return agenceService.modifierAgence(agence);
    }

    @GetMapping("/{id}")
    public Agence getAgenceById(@PathVariable Long id) {
        return agenceService.getAgenceById(id);
    }

    @GetMapping
    public List<Agence> getAllAgences() {
        return agenceService.getAllAgences();
    }

    @DeleteMapping("/{id}")
    public void supprimerAgenceById(@PathVariable Long id) {
        agenceService.supprimerAgenceById(id);
    }

    @PostMapping("/ajouterAgenceEtAffecterVehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody Agence agence) {
        return agenceService.ajouterAgenceEtAffecterVehicules(agence);
    }

    // Partie I - Scénario 4
    @GetMapping("/recherche/ville")
    public List<Agence> getAgencesByVille(@RequestParam String ville) {
        return agenceService.getAgencesByVille(ville);
    }

    // Partie II - Scénario 7
    @GetMapping("/recherche/nom-termine-par")
    public List<Agence> getAgencesByNomSeTerminantPar(@RequestParam String suffixe) {
        return agenceService.getAgencesByNomSeTerminantPar(suffixe);
    }

    @GetMapping("/count-vehicules")
    public List<Object[]> countVehiculesByAgence() {
        return agenceService.countVehiculesByAgence();
    }
}
