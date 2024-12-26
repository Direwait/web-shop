package org.example.service;

import org.example.DAO.Impl.ClientDAOImpl;
import org.example.service.DI.Inject;

public class ClientService {
    @Inject
    private ClientDAOImpl clientDAOImpl;

    public ClientDAOImpl getClientDAOImpl() {
        return clientDAOImpl;
    }
}
