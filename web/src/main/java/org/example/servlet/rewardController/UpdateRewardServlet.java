package org.example.servlet.rewardController;


import org.example.model.Reward;
import org.example.service.RewardService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/UpdateReward")
public class UpdateRewardServlet extends HttpServlet {
    private RewardService rewardService;
    private static final String INDEX="/ReadRewardServlet";

    @Override
    public void init() throws ServletException {
        super.init();
        WebApplicationContext webContext = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.rewardService = webContext.getBean(RewardService.class);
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
                rewardService.getRewardDAOImpl().update(newReward,id);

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
