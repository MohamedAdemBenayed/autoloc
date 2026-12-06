package tn.esprit.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocapi.domain.Agence;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // Partie I - Scénario 4 : agences situées dans une ville donnée
    List<Agence> findByVille(String ville);

    // Partie II - Scénario 7 : agences dont le nom se termine par une chaîne
    List<Agence> findByNomEndingWith(String suffixe);

    @Query("SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v " +
           "GROUP BY a.idAgence, a.nom ORDER BY a.idAgence")
    List<Object[]> countVehiculesByAgence();
}
