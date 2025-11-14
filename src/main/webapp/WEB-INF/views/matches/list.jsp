<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    Long tripId = (Long) request.getAttribute("tripId");
%>
<html>
<head>
    <title>Matchs du Voyage</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background: #f8f9fa; }
        h1 { text-align: center; margin-bottom: 20px; }
        table {
            width: 100%;
            border-collapse: collapse;
            background: #fff;
            box-shadow: 0 0 8px rgba(0,0,0,0.1);
        }
        th, td {
            border: 1px solid #ccc;
            padding: 10px;
            text-align: center;
        }
        th { background-color: #007bff; color: white; }
        tr:hover { background-color: #f1f1f1; }
        .highlight { color: red; font-weight: bold; }
        a { text-decoration: none; color: #2980b9; }
        a:hover { text-decoration: underline; }
        .btn-detail { padding: 4px 8px; border-radius: 4px; background-color: #2b8be3; color: white; text-decoration: none; }
        .btn-detail:hover { background-color: #186cb5; }
    </style>
</head>
<body>

<h1>Matchs du Voyage</h1>

<a href="planning?tripId=${tripId}">← Voir Planning</a>
<hr>

<table>
    <tr>
        <th>Équipe A</th>
        <th>Équipe B</th>
        <th>Stade</th>
        <th>Date</th>
        <th>Heure</th>
        <th>Tournoi</th>
        <th>Détails</th>
    </tr>

    <c:forEach var="m" items="${matches}">
        <tr class="${m.tournament eq 'CAN 2025' ? 'highlight' : ''}">
            <td>${m.teamA}</td>
            <td>${m.teamB}</td>
            <td>${m.stade.nom}</td>
            <td>${m.date}</td>
            <td>${m.time}</td>
            <td>${m.tournament}</td>
            <td>
                <a class="btn-detail" href="match?action=details&id=${m.id}&tripId=${tripId}">Voir</a>
            </td>
        </tr>
    </c:forEach>

    <c:if test="${empty matches}">
        <tr><td colspan="7">Aucun match pour ce voyage</td></tr>
    </c:if>
</table>

</body>
</html>
