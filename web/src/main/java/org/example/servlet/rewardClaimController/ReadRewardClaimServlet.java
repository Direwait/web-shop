package org.example.servlet.rewardClaimController;


import org.example.model.RewardClaim;
import org.example.service.RewardClaimService;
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

@WebServlet("/ReadRewardClaimServlet")
public class ReadRewardClaimServlet extends HttpServlet {
    private RewardClaimService rewardClaimService;
    private static final String INDEX = "/WEB-INF/view/rewardclaim-list.jsp";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.rewardClaimService = webContext.getBean(RewardClaimService.class);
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
        List<RewardClaim> rewardClaims = rewardClaimService.getRewardClaimDAOImpl().getAll();
        request.setAttribute("listUser", rewardClaims);
    }
}