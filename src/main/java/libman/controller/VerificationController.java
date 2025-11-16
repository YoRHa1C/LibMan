package libman.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import libman.DAO.ReaderCardDAO;
import libman.model.ReaderCard;
import libman.model.ulti.CardStatus;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Handles Library Staff viewing and verifying PENDING_VERIFICATION ReaderCards. (Steps 8-13)
 */
@WebServlet("/verifyCards")
public class VerificationController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final ReaderCardDAO cardDAO = new ReaderCardDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Step 8 & 9: System updates/shows the Verify Screen to Library Staff
        try {
            List<ReaderCard> pendingCards = cardDAO.findPendingCards();
            request.setAttribute("pendingCards", pendingCards);
            request.getRequestDispatcher("/verifyCards.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Failed to load pending cards: " + e.getMessage());
            request.getRequestDispatcher("/verifyCards.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Step 10: Library Staff verifies the information and confirms
        String cardId = request.getParameter("cardId");
        String action = request.getParameter("action"); // "ACTIVE" or "SUSPENDED" (for Reject)

        if (cardId == null || action == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing card ID or action.");
            return;
        }

        try {
            CardStatus newStatus = CardStatus.valueOf(action.toUpperCase());

            // Step 11, 12, 13: System confirms verification, calls DB, updates ReaderCard
            cardDAO.updateCardStatus(cardId, newStatus);

            String message = (newStatus == CardStatus.ACTIVE)
                    ? "Card ID " + cardId + " successfully VERIFIED."
                    : "Card ID " + cardId + " REJECTED and set to SUSPENDED.";

            request.getSession().setAttribute("verifyMessage", message);

        } catch (SQLException e) {
            e.printStackTrace();
            request.getSession().setAttribute("verifyError", "Database error during verification: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            request.getSession().setAttribute("verifyError", "Invalid action specified: " + action);
        }

        // Redirect back to the GET request to refresh the list (Post-Redirect-Get pattern)
        response.sendRedirect(request.getContextPath() + "/verifyCards");
    }
}
