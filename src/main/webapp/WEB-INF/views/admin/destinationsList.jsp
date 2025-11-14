<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Gestion des Destinations</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f6f7fb; padding: 30px; }
        h1 { text-align: center; color: #333; }
        .container { max-width: 900px; margin: auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 0 8px rgba(0,0,0,0.1); }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 10px; text-align: left; border-bottom: 1px solid #ddd; }
        th { background: #673AB7; color: white; }
        a.btn { background: #4CAF50; color: white; padding: 8px 15px; border-radius: 5px; text-decoration: none; }
        a.btn:hover { background: #45A049; }
        a.action { margin: 0 5px; text-decoration: none; font-size: 18px; }
    </style>
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">
    <h1>Liste des Destinations</h1>
    <a href="adminDestinations?action=create" class="btn">➕ Ajouter une Destination</a>

    <table>
        <tr>
            <th>ID</th>
            <th>Ville</th>
            <th>Pays</th>
            <th>Description</th>
            <th>Catégorie</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="d" items="${destinations}">
            <tr>
                <td>${d.id}</td>
                <td>${d.city}</td>
                <td>${d.country}</td>
                <td>${d.description}</td>
                <td>${d.category}</td>
                <td>
                    <a href="adminDestinations?action=edit&id=${d.id}" class="action">✏</a>
                    <a href="adminDestinations?action=delete&id=${d.id}" class="action" onclick="return confirm('Supprimer cette destination ?');">🗑</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</div>
</body>
</html>
