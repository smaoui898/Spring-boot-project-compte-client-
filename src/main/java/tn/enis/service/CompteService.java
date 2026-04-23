package tn.enis.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import tn.enis.dao.CompteRepository;
import tn.enis.entity.Compte;

@Transactional
@Service
public class CompteService {

    private final CompteRepository compteRepository;  // ✅ plus de = null

    public CompteService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    public void save(Compte compte) {
        compteRepository.save(compte);
    }

    public List<Compte> findAll() {
        return compteRepository.findAll();
    }

    public void delete(Integer rib) {
        compteRepository.deleteById(rib);
    }

    public Compte getById(Integer rib) {
        Optional<Compte> opt = compteRepository.findById(rib);
        return opt.orElse(null);
    }

    public void update(Compte compte) {
        compteRepository.save(compte);
    }
}