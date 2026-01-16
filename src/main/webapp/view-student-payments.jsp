<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, in.ps.Studentapp.dto.Payment" %>
<%
    // Optional: protect page if session missing
    if (session == null || session.getAttribute("student") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Payment Status</title>
<style>
  /* page background and layout like student-dashboard */
  body {
    margin: 0;
    font-family: Arial, Helvetica, sans-serif;
    background: #667eea;
    height: 100vh;
    display: flex;
    align-items: center;
    justify-content: center;
    box-sizing: border-box;
    padding: 24px;
  }

  /* card */
  .card {
    width: 760px;
    max-width: 96%;
    background: #fff;
    border-radius: 12px;
    padding: 28px 30px;
    box-shadow: 0 10px 30px rgba(0,0,0,0.15);
  }

  h2 {
    margin: 0 0 10px 0;
    font-size: 24px;
    color: #222;
    text-align: left;
  }

  .meta {
    color: #666;
    margin-bottom: 18px;
    font-size: 14px;
    text-align: left;
  }

  /* table container so rows look like cards */
  .table-wrap { overflow-x:auto; }

  table {
    width: 100%;
    border-collapse: separate;
    border-spacing: 0 10px; /* space between rows */
  }

  thead th {
    text-align: left;
    font-size: 14px;
    color: #fff;
    background: #667eea;
    padding: 10px 12px;
    border-radius: 6px;
  }

  tbody td {
    background: #fafafa;
    padding: 12px;
    font-size: 15px;
    color: #333;
    border-radius: 6px;
  }

  /* single-row look: remove top/bottom radius for middle cells */
  tbody tr td:first-child { border-top-left-radius:6px; border-bottom-left-radius:6px; }
  tbody tr td:last-child  { border-top-right-radius:6px; border-bottom-right-radius:6px; }

  /* status colors */
  .status-pending { color:#c98b00; font-weight:600; }
  .status-approved { color:#118a3b; font-weight:600; }
  .status-rejected { color:#c21717; font-weight:600; }

  /* no-data box */
  .no-data {
    padding: 22px;
    text-align: center;
    color: #666;
    background: #fff;
    border-radius: 8px;
    margin: 10px 0;
  }

  /* back button */
  .actions { margin-top:20px; display:flex; justify-content:flex-end; }
  .btn {
    background:#667eea;
    color:#fff;
    padding:10px 18px;
    border-radius:8px;
    border:none;
    cursor:pointer;
    font-size:15px;
  }
  .btn:hover { background:#556adc; }
</style>
</head>
<body>

<div class="card">
  <h2>Your Payments</h2>

  <% 
     ArrayList<Payment> payments = (ArrayList<Payment>) request.getAttribute("payments");
     int count = (payments == null) ? 0 : payments.size();
  %>

  <div class="meta">Showing <strong><%= count %></strong> payment<%= (count==1? "":"s") %></div>

  <div class="table-wrap">
    <% if (payments == null || payments.isEmpty()) { %>
      <div class="no-data">No payments found.</div>
    <% } else { %>
      <table>
        <thead>
          <tr>
            <th style="width:15%;">Payment ID</th>
            <th style="width:20%;">Course ID</th>
            <th style="width:35%;">Status</th>
            <th style="width:30%;">Method</th>
          </tr>
        </thead>
        <tbody>
          <% for (Payment p : payments) {
               String status = p.getStatus() == null ? "" : p.getStatus();
               String css = "status-pending";
               if ("approved".equalsIgnoreCase(status)) css = "status-approved";
               else if ("rejected".equalsIgnoreCase(status)) css = "status-rejected";
          %>
          <tr>
            <td><%= p.getPaymentId() %></td>
            <td><%= p.getCourseId() %></td>
            <td class="<%= css %>"><%= (status==null?"":status.toUpperCase()) %></td>
            <td><%= (p.getMethod() == null ? "—" : p.getMethod()) %></td>
          </tr>
          <% } %>
        </tbody>
      </table>
    <% } %>
  </div>

  <div class="actions">
    <form action="<%= request.getContextPath() %>/student" method="get">
      <button class="btn" type="submit">Back to Dashboard</button>
    </form>
  </div>
</div>

</body>
</html>
