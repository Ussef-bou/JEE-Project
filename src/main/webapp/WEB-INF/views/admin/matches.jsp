<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Matchs - Admin</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f5f5f5; padding: 30px; }
        h1 { text-align: center; color: #333; }
        a.btn { display: inline-block; margin-bottom: 15px; padding: 10px 15px; background: #9C27B0; color: #fff; text-decoration: none; border-radius: 5px; }
        a.btn:hover { background: #7B1FA2; }
        table { width: 100%; border-collapse: collapse; background: #fff; border-radius: 8px; overflow: hidden; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        th, td { padding: 10px; text-align: center; border-bottom: 1px solid #ddd; }
        th { background: #f0f0f0; }
        tr:hover { background: #f9f9f9; }
        a.action { margin: 0 5px; text-decoration: none; color: #333; font-weight: bold; }
        a.action:hover { color: #9C27B0; }
    </style>
</head>
<body>
<jsp:include page="navbar.jsp" />
<h1>Liste des Matchs</h1>
<a href="adminmatches?action=create" class="btn">Ajouter un Match</a>
<table>
    <tr>
        <th>ID</th>
        <th>Équipe A</th>
        <th>Équipe B</th>
        <th>Stade</th>
        <th>Date</th>
        <th>Heure</th>
        <th>Tournoi</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="m" items="${matches}">
        <tr>
            <td>${m.id}</td>
            <td>${m.teamA}</td>
            <td>${m.teamB}</td>
            <td><c:out value="${m.stade != null ? m.stade.nom : '—'}"/></td>
            <td><c:out value="${m.date != null ? m.date : '—'}"/></td>
            <td><c:out value="${m.time != null ? m.time : '—'}"/></td>
            <td><c:out value="${m.tournament != null ? m.tournament : '—'}"/></td>
            <td>
                <a href="adminmatches?action=edit&id=${m.id}" class="action">✏</a>
                <a href="adminmatches?action=delete&id=${m.id}" onclick="return confirm('Voulez-vous vraiment supprimer ce match ?');" class="action">🗑</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
