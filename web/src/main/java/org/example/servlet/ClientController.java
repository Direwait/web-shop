package org.example.servlet;

import jakarta.validation.Valid;
import org.example.model.Client;
import org.example.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RequestMapping("/clients")
@Controller
public class ClientController {
    @Autowired
    private ClientService clientService;

    @RequestMapping("/readClient")
    public String displayList(Model model) {
        refreshList(model);
        return "client/client-list";
    }
    private void refreshList(Model model) {
        List<Client> list = clientService.getClientDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }

    @GetMapping("/readClient/create")
    public String create(@Valid @ModelAttribute("client") Client client) throws SQLException {
        clientService.getClientDAOImpl().create(client);
        return "client/client-list";
    }
    @PostMapping
    public String createClient(Model model){
        model.addAttribute("client", new Client());
        return "client/create";
    }

    @PostMapping("/readClient/edit/{id}")
    public String update(@Valid @ModelAttribute("cart") Client client, @PathVariable("id") int id) {
        clientService.getClientDAOImpl().update(client,id);
        return "client/client-list";
    }

    @GetMapping("/readClient/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Client client = clientService.getClientDAOImpl().getById(id);
        model.addAttribute("client", client);
        return "client/edit";
    }
    @PostMapping("readCart/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        clientService.getClientDAOImpl().delete(id);
        return "client/client-list";
    }
}
