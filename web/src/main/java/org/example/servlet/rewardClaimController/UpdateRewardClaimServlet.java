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


@WebServlet("/UpdateRewardClaim")
public class UpdateRewardClaimServlet extends HttpServlet {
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

        String id = request.getParameter("id");
        String clientId = request.getParameter("clientId");
        String rewardId = request.getParameter("rewardId");
        String rewardClaimDate = request.getParameter("rewardClaimDate");

        if (rewardId != null && !rewardId.isEmpty()) {
            try {
                int idValue = Integer.parseInt(id);
                int clientIdValue = Integer.parseInt(clientId);
                int rewardIdValue = Integer.parseInt(rewardId);
                Date rewardClaimDateValue = Date.valueOf(rewardClaimDate); // Убедитесь, что дата в правильном формате

                RewardClaim rewardClaim = RewardClaim.builder()
                        .rewardClaimId(idValue)
                        .clientId(clientIdValue)
                        .rewardId(rewardIdValue)
                        .rewardClaimDate(rewardClaimDateValue)
                        .build();
                rewardClaimService.getRewardClaimDAOImpl().update(rewardClaim, idValue);

                request.setAttribute("message", "reward claim успешно обновлена.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID reward claim.");
            }
        } else {
            request.setAttribute("error", "ID reward claim не указан.");
        }

        response.sendRedirect(request.getContextPath() + INDEX);
    }
}