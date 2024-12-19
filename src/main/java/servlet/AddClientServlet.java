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

@WebServlet("/add")
public class AddClientServlet extends HttpServlet {
    private ClientService clientService = new ClientService();

    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(clientService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("попал в пост");
        String id=request.getParameter("id");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String address = request.getParameter("address");
        String mail = request.getParameter("mail");
        String password = request.getParameter("password");
        String points = request.getParameter("points");

        try {
            int pointsValue = Integer.parseInt(points);
            Client newClient = new Client(1, firstName, lastName, address, mail, password, pointsValue);
            clientService.getClientDAOImpl().create(newClient);

            // Устанавливаем статус 200 и возвращаем сообщение
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("Клиент успешно добавлен.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect(request.getContextPath() + "/SaveServlet");
    }
}
