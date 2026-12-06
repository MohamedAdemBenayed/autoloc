package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    List<Vehicule> getAllVehicules();
    void supprimerVehiculeById(Long id);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // ===== Recherches par mots-clés (Spring Data JPA) =====
    // Partie I
    List<Vehicule> getVehiculesByMarque(String marque);
    List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);

    // Partie II
    List<Vehicule> getVehiculesByMarqueContenant(String chaine);
    List<Vehicule> getVehiculesByModeleCommencantPar(String prefixe);

    // Partie III
    List<Vehicule> getVehiculesTarifSuperieurA(BigDecimal tarif);
    List<Vehicule> getVehiculesTarifInferieurA(BigDecimal tarif);
    List<Vehicule> getVehiculesTarifSuperieurOuEgalA(BigDecimal tarif);

    // Partie IV
    List<Vehicule> getVehiculesByMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> getVehiculesByCategorieOuCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);
    List<Vehicule> getVehiculesByMarqueEtTarifInferieurA(String marque, BigDecimal tarif);

    // Partie VI
    List<Vehicule> getVehiculesDisponiblesTriesParTarifCroissant();
    List<Vehicule> getVehiculesTriesParTarifDecroissant();

    // ===== Atelier JPQL =====
    List<Vehicule> getVehiculesByAgence(Long idAgence);
}
