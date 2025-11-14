<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.tripplanner.models.Trip" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%
    Trip trip = (Trip) request.getAttribute("trip");
    Map<String, List<String>> tripPlanning = (Map<String, List<String>>) request.getAttribute("tripPlanning");
    String typeFilter = (String) request.getAttribute("typeFilter");
%>
<html>
<head>
    <title>Planning du voyage : ${trip.name}</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f9f9f9; }
        h1 { color: #2c3e50; }
        h2 { color: #34495e; margin-top: 30px; }
        ul { list-style-type: none; padding-left: 0; }
        li { padding: 4px 0; }
        .highlight { color: red; font-weight: bold; }
        .filter { margin-bottom: 20px; }
        select { padding: 5px; font-size: 14px; }
        a { text-decoration: none; color: #2980b9; }
        a:hover { text-decoration: underline; }
    </style>
</head>
<body>

<h1>Planning du voyage : ${trip.name}</h1>
<a href="dashboard">← Retour au dashboard</a>

<div class="filter">
    <form method="get" action="planning">
        <input type="hidden" name="tripId" value="${trip.id}">
        <label>Filtrer par type : </label>
        <select name="type" onchange="this.form.submit()">
            <option value="" <c:if test="${typeFilter == null}">selected</c:if>>Tous</option>
            <option value="Match" <c:if test="${typeFilter == 'Match'}">selected</c:if>>Match</option>
            <option value="Événement" <c:if test="${typeFilter == 'Événement'}">selected</c:if>>Événement</option>
            <option value="Activité" <c:if test="${typeFilter == 'Activité'}">selected</c:if>>Activité</option>
            <option value="Transport" <c:if test="${typeFilter == 'Transport'}">selected</c:if>>Transport</option>
            <option value="Hébergement" <c:if test="${typeFilter == 'Hébergement'}">selected</c:if>>Hébergement</option>
            <option value="Destination" <c:if test="${typeFilter == 'Destination'}">selected</c:if>>Destination</option>
        </select>
    </form>
</div>

<c:choose>
    <c:when test="${tripPlanning != null && not empty tripPlanning}">
        <c:forEach var="entry" items="${tripPlanning}">
            <h2>${entry.key}</h2>
            <ul>
                <c:forEach var="item" items="${entry.value}">
                    <li class="<c:if test='${fn:contains(item, "CAN 2025")}'>highlight</c:if>">${item}</li>
                </c:forEach>
            </ul>
        </c:forEach>
    </c:when>
    <c:otherwise>
        <p>Aucune activité planifiée pour ce voyage.</p>
    </c:otherwise>
</c:choose>

</body>
</html>
