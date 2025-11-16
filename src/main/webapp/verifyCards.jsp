<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="libman.model.ReaderCard" %>
<!DOCTYPE html>
<html>
<head>
    <title>Staff Verification</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f8fb; color: #333366; margin: 20px; }
        .container { max-width: 900px; margin: 0 auto; background-color: #ffffff; padding: 30px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1); }
        h2 { color: #003366; border-bottom: 2px solid #004a99; padding-bottom: 10px; margin-bottom: 20px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }
        th { background-color: #e0e6f8; color: #003366; }
        .action-form { display: inline; margin-right: 5px; }
        .btn-verify { background-color: #4CAF50; color: white; border: none; padding: 8px 12px; border-radius: 4px; cursor: pointer; }
        .btn-reject { background-color: #f44336; color: white; border: none; padding: 8px 12px; border-radius: 4px; cursor: pointer; }
        .message { padding: 10px; margin-top: 15px; border-radius: 4px; }
        .success { background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .error { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Reader Card Verification (Library Staff)</h2>

        <%-- Display session messages --%>
        <%
            String msg = (String) session.getAttribute("verifyMessage");
            String err = (String) session.getAttribute("verifyError");
            if (msg != null) {
        %>
            <p class="message success"><%= msg %></p>
        <%
            session.removeAttribute("verifyMessage");
            }
            if (err != null) {
        %>
            <p class="message error"><%= err %></p>
        <%
            session.removeAttribute("verifyError");
            }
        %>

        <% List<ReaderCard> pendingCards = (List<ReaderCard>) request.getAttribute("pendingCards"); %>

        <% if (pendingCards == null || pendingCards.isEmpty()) { %>
            <p>No pending reader card registrations require verification.</p>
        <% } else { %>
            <table>
                <thead>
                    <tr>
                        <th>Card ID</th>
                        <th>Reader Name</th>
                        <th>Email</th>
                        <th>Phone</th>
                        <th>Registration Date</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (ReaderCard card : pendingCards) { %>
                        <tr>
                            <td><%= card.getCardID() %></td>
                            <td><%= card.getReader().getFullName() %></td>
                            <td><%= card.getReader().getEmail() %></td>
                            <td><%= card.getReader().getPhone() %></td>
                            <td><%= card.getRegistrationDate() %></td>
                            <td>
                                <!-- Step 10: Staff confirms verification -->
                                <form action="<%= request.getContextPath() %>/verifyCards" method="post" class="action-form">
                                    <input type="hidden" name="cardId" value="<%= card.getCardID() %>">
                                    <input type="hidden" name="action" value="ACTIVE">
                                    <button type="submit" class="btn-verify">Verify (Active)</button>
                                </form>
                                <form action="<%= request.getContextPath() %>/verifyCards" method="post" class="action-form">
                                    <input type="hidden" name="cardId" value="<%= card.getCardID() %>">
                                    <input type="hidden" name="action" value="SUSPENDED">
                                    <button type="submit" class="btn-reject">Reject (Suspend)</button>
                                </form>
                            </td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        <% } %>
    </div>
</body>
</html>