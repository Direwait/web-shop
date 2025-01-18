package org.example.servlet.clientController;


import lombok.Setter;
import org.example.model.Client;
import org.example.service.ClientService;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@Setter
@Component
@WebServlet("/ReadClientServlet")
public class ReadClientServlet extends HttpServlet {
    private ClientService clientService;
    private static final String INDEX = "/WEB-INF/view/client-list.jsp";


    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.clientService = webContext.getBean(ClientService.class);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        displayList(request, response);
    }

    private void displayList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        refreshList(request);
        RequestDispatcher dispatcher = request.getRequestDispatcher(INDEX);
        dispatcher.forward(request, response);
    }

    private void refreshList(HttpServletRequest request) {
        List<Client> clients = clientService.getClientDAOImpl().getAll();
        request.setAttribute("listUser", clients);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }
}