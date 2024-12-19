package servlet;

import DI.DependencyInjector;
import model.Client;
import service.ClientService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SaveServlet")
public class SaveServlet extends HttpServlet {
    private ClientService clientService = new ClientService();
    private static final String INDEX = "/WEB-INF/view/user-list.jsp";

    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(clientService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        displayClients(request, response);
    }

    private void handleAdd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String mail = request.getParameter("mail");
        String address = request.getParameter("address");
        String password = request.getParameter("password");
        int points = Integer.parseInt(request.getParameter("points"));
        Client client = new Client(1,firstName, lastName,mail,password,address,points);

        try {
            clientService.getClientDAOImpl().create(client);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        refreshClientList(request);
        RequestDispatcher dispatcher = request.getRequestDispatcher(INDEX);
        dispatcher.include(request, response);
    }

    private void displayClients(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        refreshClientList(request);
        RequestDispatcher dispatcher = request.getRequestDispatcher(INDEX);
        dispatcher.forward(request, response);
    }

    private void refreshClientList(HttpServletRequest request) {
        List<Client> clients = clientService.getClientDAOImpl().getAll();
        request.setAttribute("listUser", clients);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }
}