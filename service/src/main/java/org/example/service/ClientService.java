package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.ClientDAOImpl;

@Getter
public class ClientService {

    private ClientDAOImpl clientDAOImpl;

    public ClientService (ClientDAOImpl clientDAO) {
        this.clientDAOImpl = clientDAO;
    }
    public ClientService() {
    }

    public void getALL(){
        clientDAOImpl.getAll();
    }
}
