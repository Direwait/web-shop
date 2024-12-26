package org.example.servlet.clientController;



import org.example.service.ClientService;
import org.example.service.DI.DependencyInjector;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/DeleteClient")
public class DeleteClientServlet extends HttpServlet {
    private final ClientService clientService = new ClientService();
    private final String INDEX="/ReadClientServlet";


    @Override
    public void init() throws ServletException{
        try {
            DependencyInjector.inject(clientService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Извлечение ID клиента из параметров запроса
        String clientId = request.getParameter("id");

        if (clientId != null && !clientId.isEmpty()) {
            try {
                int id = Integer.parseInt(clientId);
                clientService.getClientDAOImpl().delete(id);
                    request.setAttribute("message", "Клиент успешно удален.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID клиента.");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            request.setAttribute("error", "ID клиента не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}

