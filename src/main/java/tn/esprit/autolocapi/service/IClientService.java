package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    Client ajouterClient(Client client);
    Client modifierClient(Client client);
    Client getClientById(Long id);
    List<Client> getAllClients();
    void supprimerClientById(Long id);

    // ===== Atelier JPQL =====
    List<Object[]> countReservationsByClient();

    // ===== Activité DTO - Scénario 1 =====
    ClientResponseDto ajouterClientDto(ClientRequestDto clientRequestDto);
    ClientResponseDto getClientDtoById(Long id);
}
