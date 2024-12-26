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

@WebServlet("/AddReward")
public class AddRewardServlet extends HttpServlet {
    private RewardService rewardService = new RewardService();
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
        String id=request.getParameter("id");
        String rewardDescription = request.getParameter("rewardDescription");
        String rewardPointsReq = request.getParameter("rewardPointsReq");

        try {
            Reward newOrder = new Reward(1,rewardDescription,Integer.parseInt(rewardPointsReq));
            rewardService.getRewardDAOImpl().create(newOrder);

            response.setStatus(HttpServletResponse.SC_OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}
