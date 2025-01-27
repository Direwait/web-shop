package org.example.servlet;


import org.example.model.Client;
import org.example.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.SQLException;
import java.util.List;

@RequestMapping("/client")
@Controller
public class ClientController {
    @Autowired
    private ClientService clientService;

    @RequestMapping("/read")
    public String displayList(Model model) {
        refreshList(model);
        return "client/client-list";
    }
    private void refreshList(Model model) {
        List<Client> list = clientService.getClientDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }

    @GetMapping("/create")
    public String create(Model model){
        Client client = new Client();
        model.addAttribute("client", client);
        return "client/create";
    }

    @PostMapping("/create")
    public String createClient(@Valid @ModelAttribute("client")  Client client, BindingResult bindingResult) throws SQLException {
        if(bindingResult.hasFieldErrors()) {
            return "client/create";
        }
        clientService.getClientDAOImpl().create(client);
        return "redirect:read";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("client") Client client, BindingResult bindingResult, @PathVariable("id") int id) {
        if(bindingResult.hasFieldErrors()) {
            return "client/edit";
        }
        clientService.getClientDAOImpl().update(client,id);
        return "redirect:/client/read";
    }

    @GetMapping("/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Client client = clientService.getClientDAOImpl().getById(id);
        model.addAttribute("client", client);
        return "client/edit";
    }
    @PostMapping("/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        clientService.getClientDAOImpl().delete(id);
        return "redirect:/client/read";
    }
}
