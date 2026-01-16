<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<style>
    body { margin: 0; padding: 0; font-family: 'Arial', sans-serif;
           background: linear-gradient(135deg, #667eea, #764ba2);
           height: 100vh; display: flex; justify-content: center; align-items: center; }
    .container { width: 900px; background: #fff; padding: 40px; border-radius: 15px;
                box-shadow: 0 10px 25px rgba(0,0,0,0.2); }
    h2 { text-align: center; margin-bottom: 20px; font-size: 28px; color: #333; }
    .grid { display: grid; grid-template-columns: repeat(2, 1fr); gap: 20px; }
    .btn { padding: 15px; background: #667eea; color: white; border-radius: 8px;
           text-align: center; border: none; font-size: 16px; cursor: pointer; width:100%;
           transition: 0.2s; }
    .btn:hover { background: #4c51c6; transform: translateY(-3px); }
    .logout-btn { background: #d9534f; }
    .logout-btn:hover { background: #c9302c; }
</style>

</head>
<body>

<div class="container">

    <h2>Admin Dashboard</h2>

    <%
        if (request.getAttribute("msg") != null) {
    %>
        <p style="color: green; text-align:center; font-size: 18px;">
            <%= request.getAttribute("msg") %>
        </p>
    <% } %>

    <div class="grid">

        <!-- View Users (POST to admin) -->
        <form action="<%= request.getContextPath() %>/admin" method="post">
            <input type="hidden" name="action" value="viewUsers">
            <button class="btn">View Users</button>
        </form>

        <!-- Delete Users Page (KEEP GET: Only opens JSP page) -->
        <form action="<%= request.getContextPath() %>/delete-user.jsp" method="get">
            <button class="btn">Delete Users</button>
        </form>

        <!-- Add Course Page -->
        <form action="<%= request.getContextPath() %>/add-course.jsp" method="get">
            <button class="btn">Add Courses</button>
        </form>

        <!-- Update Course Page -->
       <form action="<%= request.getContextPath() %>/update-courses.jsp" method="get">
       
            <button class="btn">Update Courses</button>
        </form>

        <!-- Delete Course Page -->
        <form action="<%= request.getContextPath() %>/delete-course.jsp" method="get">
            <button class="btn">Delete Courses</button>
        </form>

        <!-- View Payments (POST to admin) -->
        <form action="<%= request.getContextPath() %>/admin" method="post">
            <input type="hidden" name="action" value="viewPayments">
            <button class="btn">View Payments</button>
        </form>

        <!-- Approve Payments Page -->
        <form action="<%= request.getContextPath() %>/approve-payment.jsp" method="get">
            <button class="btn">Approve Payments</button>
        </form>

        <!-- Logout -->
     <form action="<%= request.getContextPath() %>/logout.jsp" method="post">
    <button class="btn logout-btn" type="submit">Logout</button>
</form>
     
    </div>

</div>

</body>
</html>
