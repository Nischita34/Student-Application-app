<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Course</title>

<style>
body { background: #f4f4f4; font-family: Arial; }
.container {
    width: 40%; margin: 70px auto; padding: 25px;
    background: white; border-radius: 10px;
    box-shadow: 0 5px 15px rgba(0,0,0,0.2);
}
input, textarea, button { width: 100%; padding: 10px; margin: 10px 0; }
button { background: #667eea; color: white; border: none; border-radius: 6px; cursor: pointer; }
button:hover { background: #4c51c6; }
</style>
</head>
<body>

<div class="container">
<h2>Update Course</h2>

<form action="<%= request.getContextPath() %>/admin" method="post">
    
    <input type="hidden" name="action" value="updateCourse">

    <label>Course ID:</label>
    <input type="number" name="id" required>

    <label>Course Name:</label>
    <input type="text" name="cname" required>

    <label>Course Info:</label>
    <textarea name="cinfo" required></textarea>

    <label>Duration (Months):</label>
    <input type="number" name="month" required>

    <label>Fees:</label>
    <input type="number" step="0.01" name="fees" required>

    <button type="submit">Update Course</button>
</form>

<br>
<form action="<%= request.getContextPath() %>/admin" method="post">
    <button>Back</button>
</form>

</div>
</body>
</html>