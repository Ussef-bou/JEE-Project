<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Mes Voyages</title>
    <style>
        body {
            font-family: 'Roboto', sans-serif;
            background-color: #f4f6f8;
            margin: 0;
            padding: 20px;
        }
        h1 {
            text-align: center;
            color: #333;
        }
        .top-actions {
            text-align: center;
            margin-bottom: 20px;
        }
        .btn {
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 8px;
            font-weight: bold;
            margin: 0 5px;
        }
        .btn-add { background-color: #2575fc; color: white; }
        .btn-edit { background-color: #ffc107; color: black; }
        .btn-delete { background-color: #dc3545; color: white; }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        th, td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: center;
        }
        th {
            background-color: #2575fc;
            color: white;
        }
        tr:hover {
            background-color: #f1f1f1;
        }
    </style>
</head>
<body>

<h1>Mes Voyages</h1>

<div class="top-actions">
    <a href="manageTrip?action=add" class="btn btn-add">Créer un nouveau voyage</a>
</div>

<table>
    <tr>
        <th>ID</th>
        <th>Titre</th>
        <th>Début</th>
        <th>Fin</th>
        <th>Budget Estimé</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="t" items="${trips}">
        <tr>
            <td>${t.id}</td>
            <td>${t.title}</td>
            <td>${t.startDate}</td>
            <td>${t.endDate}</td>
            <td>${t.estimatedBudget}</td>
            <td>
                <a href="manageTrip?action=edit&id=${t.id}" class="btn btn-edit">Modifier</a>
                <a href="manageTrip?action=delete&id=${t.id}" onclick="return confirm('Supprimer ce voyage ?');" class="btn btn-delete">Supprimer</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
