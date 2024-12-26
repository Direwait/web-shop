package org.example.DAO;

import org.example.model.Client;

import java.sql.SQLException;
import java.util.List;

public interface ClientDAO {
    Client create(Client client) throws SQLException;

    Client getById(int clientId);

    List<Client> getAll();

    Client update(Client client, int clientId) throws SQLException;

    Client delete(int clientId) throws SQLException;
}
