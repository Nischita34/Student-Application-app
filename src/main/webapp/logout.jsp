<!DOCTYPE html>
<html>
<head>
<title>Confirm Logout</title>
<style>
body {
    margin: 0;
    background: linear-gradient(to right, #6a85b6, #bac8e0);
    font-family: Arial;
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
}
.container {
    background: white;
    padding: 30px;
    width: 350px;
    border-radius: 10px;
    text-align: center;
    box-shadow: 0 5px 15px rgba(0,0,0,0.2);
}
input {
    width: 90%;
    padding: 10px;
    margin: 10px 0;
}
button {
    width: 95%;
    padding: 12px;
    background: #4b61df;
    color: white;
    font-size: 16px;
    border: none;
    border-radius: 8px;
}
</style>
</head>
<body>

<div class="container">
    <h2>Confirm Logout</h2>
    <p>Enter Email to confirm logout:</p>

<form action="<%= request.getContextPath() %>/logout" method="post">

        <input type="email" name="email" placeholder="Enter your email" required>
        <button type="submit">Confirm logout</button>
    </form>
</div>

</body>
</html>
