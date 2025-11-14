<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%
    java.util.List<com.tripplanner.models.Accommodation> accommodations =
            (java.util.List<com.tripplanner.models.Accommodation>) request.getAttribute("accommodations");
    java.util.List<com.tripplanner.models.Destination> destinations =
            (java.util.List<com.tripplanner.models.Destination>) request.getAttribute("destinations");
%>
<html>
<head>
    <title>Gestion des Hébergements - Admin</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f9fafb; }
        h1 { text-align: center; margin-bottom: 20px; }
        form { background: #fff; padding: 20px; border-radius: 8px; margin-bottom: 30px; box-shadow: 0 0 8px rgba(0,0,0,0.1); width: 400px; margin-left:auto; margin-right:auto; }
        label { display: block; margin-top: 10px; font-weight: bold; }
        input, select { width: 100%; padding: 8px; margin-top: 5px; border-radius: 5px; border: 1px solid #ccc; }
        button { margin-top: 15px; padding: 10px 15px; background-color: #2575fc; color: white; border: none; border-radius: 5px; cursor: pointer; }
        button:hover { background-color: #6a11cb; }

        table { width: 100%; border-collapse: collapse; background: #fff; box-shadow: 0 0 8px rgba(0,0,0,0.1); }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: center; }
        th { background-color: #007bff; color: white; }
        tr:hover { background-color: #f1f1f1; }
        a { color: #2980b9; text-decoration: none; }
        a:hover { text-decoration: underline; }
    </style>
</head>
<body>

<h1>Ajouter un Hébergement</h1>

<form action="adminAccommodations?action=create" method="post">
    <label>Nom :</label>
    <input type="text" name="name" required>

    <label>Type :</label>
    <input type="text" name="type" required>

    <label>Prix :</label>
    <input type="number" step="0.01" name="price" required>

    <label>Adresse :</label>
    <input type="text" name="address" required>

    <label>Destination :</label>
    <select name="destinationId" required>
        <option value="">-- Choisir une destination --</option>
        <c:forEach var="d" items="${destinations}">
            <option value="${d.id}">${d.city}</option>
        </c:forEach>
    </select>

    <button type="submit">Ajouter Hébergement</button>
</form>

<hr>

<h1>Liste des Hébergements Existants</h1>

<table>
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Type</th>
        <th>Prix</th>
        <th>Adresse</th>
        <th>Destination</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="a" items="${accommodations}">
        <tr>
            <td>${a.id}</td>
            <td>${a.name}</td>
            <td>${a.type}</td>
            <td>${a.price}</td>
            <td>${a.address}</td>
            <td>${a.destination != null ? a.destination.city : "—"}</td>
            <td>
                <a href="adminAccommodations?action=edit&id=${a.id}">Modifier</a> |
                <a href="adminAccommodations?action=delete&id=${a.id}"
                   onclick="return confirm('Supprimer cet hébergement ?');">Supprimer</a>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty accommodations}">
        <tr><td colspan="7">Aucun hébergement existant</td></tr>
    </c:if>
</table>

</body>
</html>
