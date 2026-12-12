package tn.esprit.autolocapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.mapper.ReservationMapper;
import tn.esprit.autolocapi.repository.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public void supprimerReservationById(Long id) {
        reservationRepository.deleteById(id);
    }

    // Partie V - Scénario 14 : date de début postérieure à une date donnée
    @Override
    public List<Reservation> getReservationsDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    // Partie V - Scénario 15 : date de fin antérieure à une date donnée
    @Override
    public List<Reservation> getReservationsFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }

    @Override
    public List<Reservation> getReservationsByClient(Long idClient) {
        return reservationRepository.getReservationsByClient(idClient);
    }

    // Activité DTO - Scénario 2: toutes les réservations
    @Override
    public List<ReservationResponseDto> getAllReservationsDto() {
        return reservationMapper.toDtoList(reservationRepository.findAll());
    }

    // Activité DTO - Scénario 2: réservations d'un client
    @Override
    public List<ReservationResponseDto> getReservationsDtoByClient(Long idClient) {
        return reservationMapper.toDtoList(reservationRepository.getReservationsByClient(idClient));
    }
}
