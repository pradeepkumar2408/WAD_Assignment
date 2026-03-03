<%@ page import="java.util.List" %>
<%@ page import="com.support.model.Ticket" %>

<!DOCTYPE html>
<html>
<head>
    <title>View Tickets</title>
</head>
<body>

<h2>All Tickets</h2>

<a href="view/add_ticket.jsp">Add New Ticket</a>
<br><br>

<table border="1">
<tr>
    <th>ID</th>
    <th>Username</th>
    <th>Description</th>
    <th>Priority</th>
    <th>Status</th>
    <th>Action</th>
</tr>

<%
    List<Ticket> list = (List<Ticket>) request.getAttribute("ticketList");

    if (list != null) {
        for (Ticket t : list) {
%>

<tr>
    <td><%= t.getTicketid() %></td>
    <td><%= t.getUsername() %></td>
    <td><%= t.getIssuedescription() %></td>
    <td><%= t.getPriority() %></td>
    <td><%= t.getStatus() %></td>
    <td>
        <a href="updateTicket?id=<%= t.getTicketid() %>">Update</a> |
        <a href="deleteTicket?id=<%= t.getTicketid() %>">Delete</a>
    </td>
</tr>

<%
        }
    }
%>

</table>

</body>
</html>