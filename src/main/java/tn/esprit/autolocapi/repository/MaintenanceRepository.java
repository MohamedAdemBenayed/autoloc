package tn.esprit.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocapi.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    // Partie V - Scénario 16 : maintenances dont la date de fin est comprise entre deux dates
    List<Maintenance> findByDateFinBetween(LocalDate dateDebut, LocalDate dateFin);
}
