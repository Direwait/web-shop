package org.example.servlet.rewardClaimController;



import org.example.service.DI.DependencyInjector;
import org.example.service.RewardClaimService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/DeleteRewardClaim")
public class DeleteRewardClaimServlet extends HttpServlet {
    private RewardClaimService rewardClaimService = new RewardClaimService();
    private final String INDEX="/ReadRewardClaimServlet";


    @Override
    public void init() throws ServletException{
        try {
            DependencyInjector.inject(rewardClaimService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String parameter = request.getParameter("id");

        if (parameter != null && !parameter.isEmpty()) {
            try {
                int id = Integer.parseInt(parameter);
                rewardClaimService.getRewardClaimDAOImpl().delete(id);
                    request.setAttribute("message", "Reward claim успешно удален.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID.");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            request.setAttribute("error", "ID rewardclaim не указана.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}