package libman.controller;

import libman.DAO.ReaderCardDAO;

import java.io.IOException;
import java.util.Date;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import libman.model.Reader;
import libman.model.ReaderCard;
import libman.model.ulti.CardStatus;

/**
 * Handles reader registration: collects data, validates, and saves unverified card model. (Steps 1-7)
 */
@WebServlet("/register")
public class RegistrationController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final ReaderCardDAO cardDAO = new ReaderCardDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Step 2 & 3: System calls/shows the Register Screen
        request.getRequestDispatcher("/registerReader.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Step 4: Reader inputs information
        String fullName = request.getParameter("fullName");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        try {
            // Step 5: System checks the information (Basic validation)
            if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty() || fullName == null || fullName.trim().isEmpty()) {
                throw new IllegalArgumentException("Required fields cannot be empty.");
            }

            // Create the Reader object
            Reader newReader = new Reader();
            newReader.setAccountID(UUID.randomUUID().toString());
            newReader.setFullName(fullName);
            newReader.setUsername(username);
            newReader.setPassword(password); // **NOTE:** Should be hashed in a real application
            newReader.setEmail(email);
            newReader.setPhone(phone);
            newReader.setAddress(address);
            newReader.setRole(Reader.RoleType.READER);
            newReader.setTrustScore(100.0);
            newReader.setFinesOutstanding(0.0);

            // Create the ReaderCard object
            ReaderCard newCard = new ReaderCard();
            newCard.setCardID(UUID.randomUUID().toString());
            newCard.setReader(newReader);
            newCard.setRegistrationDate(new Date());
            // Step 7: System saves an unverified model of Reader Card
            newCard.setStatus(CardStatus.PENDING_VERIFICATION);

            // Step 6 & 7: System calls ReaderCardDB to create new model and save to database
            cardDAO.saveReaderAndCard(newReader, newCard);

            // Success: Set message in session and redirect to the main index page
            request.getSession().setAttribute("successMessage", "Registration submitted successfully! Please return later to check verification status.");
            response.sendRedirect(request.getContextPath() + "/index.jsp");

        } catch (IllegalArgumentException e) {
            request.setAttribute("error", "Validation Error: " + e.getMessage());
            // Error: Forward back to the registration screen
            request.getRequestDispatcher("/registerReader.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Registration failed: " + e.getMessage());
            // Error: Forward back to the registration screen
            request.getRequestDispatcher("/registerReader.jsp").forward(request, response);
        }
    }
}