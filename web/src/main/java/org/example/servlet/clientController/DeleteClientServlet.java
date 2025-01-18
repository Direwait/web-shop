package org.example.servlet.clientController;


import lombok.Setter;
import org.example.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Setter
@Component
@WebServlet("/DeleteClient")
public class DeleteClientServlet extends HttpServlet {
    @Autowired
    private ClientService clientService;
    private static final String INDEX="/ReadClientServlet";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.clientService = webContext.getBean(ClientService.class);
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

