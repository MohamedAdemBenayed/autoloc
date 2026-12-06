package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Agence;

import java.util.List;

public interface IAgenceService {
    Agence ajouterAgence(Agence agence);
    Agence modifierAgence(Agence agence);
    Agence getAgenceById(Long id);
    List<Agence> getAllAgences();
    void supprimerAgenceById(Long id);
    Agence ajouterAgenceEtAffecterVehicules(Agence agence);

    // Partie I - Scénario 4
    List<Agence> getAgencesByVille(String ville);

    // Partie II - Scénario 7
    List<Agence> getAgencesByNomSeTerminantPar(String suffixe);

    // ===== Atelier JPQL =====
    List<Object[]> countVehiculesByAgence();
}
