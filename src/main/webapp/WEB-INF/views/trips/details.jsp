<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.tripplanner.models.Trip"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%
    Trip trip = (Trip) request.getAttribute("trip");
%>
<html>
<head>
    <title>Détails du Voyage</title>
</head>
<body>
<h1>Détails du voyage : ${trip.title}</h1>
<p><b>Date de début :</b> ${trip.startDate}</p>
<p><b>Date de fin :</b> ${trip.endDate}</p>
<p><b>Budget estimé :</b> ${trip.estimatedBudget}</p>
<p><b>Budget total calculé :</b> ${trip.calculateTotalBudget()}</p>
<p><b>Nombre de jours :</b> ${trip.totalDays}</p>

<h2>Destinations</h2>
<ul>
    <c:forEach var="dest" items="${trip.destinations}">
        <li>${dest.name}</li>
    </c:forEach>
</ul>

<h2>Activités</h2>
<ul>
    <c:forEach var="act" items="${trip.activities}">
        <li>${act.name} - ${act.price} €</li>
    </c:forEach>
</ul>

<h2>Hébergements</h2>
<ul>
    <c:forEach var="acc" items="${trip.accommodations}">
        <li>${acc.name} (${acc.type}) - ${acc.price} €</li>
    </c:forEach>
</ul>

<h2>Événements</h2>
<ul>
    <c:forEach var="event" items="${trip.events}">
        <li>${event.name} - ${event.price} €</li>
    </c:forEach>
</ul>

<a href="trips?action=list">Retour à la liste</a>
</body>
</html>
