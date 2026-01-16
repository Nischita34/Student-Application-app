<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, in.ps.Studentapp.dto.Courses, in.ps.Studentapp.dto.Payment" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Purchased Courses</title>

<style>
body {
    margin: 0;
    font-family: 'Segoe UI', Roboto, Arial, sans-serif;
    background: linear-gradient(135deg, #4c6ef5 0%, #6a82fb 100%);
    min-height: 100vh;
    display: flex;
    justify-content: center;
    align-items: flex-start;
    padding: 30px;
}

.container {
    width: 800px;
    background: rgba(255,255,255,0.35);
    backdrop-filter: blur(12px);
    padding: 30px;
    border-radius: 15px;
    box-shadow: 0 10px 25px rgba(0,0,0,0.15);
    animation: fadeIn .4s ease-in-out;
}

@keyframes fadeIn {
    from { opacity: 0; transform: translateY(15px); }
    to { opacity:1; transform: translateY(0);}
}

h2 {
    font-size: 28px;
    font-weight: 600;
    text-align: center;
    color: #fff;
    margin-bottom: 25px;
}

/* List layout */
.course-card {
    background: #ffffff;
    border-radius: 12px;
    padding: 18px 20px;
    margin-bottom: 20px;
    box-shadow: 0 3px 10px rgba(0,0,0,0.15);
    transition: transform 0.2s ease, box-shadow 0.25s ease;
}

.course-card:hover {
    transform: translateY(-4px);
    box-shadow: 0px 6px 18px rgba(0,0,0,0.23);
}

.course-title {
    font-size: 22px;
    font-weight: 600;
    color: #333;
    margin-bottom: 8px;
}

.detail {
    font-size: 15px;
    margin: 4px 0;
    color: #444;
}

.approved {
    background: #c6f6d5;
    color: #0f7b2c;
    padding: 3px 10px;
    border-radius: 5px;
    font-weight: bold;
}
.pending {
    background: #ffe6b3;
    color: #b76d00;
    padding: 3px 10px;
    border-radius: 5px;
    font-weight: bold;
}

.btn {
    width: 100%;
    padding: 13px;
    background: #4b61df;
    color: #ffffff;
    border: none;
    border-radius: 10px;
    margin-top: 15px;
    font-size: 18px;
    font-weight: 500;
    cursor: pointer;
    box-shadow: 0px 5px 10px rgba(0,0,0,0.18);
}

.btn:hover {
    background: #4052ca;
}

/* No data text */
.no-data {
    color: #fff;
    text-align: center;
    font-size: 18px;
    margin: 25px 0;
}

</style>

</head>
<body>

<div class="container">
    <h2>Your Purchased Courses</h2>

<%
    ArrayList<Courses> list = (ArrayList<Courses>) request.getAttribute("courseList");
    ArrayList<Payment> payList = (ArrayList<Payment>) request.getAttribute("paymentList");
%>

<% if (list == null || list.isEmpty()) { %>
    <p class="no-data">You have not purchased any courses yet.</p>
<% } else { %>

    <% for (int i = 0; i < list.size(); i++) {
        Courses c = list.get(i);
        Payment p = payList.get(i);
        String statusCss = p.getStatus().equalsIgnoreCase("approved") ? "approved" : "pending";
    %>

    <div class="course-card">
        <div class="course-title"><%= c.getCourseName() %></div>

        <div class="detail">Course ID: <strong><%= c.getCourseId() %></strong></div>
        <div class="detail">Duration: <strong><%= c.getMonth() %> months</strong></div>
        <div class="detail">Fees: <strong>₹ <%= c.getFees() %></strong></div>
        <div class="detail">Status: 
            <span class="<%= statusCss %>"><%= p.getStatus().toUpperCase() %></span>
        </div>
    </div>

    <% } %>

<% } %>

    <form action="<%= request.getContextPath() %>/student" method="get">
        <button class="btn">Back to Dashboard</button>
    </form>
</div>

</body>
</html>

