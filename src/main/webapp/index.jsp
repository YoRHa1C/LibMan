<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>LibMan System Home</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #e9f0f9;
            color: #333366;
            margin: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }
        .container {
            text-align: center;
            max-width: 700px;
            background-color: #ffffff;
            padding: 50px;
            border-radius: 12px;
            box-shadow: 0 10px 20px rgba(0, 0, 0, 0.1);
        }
        h1 {
            color: #003366;
            margin-bottom: 10px;
            font-size: 2.5em;
        }
        p {
            color: #555555;
            margin-bottom: 40px;
            font-size: 1.1em;
        }
        .button-group {
            display: flex;
            gap: 20px;
            justify-content: center;
        }
        .nav-button {
            background-color: #004A99;
            color: white;
            padding: 15px 30px;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-size: 18px;
            text-decoration: none; /* For the <a> tag */
            transition: background-color 0.3s, transform 0.1s;
            flex-grow: 1;
        }
        .nav-button:hover {
            background-color: #003366;
            transform: translateY(-2px);
        }
        .nav-button.staff {
             background-color: #4CAF50; /* Green for staff action */
        }
        .nav-button.staff:hover {
            background-color: #38763a;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Welcome to the LibMan System</h1>
        <p>Please select your entry point:</p>

        <div class="button-group">
            <!-- Button 1: Reader Registration (Links directly to the JSP page) -->
            <a href="registerReader.jsp" class="nav-button">
                Register for a Reader Card
            </a>

            <!-- Button 2: Staff Verification (Links directly to the JSP page) -->
            <a href="verifyCards.jsp" class="nav-button staff">
                Staff Card Verification
            </a>
        </div>
    </div>
</body>
</html>