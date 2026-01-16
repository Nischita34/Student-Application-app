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
    <title>Your Profile</title>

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
    .card {
        width: 450px;
        background: white;
        padding: 30px;
        border-radius: 12px;
        box-shadow: 0px 6px 18px rgba(0,0,0,0.15);
        text-align: center;
    }
    h2 {
        text-transform: uppercase;
        margin-bottom: 20px;
        color: #333;
    }
    .profile-item {
        display: flex;
        justify-content: space-between;
        padding: 12px;
        margin: 8px 0;
        background: #f6f8ff;
        border-radius: 6px;
        font-size: 16px;
    }
    .profile-label {
        font-weight: bold;
        color: #444;
    }
    .profile-value {
        color: #222;
    }
    a {
        display: inline-block;
        margin-top: 18px;
        text-decoration: none;
        padding: 10px 18px;
        background: #667eea;
        color: white;
        border-radius: 6px;
        font-size: 15px;
    }
    a:hover {
        opacity: 0.9;
    }
</style>
</head>
<body>

<div class="card">
    <h2>Your Profile</h2>

    <div class="profile-item">
        <span class="profile-label">ID</span>
        <span class="profile-value"><%= s.getId() %></span>
    </div>

    <div class="profile-item">
        <span class="profile-label">Name</span>
        <span class="profile-value"><%= s.getName() %></span>
    </div>

    <div class="profile-item">
        <span class="profile-label">Email</span>
        <span class="profile-value"><%= s.getEmail() %></span>
    </div>

    <div class="profile-item">
        <span class="profile-label">Phone</span>
        <span class="profile-value"><%= s.getPhone() %></span>
    </div>

    <a href="<%= request.getContextPath() %>/student">Back to Dashboard</a>
</div>

</body>
</html>
