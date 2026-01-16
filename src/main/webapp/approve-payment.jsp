<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Approve Payment</title>

<style>
body { background: #f4f4f4; font-family: Arial; }
.container {
    width: 40%; margin: 70px auto; padding: 25px;
    background: white; border-radius: 10px;
    box-shadow: 0 5px 15px rgba(0,0,0,0.2);
}
input, select, button { width: 100%; padding: 10px; margin: 10px 0; }
button { background: #667eea; color: white; border: none; border-radius: 6px; cursor: pointer; }
button:hover { background: #4c51c6; }
</style>
</head>
<body>

<div class="container">
<h2>Approve / Reject Payment</h2>

<form action="<%= request.getContextPath() %>/admin" method="post">
    
    <input type="hidden" name="action" value="approvePayment">

    <label>Payment ID:</label>
    <input type="number" name="pid" required>

    <label>Status:</label>
    <select name="status" required>
        <option value="APPROVED">Approve</option>
        <option value="REJECTED">Reject</option>
    </select>

    <button type="submit">Submit</button>
</form>

<br>
<form action="<%= request.getContextPath() %>/admin" method="post">
    <button>Back</button>
</form>

</div>
</body>
</html>
