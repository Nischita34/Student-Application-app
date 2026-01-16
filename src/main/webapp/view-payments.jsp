<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, in.ps.Studentapp.dto.Payment" %>
<%
    // Optional protection: ensure admin session exists (adjust attribute name if different)
    if (session == null || session.getAttribute("student") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    // If you have a role check, add it here (example assumes student id 1 is admin)
    // Student current = (Student) session.getAttribute("student");
    // if(current.getId() != 1) { response.sendRedirect(request.getContextPath()+"/login.jsp"); return; }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin — All Payments</title>
<style>
  /* Page background consistent with dashboard */
  body {
    margin:0;
    font-family: Arial, Helvetica, sans-serif;
    background:#667eea;
    display:flex;
    justify-content:center;
    align-items:flex-start;
    padding:40px 16px;
    box-sizing:border-box;
    min-height:100vh;
  }

  /* Card */
  .card {
    width:920px;
    max-width:100%;
    background:#fff;
    border-radius:12px;
    padding:28px;
    box-shadow:0 12px 30px rgba(0,0,0,0.12);
  }

  h1 {
    margin:0 0 8px 0;
    font-size:22px;
    color:#222;
  }

  .subtitle { color:#666; margin-bottom:18px; }

  /* Grid list of payment rows (no heavy table borders) */
  .payments {
    display:flex;
    flex-direction:column;
    gap:12px;
  }

  .payment-row {
    display:grid;
    grid-template-columns: 1fr 1fr 1fr 1fr 240px; /* id | student | course | method | actions */
    gap:12px;
    align-items:center;
    background:#fafafa;
    padding:12px;
    border-radius:8px;
    box-shadow:0 4px 8px rgba(0,0,0,0.03);
  }

  .col-head {
    font-size:13px;
    color:#555;
    font-weight:600;
  }

  .value { font-size:15px; color:#222; }

  .status {
    font-weight:700;
    text-transform:uppercase;
    font-size:13px;
  }
  .status-pending { color:#c98b00; }
  .status-approved { color:#0c8a33; }
  .status-rejected { color:#c21717; }

  .actions {
    display:flex;
    gap:8px;
    justify-content:flex-end;
    align-items:center;
  }

  .select, .btn {
    padding:8px 12px;
    border-radius:8px;
    font-size:14px;
    border:1px solid #ddd;
    background:#fff;
    cursor:pointer;
  }

  .btn {
    background:#667eea;
    color:#fff;
    border:none;
  }
  .btn:hover { background:#556adc; }

  .small {
    font-size:13px;
    color:#666;
  }

  .no-data {
    padding:24px;
    text-align:center;
    color:#666;
    background:#fff;
    border-radius:8px;
  }

  /* Responsive adjustments */
  @media (max-width:880px) {
    .payment-row { grid-template-columns: repeat(1, 1fr); }
    .actions { justify-content:flex-start; }
  }
</style>

</head>
<body>
  <div class="card">
    <h1>Payments</h1>
    <div class="subtitle">Review and update payment status — approve or reject requests.</div>

    <%
      ArrayList<Payment> payments = (ArrayList<Payment>) request.getAttribute("payments");
    %>

    <div style="margin-bottom:10px;" class="small">Total: <strong><%= (payments==null?0:payments.size()) %></strong></div>

    <div class="payments">
      <% if (payments == null || payments.isEmpty()) { %>
        <div class="no-data">There are no payments to show.</div>
      <% } else { %>
        <% for (Payment p : payments) {
             String status = (p.getStatus() == null) ? "" : p.getStatus().toLowerCase();
             String statusClass = "status-pending";
             if ("approved".equals(status)) statusClass = "status-approved";
             else if ("rejected".equals(status)) statusClass = "status-rejected";
        %>

        <div class="payment-row">
          <div>
            <div class="col-head">Payment ID</div>
            <div class="value"><%= p.getPaymentId() %></div>
          </div>

          <div>
            <div class="col-head">Student ID</div>
            <div class="value"><%= p.getStudentId() %></div>
          </div>

          <div>
            <div class="col-head">Course ID</div>
            <div class="value"><%= p.getCourseId() %></div>
          </div>

          <div>
            <div class="col-head">Method</div>
            <div class="value"><%= (p.getMethod() == null ? "—" : p.getMethod()) %></div>
          </div>

          <div class="actions">
            <div style="min-width:120px;">
              <div class="col-head">Status</div>
              <div class="value status <%= statusClass %>"><%= (status==null ? "" : status.toUpperCase()) %></div>
            </div>

            <!-- Approval form: posts to admin servlet with action=approvePayment -->
            <form action="<%= request.getContextPath() %>/admin" method="post" style="display:flex; gap:8px; align-items:center;">
              <input type="hidden" name="action" value="approvePayment">
              <input type="hidden" name="pid" value="<%= p.getPaymentId() %>">

              <select name="status" class="select" aria-label="Select status">
                <option value="pending" <%= "pending".equalsIgnoreCase(status) ? "selected" : "" %>>Pending</option>
                <option value="approved" <%= "approved".equalsIgnoreCase(status) ? "selected" : "" %>>Approve</option>
                <option value="rejected" <%= "rejected".equalsIgnoreCase(status) ? "selected" : "" %>>Reject</option>
              </select>

              <button class="btn" type="submit" onclick="return confirm('Update payment status?');">Update</button>
            </form>
          </div>
        </div>

        <% } /* end loop */ %>
      <% } %>
    </div>

    <div style="margin-top:18px; display:flex; justify-content:flex-end;">
      <form action="<%= request.getContextPath() %>/admin" method="get">
        <button class="btn" type="submit">Back to Admin</button>
      </form>
    </div>
  </div>
</body>
</html>
