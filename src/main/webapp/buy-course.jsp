<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, in.ps.Studentapp.dto.Courses" %>
<!DOCTYPE html>
<html>
<head>
<title>Buy a Course</title>

<style>
body { 
    background:#667eea; 
    font-family:Arial;  
    display:flex; 
    justify-content:center; 
    align-items:center; 
    height:100vh; 
    margin:0;
}

.container { 
    width: 600px; 
    background:white; 
    padding:30px; 
    border-radius:12px; 
    text-align:center; 
    box-shadow:0 0 15px rgba(0,0,0,0.2);
}

h2 {
    margin-bottom:25px;
    color:#333;
    font-size:26px;
}

label {
    font-size:18px;
    font-weight:bold;
    display:block;
    margin-bottom:10px;
}

select {
    width:90%;
    padding:12px;
    border:1px solid #aaa;
    border-radius:6px;
    font-size:16px;
    margin-bottom:20px;
}

.radio-group {
    text-align:left;
    width:85%;
    margin:0 auto;
    font-size:16px;
}

.radio-group input {
    margin-right:10px;
}

.btn {
    width:90%; 
    padding:12px; 
    margin-top:20px; 
    border:none; 
    background:#667eea; 
    color:white; 
    border-radius:6px; 
    font-size:18px;
    cursor:pointer;
}

.btn:hover {
    background:#5a6fd8;
}

.back-btn {
    margin-top:15px;
    text-decoration:none;
    font-size:16px;
    color:#333;
    display:block;
}

.back-btn:hover {
    text-decoration:underline;
}
</style>

</head>
<body>

<div class="container">

<h2>Buy a Course</h2>

<%
ArrayList<Courses> courses = (ArrayList<Courses>) request.getAttribute("courses");
if (courses == null || courses.isEmpty()) {
%>

    <p>No courses available at the moment.</p>

<%
} else {
%>

<form action="<%= request.getContextPath() %>/student" method="post">
    <input type="hidden" name="action" value="buyCourse">

    <label>Select Course:</label>

    <select name="courseId" required>
        <% for(Courses c : courses) { %>
            <option value="<%= c.getCourseId() %>">
                <%= c.getCourseName() %> - ₹ <%= c.getFees() %>
            </option>
        <% } %>
    </select>

    <label>Select Payment Method:</label>
    
    <div class="radio-group">
        <label><input type="radio" name="method" value="Cash" required> Cash</label>
        <label><input type="radio" name="method" value="UPI"> UPI</label>
        <label><input type="radio" name="method" value="Credit Card"> Credit Card</label>
        <label><input type="radio" name="method" value="Debit Card"> Debit Card</label>
    </div>

    <button class="btn" type="submit">Submit Payment</button>
</form>

<%
}
%>

<a href="<%= request.getContextPath() %>/student" class="back-btn">← Back to Dashboard</a>

</div>

</body>
</html>
