package org.example.servlet.clientController;

import lombok.Setter;
import org.example.model.Client;
import org.example.service.ClientService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Setter
@WebServlet("/UpdateClient")
public class UpdateClientServlet extends HttpServlet {
    private ClientService clientService;
    private static final String INDEX="/ReadClientServlet";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.clientService = webContext.getBean(ClientService.class);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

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

                clientService.getClientDAOImpl().update(clientToUpdate,id);

                request.setAttribute("message", "Клиент успешно обновлен.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID клиента или баллов.");
            }
        } else {
            request.setAttribute("error", "ID клиента не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
