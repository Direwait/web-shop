package org.example.servlet.rewardClaimController;



import org.example.model.RewardClaim;
import org.example.service.RewardClaimService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/AddRewardClaim")
public class AddRewardClaimServlet extends HttpServlet {
    private RewardClaimService rewardClaimService;
    private static final String INDEX="/ReadRewardClaimServlet";


    @Override
    public void init() throws ServletException {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        this.rewardClaimService = context.getBean(RewardClaimService.class);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String clientId = request.getParameter("clientId");
        String rewardId = request.getParameter("rewardId");
        String rewardClaimDate = request.getParameter("rewardClaimDate");

        try {
            int clientIdValue = Integer.parseInt(clientId);
            int rewardIdValue = Integer.parseInt(rewardId);
            Date rewardClaimDateValue = Date.valueOf(rewardClaimDate);

            RewardClaim rewardClaim = RewardClaim.builder()
                    .clientId(clientIdValue)
                    .rewardId(rewardIdValue)
                    .rewardClaimDate(rewardClaimDateValue)
                    .build();
            rewardClaimService.getRewardClaimDAOImpl().create(rewardClaim);
            response.setStatus(HttpServletResponse.SC_OK);

            response.getWriter().write("Транзакция успешно добавлена.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}