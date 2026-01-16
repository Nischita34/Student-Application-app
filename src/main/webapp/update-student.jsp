<%@ page import="in.ps.Studentapp.dto.Student" %>
<%
Student s = (Student) request.getAttribute("profile");
if (s == null) {
    response.sendRedirect("student-dashboard.jsp");
    return;
}
%>
<!DOCTYPE html>
<html>
<head>
    <title>Update Profile</title>

<style>
    body {
        background: #667eea;
        font-family: Arial;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
        margin: 0;
    }
    .container {
        width: 500px;
        background: #ffffff;
        padding: 30px;
        border-radius: 10px;
        box-shadow: 0 6px 18px rgba(0,0,0,0.15);
        text-align: center;
    }
    h2 {
        margin-bottom: 20px;
        text-transform: uppercase;
        color: #333;
    }
    input {
        width: 90%;
        padding: 12px;
        margin: 10px 0;
        border-radius: 6px;
        border: 1px solid #ccc;
        font-size: 15px;
    }
    button {
        width: 95%;
        padding: 12px;
        border: none;
        background: #667eea;
        color: white;
        border-radius: 6px;
        font-size: 17px;
        cursor: pointer;
        margin-top: 15px;
    }
    button:hover {
        opacity: 0.9;
    }
    a {
        display: block;
        margin-top: 15px;
        text-decoration: none;
        font-size: 15px;
        color: #333;
    }
    a:hover {
        color: #000;
        font-weight: bold;
    }
</style>
</head>
<body>

<div class="container">

    <h2>Update Profile</h2>

    <form action="<%= request.getContextPath() %>/student" method="post">
        <input type="hidden" name="action" value="updateAccount">

        <input type="text" name="name" placeholder="Enter Name" value="<%= s.getName() %>" required>

        <input type="email" name="email" placeholder="Enter Email" value="<%= s.getEmail() %>" required>

        <input type="password" name="password" placeholder="Enter Password" value="<%= s.getPassword() %>" required>

        <button type="submit">Update Profile</button>
    </form>

    <a href="<%= request.getContextPath() %>/student">Back to Dashboard</a>
</div>

</body>
</html>
