package org.example.servlet.clientController;



import org.example.service.ClientService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/DeleteClient")
public class DeleteClientServlet extends HttpServlet {
    private ClientService clientService;
    private static final String INDEX="/ReadClientServlet";


    @Override
    public void init() throws ServletException{
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        this.clientService = context.getBean(ClientService.class);
    }
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String clientId = request.getParameter("id");

        if (clientId != null && !clientId.isEmpty()) {
            try {
                int id = Integer.parseInt(clientId);
                clientService.getClientDAOImpl().delete(id);
                    request.setAttribute("message", "Клиент успешно удален.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID клиента.");
            }
        } else {
            request.setAttribute("error", "ID клиента не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}

