<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, in.ps.Studentapp.dto.Student" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Users</title>

<style>
body {
    margin: 0;
    padding: 0;
    font-family: Arial;
    background: linear-gradient(135deg, #667eea, #764ba2);
}
.container {
    width: 80%;
    margin: 40px auto;
    background: white;
    padding: 30px;
    border-radius: 15px;
    box-shadow: 0 8px 20px rgba(0,0,0,0.2);
}
table {
    width: 100%;
    border-collapse: collapse;
}
th, td {
    padding: 12px;
    border-bottom: 1px solid #ddd;
}
th {
    background: #667eea;
    color: white;
}
.back {
    display: inline-block;
    background: #667eea;
    color: white;
    padding: 10px 18px;
    border-radius: 8px;
    border: none;
    cursor: pointer;
    font-size: 16px;
    text-decoration: none;
}
</style>

</head>
<body>

<div class="container">
<h2>All Users</h2>

<table>
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
</tr>

<%
ArrayList<Student> list = (ArrayList<Student>) request.getAttribute("students");
if (list != null) {
    for (Student s : list) {
%>
<tr>
    <td><%= s.getId() %></td>
    <td><%= s.getName() %></td>
    <td><%= s.getEmail() %></td>
</tr>
<%
    }
}
%>

</table>

<br>

<!-- PERFECT BACK BUTTON (POST) -->
<form action="<%= request.getContextPath() %>/admin" method="post">
    <button type="submit" class="back">Back</button>
</form>

</div>
</body>
</html>

