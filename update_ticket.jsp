<%@ page import="com.support.model.Ticket" %>

<!DOCTYPE html>
<html>
<head>
    <title>Update Ticket</title>
</head>
<body>

<h2>Update Ticket</h2>

<%
    Ticket ticket = (Ticket) request.getAttribute("ticket");
%>

<form action="updateTicket" method="post">

    <input type="hidden" name="ticketid" value="<%= ticket.getTicketid() %>">

    Username:<br>
    <input type="text" name="username" value="<%= ticket.getUsername() %>" required>
    <br><br>

    Issue Description:<br>
    <textarea name="issuedescription" required><%= ticket.getIssuedescription() %></textarea>
    <br><br>

    Priority:<br>
    <select name="priority">
        <option value="Low" <%= ticket.getPriority().equals("Low") ? "selected" : "" %>>Low</option>
        <option value="Medium" <%= ticket.getPriority().equals("Medium") ? "selected" : "" %>>Medium</option>
        <option value="High" <%= ticket.getPriority().equals("High") ? "selected" : "" %>>High</option>
    </select>
    <br><br>

    Status:<br>
    <select name="status">
        <option value="Open" <%= ticket.getStatus().equals("Open") ? "selected" : "" %>>Open</option>
        <option value="In Progress" <%= ticket.getStatus().equals("In Progress") ? "selected" : "" %>>In Progress</option>
        <option value="Closed" <%= ticket.getStatus().equals("Closed") ? "selected" : "" %>>Closed</option>
    </select>
    <br><br>

    <input type="submit" value="Update Ticket">

</form>

</body>
</html>