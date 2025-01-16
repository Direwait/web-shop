package org.example.controller;

import org.example.service.ClientService;

public class ClientController {
    private final ClientService clientService;

    public void printClientInfo() {
        clientService.getALL();
    }

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }
}
