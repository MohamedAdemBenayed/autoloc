package tn.esprit.autolocapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.repository.AgenceRepository;
import tn.esprit.autolocapi.repository.VehiculeRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence getAgenceById(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public List<Agence> getAllAgences() {
        return agenceRepository.findAll();
    }

    @Override
    public void supprimerAgenceById(Long id) {
        agenceRepository.deleteById(id);
    }

    @Transactional
    @Override
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        if (agence.getVehicules() != null && !agence.getVehicules().isEmpty()) {
            for (Vehicule v : agence.getVehicules()) {
                v.setAgence(agence);
            }
        }
        return agenceRepository.save(agence);
    }

    // Partie I - Scénario 4 : agences situées dans une ville donnée
    @Override
    public List<Agence> getAgencesByVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    // Partie II - Scénario 7 : agences dont le nom se termine par une chaîne
    @Override
    public List<Agence> getAgencesByNomSeTerminantPar(String suffixe) {
        return agenceRepository.findByNomEndingWith(suffixe);
    }

    @Override
    public List<Object[]> countVehiculesByAgence() {
        return agenceRepository.countVehiculesByAgence();
    }

    // Scheduler 2
    @Scheduled(fixedDelay = 120000)
    public void suivreNombreAgences() {
        List<Agence> agences = agenceRepository.findAll();
        log.info("[Suivi agences] Nombre total d'agences : {} | Date : {}",
                agences.size(), LocalDateTime.now().format(FORMAT_DATE));
    }
}
