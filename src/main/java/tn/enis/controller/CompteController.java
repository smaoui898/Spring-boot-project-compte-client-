package tn.enis.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import tn.enis.entity.Client;
import tn.enis.entity.Compte;
import tn.enis.service.ClientService;
import tn.enis.service.CompteService;

@Controller
@RequestMapping("/comptes")
public class CompteController {

    private final CompteService compteService;
    private final ClientService clientService;

    public CompteController(CompteService compteService, ClientService clientService) {
        this.compteService = compteService;
        this.clientService = clientService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("comptes", compteService.findAll());
        model.addAttribute("clients", clientService.findAll());
        model.addAttribute("compte", new Compte());
        return "comptes/index";
    }

    @PostMapping("/save")
    public String save(@RequestParam float solde,
                       @RequestParam String clientCin) {
        Client client = clientService.getById(clientCin);
        if (client == null) {
            return "redirect:/comptes?error=clientNotFound";
        }
        compteService.save(new Compte(solde, client));
        return "redirect:/comptes";
    }

    @GetMapping("/edit")
    public String edit(@RequestParam Integer rib, Model model) {
        model.addAttribute("compte", compteService.getById(rib));
        model.addAttribute("comptes", compteService.findAll());
        model.addAttribute("clients", clientService.findAll());
        return "comptes/index";
    }

    @PostMapping("/update")
    public String update(@RequestParam Integer rib,
                         @RequestParam float solde,
                         @RequestParam String clientCin) {
        Client client = clientService.getById(clientCin);
        Compte compte = compteService.getById(rib);
        compte.setSolde(solde);       // ✅ @Setter de Lombok
        compte.setClient(client);     // ✅
        compteService.update(compte);
        return "redirect:/comptes";
    }

    @PostMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Integer rib) {
        try {
            compteService.delete(rib);
            return "ok";
        } catch (Exception e) {
            return "error";
        }
    }

    @GetMapping("/all-json")
    @ResponseBody
    public List<Compte> findAllJson() {
        return compteService.findAll();
    }
}