<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.tripplanner.models.Match"%>
<%
    Long tripId = (Long) request.getAttribute("tripId");
%>
<html>
<head>
    <title>Ajouter un Match</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        label { display: block; margin-top: 10px; }
        input, select { padding: 5px; width: 300px; }
        button { margin-top: 15px; padding: 8px 15px; }
    </style>
</head>
<body>
<h1>Ajouter un Match</h1>
<a href="match?action=list&tripId=<%= tripId %>">← Retour à la liste</a>
<hr>

<form method="post" action="match">
    <input type="hidden" name="tripId" value="<%= tripId %>">

    <label>Équipe A :</label>
    <input type="text" name="teamA" required>

    <label>Équipe B :</label>
    <input type="text" name="teamB" required>

    <label>Stade :</label>
    <input type="text" name="stadium" required>

    <label>Date :</label>
    <input type="date" name="date" required>

    <label>Heure :</label>
    <input type="time" name="time" required>

    <label>Tournoi :</label>
    <select name="tournament">
        <option value="CAN 2025">CAN 2025</option>
        <option value="Autre">Autre</option>
    </select>

    <button type="submit">Enregistrer</button>
</form>

</body>
</html>
