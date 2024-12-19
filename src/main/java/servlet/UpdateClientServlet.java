package servlet;

import DI.DependencyInjector;
import model.Client;
import service.ClientService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

//@WebServlet("/SaveServlet")
@WebServlet("/update")
public class UpdateClientServlet extends HttpServlet {
    private ClientService clientService = new ClientService();

    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(clientService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Извлечение параметров из запроса
        String clientId = request.getParameter("id");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String address = request.getParameter("address");
        String mail = request.getParameter("mail");
        String password = request.getParameter("password");
        String points = request.getParameter("points");

        if (clientId != null && !clientId.isEmpty()) {
            try {
                int id = Integer.parseInt(clientId);

                Client clientToUpdate = new Client(id, firstName, lastName, address, mail, password, Integer.parseInt(points));

                try {
                    clientService.getClientDAOImpl().update(clientToUpdate,id);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

                request.setAttribute("message", "Клиент успешно обновлен.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID клиента или баллов.");
            }
        } else {
            request.setAttribute("error", "ID клиента не указан.");
        }

        // Перенаправление на страницу с сообщением об успехе или ошибке
        response.sendRedirect(request.getContextPath() + "/SaveServlet");
    }
}

