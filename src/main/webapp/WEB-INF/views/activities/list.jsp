<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Activités du Voyage</title>
    <style>
        body { font-family: 'Roboto', sans-serif; background-color: #f5f7fa; margin: 0; padding: 20px; }
        h1 { color: #2575fc; text-align: center; margin-bottom: 20px; }
        a.btn { display: inline-block; margin-bottom: 15px; padding: 6px 12px; background-color: #2575fc; color: white; border-radius: 5px; text-decoration: none; }
        a.btn:hover { background-color: #6a11cb; }
        table { width: 100%; border-collapse: collapse; background: white; border-radius: 8px; overflow: hidden; box-shadow: 0 4px 10px rgba(0,0,0,0.1); }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #f0f0f0; }
        tr:hover { background-color: #f9f9f9; }
        td a { margin-right: 5px; text-decoration: none; color: #2575fc; }
        td a:hover { color: #6a11cb; }
    </style>
</head>
<body>
<h1>Activités du Voyage</h1>
<a href="activities?action=create" class="btn">➕ Ajouter une activité</a>
<table>
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Description</th>
        <th>Prix</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="activity" items="${activities}">
        <tr>
            <td>${activity.id}</td>
            <td>${activity.name}</td>
            <td>${activity.description}</td>
            <td>${activity.price}</td>
            <td>
                <a href="activities?action=edit&id=${activity.id}">Modifier</a>
                <a href="activities?action=delete&id=${activity.id}" onclick="return confirm('Supprimer cette activité ?');">Supprimer</a>
            </td>
        </tr>
    </c:forEach>


</table>
<a href="trips?action=list" class="btn">← Retour aux voyages</a>
</body>
</html>
