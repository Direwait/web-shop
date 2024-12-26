package org.example.servlet.rewardController;



import org.example.model.Reward;
import org.example.service.DI.DependencyInjector;
import org.example.service.RewardService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;


@WebServlet("/UpdateReward")
public class UpdateRewardServlet extends HttpServlet {
    private final RewardService rewardService = new RewardService();
    private final String INDEX="/ReadRewardServlet";


    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(rewardService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String rewardId = request.getParameter("id");
        String rewardDescription = request.getParameter("rewardDescription");
        String rewardPointsReq = request.getParameter("rewardPointsReq");

        if (rewardDescription != null && !rewardDescription.isEmpty()) {
            try {
                int id = Integer.parseInt(rewardId);
                Reward newReward = new Reward(1, rewardDescription, Integer.parseInt(rewardPointsReq));
                try {
                    rewardService.getRewardDAOImpl().update(newReward,id);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

                request.setAttribute("message", "Награда успешна обновлен.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID клиента или баллов.");
            }
        } else {
            request.setAttribute("error", "ID награды не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}