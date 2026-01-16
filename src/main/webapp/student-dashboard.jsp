<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="in.ps.Studentapp.dto.Student" %>
<%
    Student s = (Student) session.getAttribute("student");
    if (s == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
<title>Student Dashboard</title>
<style>
body { background:#667eea; font-family:Arial; display:flex; justify-content:center; align-items:center; height:100vh; margin:0; }
.container { width:600px; background:#fff; padding:20px; border-radius:10px; text-align:center; box-shadow:0 6px 18px rgba(0,0,0,0.15); }
.btn { width:90%; padding:12px; margin:10px 0; border:none; background:#667eea; color:white; border-radius:6px; font-size:16px; cursor:pointer; }
</style>
</head>
<body>
<div class="container">
    <h2>Welcome, <%= s.getName() %></h2>

    <form action="<%= request.getContextPath() %>/student" method="post">
        <input type="hidden" name="action" value="viewCourses">
        <button class="btn" type="submit">View Purchased Courses</button>
    </form>

    <form action="<%= request.getContextPath() %>/student" method="post">
        <input type="hidden" name="action" value="buyCoursePage">
        <button class="btn" type="submit">Buy a Course</button>
    </form>

    <!-- THIS is the View Profile form — action name MUST match servlet case "viewProfile" -->
    <form action="<%= request.getContextPath() %>/student" method="post">
        <input type="hidden" name="action" value="viewProfile">
        <button class="btn" type="submit">View Profile</button>
    </form>
<form action="<%= request.getContextPath() %>/student" method="post">
    <input type="hidden" name="action" value="updateAccountPage">
    <button class="btn" type="submit">Update Profile</button>
</form>

    <form action="<%= request.getContextPath() %>/student" method="post">
        <input type="hidden" name="action" value="viewPayments">
        <button class="btn" type="submit">View Payments & Status</button>
    </form>
</div>
</body>
</html>

