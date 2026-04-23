package tn.enis.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import tn.enis.dto.ClientAutocompleteDto;
import tn.enis.entity.Client;
import tn.enis.service.ClientService;

@Controller
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("clients", clientService.findAll());
        model.addAttribute("client", new Client());
        return "clients/index";
    }

    @PostMapping("/save")
    public String save(Client client) {
        clientService.save(client);
        return "redirect:/clients";
    }

    @GetMapping("/edit")
    public String edit(@RequestParam String cin, Model model) {
        model.addAttribute("client", clientService.getById(cin));
        model.addAttribute("clients", clientService.findAll());
        return "clients/index";
    }

    @PostMapping("/update")
    public String update(Client client) {
        clientService.update(client);
        return "redirect:/clients";
    }

    @PostMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam String cin) {
        try {
            clientService.delete(cin);
            return "ok";
        } catch (Exception e) {
            return "error";
        }
    }

    @GetMapping("/autocomplete")
    @ResponseBody
    public List<ClientAutocompleteDto> autocomplete(@RequestParam String term) {
        return clientService.searchByNom(term)
                .stream()
                .map(c -> {
                    String label = c.getNom() + " " + c.getPrenom() + " (" + c.getCin() + ")";
                    return new ClientAutocompleteDto(label, label, c.getCin());
                })
                .collect(Collectors.toList());
    }
}