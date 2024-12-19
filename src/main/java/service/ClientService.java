package service;

import DAO.Impl.ClientDAOImpl;
import DI.Inject;

public class ClientService {
    @Inject
    private ClientDAOImpl clientDAOImpl;

    public ClientDAOImpl getClientDAOImpl() {
        return clientDAOImpl;
    }
}
