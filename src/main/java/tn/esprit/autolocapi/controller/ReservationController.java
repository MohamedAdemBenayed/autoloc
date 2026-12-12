package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.service.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    @PostMapping
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @PutMapping
    public Reservation modifierReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @GetMapping("/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    // Activité DTO - Scénario 2
    @GetMapping
    public List<ReservationResponseDto> getAllReservations() {
        return reservationService.getAllReservationsDto();
    }

    @DeleteMapping("/{id}")
    public void supprimerReservationById(@PathVariable Long id) {
        reservationService.supprimerReservationById(id);
    }

    // Partie V - Scénario 14 (format date : yyyy-MM-dd)
    @GetMapping("/recherche/debut-apres")
    public List<Reservation> getReservationsDebutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsDebutApres(date);
    }

    // Partie V - Scénario 15 (format date : yyyy-MM-dd)
    @GetMapping("/recherche/fin-avant")
    public List<Reservation> getReservationsFinAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsFinAvant(date);
    }

    // Activité DTO - Scénario 2
    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsDtoByClient(idClient);
    }
}
