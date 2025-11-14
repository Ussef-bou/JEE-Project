<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Gestion des Stades - CAN 2025</title>
    <style>
        body { font-family: Arial; margin: 2em; background: #f5f5f5; }
        table { width: 80%; margin: auto; border-collapse: collapse; }
        th, td { padding: 10px; border: 1px solid #ccc; text-align: center; }
        th { background: #2b7a78; color: white; }
        form { display: inline; }
        input { padding: 5px; }
        button { padding: 5px 10px; margin: 2px; border-radius: 4px; border: none; cursor: pointer; }
        .add-btn { background: #3aafa9; color: white; }
        .edit-btn { background: #f6cd61; color: #333; }
        .delete-btn { background: #ff6b6b; color: white; }
    </style>
</head>
<body>
<h2 style="text-align:center;">🏟️ Stades de la CAN 2025</h2>

<!-- Formulaire ajout / édition -->
<form action="adminStades" method="post" style="text-align:center; margin-bottom: 20px;">
    <input type="hidden" name="id" value="">
    <input type="text" name="nom" placeholder="Nom du stade" required>
    <input type="text" name="ville" placeholder="Ville" required>
    <input type="number" name="capacite" placeholder="Capacité" required>
    <button type="submit" class="add-btn">Ajouter Stade</button>
</form>

<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Ville</th>
        <th>Capacité</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="stade" items="${stades}">
        <tr>
            <td>${stade.id}</td>
            <td>${stade.nom}</td>
            <td>${stade.ville}</td>
            <td>${stade.capacite}</td>
            <td>
                <!-- Formulaire suppression -->
                <form action="adminStades" method="post">
                    <input type="hidden" name="id" value="${stade.id}">
                    <input type="hidden" name="action" value="delete">
                    <button type="submit" class="delete-btn">Supprimer</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
