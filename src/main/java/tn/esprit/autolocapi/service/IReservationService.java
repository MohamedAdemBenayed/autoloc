package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    Reservation modifierReservation(Reservation reservation);
    Reservation getReservationById(Long id);
    List<Reservation> getAllReservations();
    void supprimerReservationById(Long id);

    // Partie V - Scénarios 14 et 15
    List<Reservation> getReservationsDebutApres(LocalDate date);
    List<Reservation> getReservationsFinAvant(LocalDate date);

    // ===== Atelier JPQL =====
    List<Reservation> getReservationsByClient(Long idClient);

    // ===== Activité DTO - Scénario 2 =====
    List<ReservationResponseDto> getAllReservationsDto();
    List<ReservationResponseDto> getReservationsDtoByClient(Long idClient);
}
