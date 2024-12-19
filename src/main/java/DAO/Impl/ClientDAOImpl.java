package DAO.Impl;

import DAO.ClientDAO;
import model.Client;
import util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClientDAOImpl implements ClientDAO {
    public static final String CLIENT_ID = "client_id";
    public static final String CLIENT_FIRST_NAME = "client_first_name";
    public static final String CLIENT_LAST_NAME = "client_last_name";
    public static final String CLIENT_MAIL = "client_mail";
    public static final String CLIENT_PASSWORD = "client_password";
    public static final String CLIENT_ADDRESS = "client_address";
    public static final String CLIENT_POINTS = "client_points";
    private static final String SELECT_BY_ID = """
            SELECT * FROM client WHERE client_id = ? ;
            """;
    private static final String SELECT_ALL_CLIENT = """
            SELECT * from client ;
            """;
    private static final String INSERT_INTO_CLIENT = """
            INSERT INTO client(
            client_first_name,
            client_last_name,
            client_mail,
            client_password,
            client_address,
            client_points) VALUES (?,?,?,?,?,?);
            """;
    private static final String UPDATE_CLIENT_BY_ID = """
            UPDATE client SET
            client_first_name = ?,
            client_last_name = ?,
            client_mail = ?,
            client_password = ?,
            client_address = ?,
            client_points = ?
            WHERE client_id = ? ;""";
    private static final String DELETE_CLIENT_BY_ID = """
            DELETE FROM client WHERE client_id = ? ;""";

    @Override
    public Client create(Client client) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INTO_CLIENT)
        ) {
            connection.setAutoCommit(false);
            preparedStatement.setString(1, client.getClientFirstName());
            preparedStatement.setString(2, client.getClientLastName());
            preparedStatement.setString(3, client.getClientMail());
            preparedStatement.setString(4, client.getClientPassword());
            preparedStatement.setString(5, client.getClientAddress());
            preparedStatement.setInt(6, client.getClientPoints());
            preparedStatement.executeUpdate();
            connection.commit();
            return client;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Client getById(int clientId) {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ID);
             //preparedStatement.setInt(1, clientId);
//             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            preparedStatement.setInt(1, clientId);
            ResultSet resultSet = preparedStatement.executeQuery();

            Client client = new Client();
            while (resultSet.next()) {
                client.setClientId(resultSet.getInt(CLIENT_ID));
                client.setClientFirstName(resultSet.getString(CLIENT_FIRST_NAME));
                client.setClientLastName(resultSet.getString(CLIENT_LAST_NAME));
                client.setClientMail(resultSet.getString(CLIENT_MAIL));
                client.setClientPassword(resultSet.getString(CLIENT_PASSWORD));
                client.setClientAddress(resultSet.getString(CLIENT_ADDRESS));
                client.setClientPoints(resultSet.getInt(CLIENT_POINTS));
            }

            return client;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Client> getAll() {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_CLIENT);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            List<Client> clients = new ArrayList<>();
            while (resultSet.next()) {
                Client client = new Client();
                client.setClientId(resultSet.getInt(CLIENT_ID));
                client.setClientFirstName(resultSet.getString(CLIENT_FIRST_NAME));
                client.setClientLastName(resultSet.getString(CLIENT_LAST_NAME));
                client.setClientMail(resultSet.getString(CLIENT_MAIL));
                client.setClientPassword(resultSet.getString(CLIENT_PASSWORD));
                client.setClientAddress(resultSet.getString(CLIENT_ADDRESS));
                client.setClientPoints(resultSet.getInt(CLIENT_POINTS));
                clients.add(client);
            }
            return clients;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Client update(Client client, int clientId) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_CLIENT_BY_ID)
        ) {
            connection.setAutoCommit(false);
            preparedStatement.setString(1, client.getClientFirstName());
            preparedStatement.setString(2, client.getClientLastName());
            preparedStatement.setString(3, client.getClientMail());
            preparedStatement.setString(4, client.getClientPassword());
            preparedStatement.setString(5, client.getClientAddress());
            preparedStatement.setInt(6, client.getClientPoints());
            preparedStatement.setInt(7, clientId);
            preparedStatement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return client;
    }

    @Override
    public Client delete(int clientId) throws SQLException {
        Client client = this.getById(clientId);
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatementClient = connection.prepareStatement(DELETE_CLIENT_BY_ID)
        ) {

            preparedStatementClient.setInt(1, clientId);
            preparedStatementClient.executeUpdate();
            //connection.commit();
            return client;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ClientDAOImpl() {
    }
}