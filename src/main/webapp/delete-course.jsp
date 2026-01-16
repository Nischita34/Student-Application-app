<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Delete Course</title>

<style>
body { background: #f4f4f4; font-family: Arial; }
.container { width: 40%; margin: 70px auto; padding: 25px; background: white; border-radius: 10px;
             box-shadow: 0 5px 15px rgba(0,0,0,0.2); }
input, button { width: 100%; padding: 10px; margin: 10px 0; }
button { background: #d9534f; color: white; border: none; border-radius: 6px; cursor: pointer; }
button:hover { background: #c9302c; }
</style>

</head>
<body>

<div class="container">
<h2>Delete a Course</h2>

<form action="<%= request.getContextPath() %>/admin" method="post">
    <input type="hidden" name="action" value="deleteCourse">

    <label>Course ID:</label>
    <input type="number" name="id" required>

    <button type="submit">Delete Course</button>
</form>

<br>
<form action="<%= request.getContextPath() %>/admin" method="post">
    <button>Back</button>
</form>

</div>
</body>
</html>
