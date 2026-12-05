package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceService {
    Maintenance ajouterMaintenance(Maintenance maintenance);
    Maintenance modifierMaintenance(Maintenance maintenance);
    Maintenance getMaintenanceById(Long id);
    List<Maintenance> getAllMaintenances();
    void supprimerMaintenanceById(Long id);

    // Partie V - Scénario 16
    List<Maintenance> getMaintenancesFinEntre(LocalDate dateDebut, LocalDate dateFin);
}
