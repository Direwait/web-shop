package org.example.servlet.rewardController;



import org.example.service.DI.DependencyInjector;
import org.example.service.RewardService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/DeleteReward")
public class DeleteRewardServlet extends HttpServlet {
    private final RewardService rewardService = new RewardService();
    private final String INDEX="/ReadRewardServlet";


    @Override
    public void init() throws ServletException{
        try {
            DependencyInjector.inject(rewardService);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String cartId = request.getParameter("id");

        if (cartId != null && !cartId.isEmpty()) {
            try {
                int id = Integer.parseInt(cartId);
                rewardService.getRewardDAOImpl().delete(id);
                    request.setAttribute("message", "Награда успешна удалена.");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный формат ID.");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            request.setAttribute("error", "ID корзины не указан.");
        }
        response.sendRedirect(request.getContextPath() + INDEX);
    }
}