<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Liste des activités</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f6f8; margin: 0; padding: 20px; }
        h1 { text-align: center; color: #333; }
        a.btn { padding: 6px 12px; text-decoration: none; background: #2575fc; color: white; border-radius: 5px; margin-bottom: 10px; display: inline-block;}
        a.btn:hover { background: #6a11cb; }
        table { width: 100%; border-collapse: collapse; background: white; box-shadow: 0 0 10px rgba(0,0,0,0.1);}
        th, td { border: 1px solid #ddd; padding: 8px; text-align: center;}
        th { background: #f0f0f0; }
        tr:hover { background: #f9f9f9; }
    </style>
</head>
<body>
<jsp:include page="navbar.jsp" />
<h1>Liste des activités</h1>
<a href="activities?action=create" class="btn">➕ Ajouter une activité</a>

<table>
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Description</th>
        <th>Prix</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="a" items="${activities}">
        <tr>
            <td>${a.id}</td>
            <td>${a.name}</td>
            <td>${a.description}</td>
            <td>${a.price}</td>
            <td>
                <a href="activities?action=edit&id=${a.id}" class="btn">✏ Modifier</a>
                <a href="activities?action=delete&id=${a.id}" class="btn" onclick="return confirm('Supprimer cette activité ?');">🗑 Supprimer</a>
            </td>
        </tr>
    </c:forEach>
</table>
<a href="trips?action=list" class="btn">← Retour aux voyages</a>
</body>
</html>
