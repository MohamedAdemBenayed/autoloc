package tn.esprit.autolocapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;
import tn.esprit.autolocapi.mapper.ClientMapper;
import tn.esprit.autolocapi.repository.ClientRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public Client ajouterClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client modifierClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client getClientById(Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public void supprimerClientById(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public List<Object[]> countReservationsByClient() {
        return clientRepository.countReservationsByClient();
    }

    // Activité DTO - Scénario 1: ajout d'un client à partir du DTO
    @Override
    public ClientResponseDto ajouterClientDto(ClientRequestDto clientRequestDto) {
        Client client = clientMapper.toEntity(clientRequestDto);
        client.setDateInscription(LocalDate.now());
        Client saved = clientRepository.save(client);
        return clientMapper.toDto(saved);
    }

    // Activité DTO - Scénario 1: consultation d'un client
    @Override
    public ClientResponseDto getClientDtoById(Long id) {
        return clientRepository.findById(id)
                .map(clientMapper::toDto)
                .orElse(null);
    }
}
