<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Error</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f8d7da;
            color: #721c24;
            padding: 30px;
        }
        .error-container {
            max-width: 500px;
            margin: 50px auto;
            background: #f8d7da;
            border: 1px solid #f5c6cb;
            border-radius: 8px;
            padding: 20px;
            text-align: center;
        }
        h1 {
            font-size: 22px;
            margin-bottom: 10px;
        }
        p {
            font-size: 16px;
        }
        a {
            display: inline-block;
            margin-top: 15px;
            padding: 8px 15px;
            background-color: #721c24;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }
        a:hover {
            background-color: #501216;
        }
    </style>
</head>
<body>
    <div class="error-container">
        <h1>⚠ Error Occurred</h1>
        <p>
            <%
                String errorMessage = (String) request.getAttribute("error");
                if (errorMessage != null && !errorMessage.isEmpty()) {
                    out.print(errorMessage);
                } else {
                    out.print("An unexpected error occurred. Please try again later.");
                }
            %>
        </p>
        <a href="<%= request.getContextPath() %>/show.jsp">Go Back</a>
    </div>
</body>
</html>