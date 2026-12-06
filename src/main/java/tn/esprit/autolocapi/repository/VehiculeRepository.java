package tn.esprit.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ===== Partie I : Recherches simples =====
    // Scénario 1 : véhicules ayant une marque précise
    List<Vehicule> findByMarque(String marque);

    // Scénario 2 : véhicules d'une catégorie donnée
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // ===== Partie II : Recherches partielles =====
    // Scénario 5 : véhicules dont la marque contient une chaîne
    List<Vehicule> findByMarqueContaining(String chaine);

    // Scénario 6 : véhicules dont le modèle commence par une chaîne
    List<Vehicule> findByModeleStartingWith(String prefixe);

    // ===== Partie III : Comparaisons numériques =====
    // Scénario 8 : tarif supérieur à une valeur (ex : 100 DT)
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 9 : tarif inférieur à une valeur (ex : 50 DT)
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // Scénario 10 : tarif supérieur ou égal à une valeur (ex : 80 DT)
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // ===== Partie IV : Combinaison de plusieurs critères =====
    // Scénario 11 : marque donnée ET statut donné (DISPONIBLE)
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Scénario 12 : catégorie SUV OU BERLINE
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    // Scénario 13 : marque donnée ET tarif inférieur à une valeur (ex : 100 DT)
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // ===== Partie VI : Tri des résultats =====
    // Scénario 17 : véhicules d'un statut donné (DISPONIBLE) triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // Scénario 18 : tous les véhicules triés par tarif décroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}
