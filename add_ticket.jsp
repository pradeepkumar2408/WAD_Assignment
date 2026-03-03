<!DOCTYPE html>
<html>
<head>
    <title>Add Ticket</title>
</head>
<body>

<h2>Add New Ticket</h2>

<form action="../addTicket" method="post">

    Username:<br>
    <input type="text" name="username" required>
    <br><br>

    Issue Description:<br>
    <textarea name="issuedescription" required></textarea>
    <br><br>

    Priority:<br>
    <select name="priority">
        <option value="Low">1</option>
        <option value="Medium">2</option>
        <option value="High">3</option>
    </select>
    <br><br>

    Status:<br>
    <select name="status">
        <option value="Open">Broken</option>
        <option value="In Progress">Not Working</option>
        <option value="Closed">Closed</option>
    </select>
    <br><br>

    <input type="submit" value="Add Ticket">

</form>

<br>
<a href="../viewTicket">Back to View Tickets</a>

</body>
</html>