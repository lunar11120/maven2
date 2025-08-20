<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.model.User" %>
<%
    User user = (User) request.getAttribute("user");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Login Success</title>
</head>
<body>
<% if (user != null) { %>
    <h2>Login Successful!</h2>
    <ul>
        <li><strong>ID:</strong> <%= user.getId() %></li>
        <li><strong>Email:</strong> <%= user.getEmail() %></li>
        <li><strong>Verified Email:</strong> <%= user.isVerifiedEmail() %></li>
        <li><strong>Name:</strong> <%= user.getName() %></li>
    </ul>
<% } else { %>
    <h2>No user information found.</h2>
<% } %>
<a href="index.jsp">Back to Home</a>
</body>
</html>
