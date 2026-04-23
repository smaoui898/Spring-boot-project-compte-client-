package tn.enis.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import tn.enis.dao.ClientRepository;
import tn.enis.entity.Client;

@Transactional
@Service
public class ClientService {

    private final ClientRepository clientRepository;  

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public void save(Client client) {
        clientRepository.save(client);
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public void delete(String cin) {
        clientRepository.deleteById(cin);
    }

    public Client getById(String cin) {
        Optional<Client> opt = clientRepository.findById(cin);
        return opt.orElse(null);
    }

    public void update(Client client) {
        clientRepository.save(client);
    }

    public List<Client> searchByNom(String query) {
        return clientRepository
                .findByCinContainingIgnoreCaseOrNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(
                        query, query, query);
    }
}