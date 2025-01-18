package org.example.servlet.clientController;


import lombok.Setter;
import org.example.model.Client;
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
@WebServlet("/AddClient")
public class AddClientServlet extends HttpServlet {
    @Autowired
    private ClientService clientService;
    private static final String INDEX="/ReadClientServlet";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.clientService = webContext.getBean(ClientService.class);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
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

            response.setStatus(HttpServletResponse.SC_OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
