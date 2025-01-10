package org.example.servlet.rewardClaimController;



import org.example.model.RewardClaim;
import org.example.service.DI.DependencyInjector;
import org.example.service.RewardClaimService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/AddRewardClaim")
public class AddRewardClaimServlet extends HttpServlet {
    private final RewardClaimService rewardClaimService = new RewardClaimService();
    private final String INDEX="/ReadRewardClaimServlet";


    @Override
    public void init() throws ServletException {
        try {
            DependencyInjector.inject(rewardClaimService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String transactionIdStr = request.getParameter("id");
        String clientId = request.getParameter("clientId");
        String rewardId = request.getParameter("rewardId");
        String rewardClaimDate = request.getParameter("rewardClaimDate");

        try {
            //int transactionId = Integer.parseInt(transactionIdStr);
            int clientIdValue = Integer.parseInt(clientId);
            int rewardIdValue = Integer.parseInt(rewardId);
            Date rewardClaimDateValue = Date.valueOf(rewardClaimDate); // Убедитесь, что дата в правильном формате

            RewardClaim rewardClaim = RewardClaim.builder()
                    .rewardClaimId(1)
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