package tn.enis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.persistence.Transient;
import jakarta.transaction.Transactional;
import tn.enis.dao.ClientRepository;
import tn.enis.dao.CompteDao;
import tn.enis.dao.CompteRepository;
import tn.enis.entity.Client;
import tn.enis.entity.Compte;

@SpringBootApplication
//@ComponentScan(basePackages = {"com.sparky.solaire"})
public class FirstSpringBootApplication implements CommandLineRunner {
	
	@Autowired
	private CompteRepository compteRepository;
	
	@Autowired
	private ClientRepository clientRepository;

	public static void main(String[] args) {
		SpringApplication.run(FirstSpringBootApplication.class, args);
	}

	@Transactional // commit
	@Override
	public void run(String... args) throws Exception {
		
		Client clt1 = new Client("053", "Mnif", "Ahmed", null);
		clientRepository.save(clt1);
		Client clt2 = new Client("087", "Siala", "Mariam", null);
		clientRepository.save(clt2);
	
		Compte c1 = new Compte(100, clt1);
		compteRepository.save(c1);
		Compte c2 = new Compte(250, clt2);
		compteRepository.save(c2);
		Compte c3 = new Compte(1000, clt2);
		compteRepository.save(c3);

	}

}
