<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.tripplanner.models.Match"%>
<%
    Match match = (Match) request.getAttribute("match");
%>
<html>
<head>
    <title>Détails du Match</title>
</head>
<body>
<h1>Détails du Match</h1>
<a href="match?action=list&tripId=${match.trip.id}">← Retour à la liste</a>
<hr>

<p><strong>Équipe A :</strong> ${match.teamA}</p>
<p><strong>Équipe B :</strong> ${match.teamB}</p>
<p><strong>Stade :</strong> ${match.stadium}</p>
<p><strong>Date :</strong> ${match.date}</p>
<p><strong>Heure :</strong> ${match.time}</p>
<p><strong>Tournoi :</strong> ${match.tournament}</p>

</body>
</html>
