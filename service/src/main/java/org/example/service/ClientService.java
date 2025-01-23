package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.ClientDAOImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Getter
@Service
public class ClientService {
    @Autowired
    private ClientDAOImpl clientDAOImpl;

    public void getALL(){
        clientDAOImpl.getAll();
    }
}
