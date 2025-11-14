<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
  <title>Destinations du Voyage</title>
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
<h1>Destinations du Voyage</h1>
<a href="destinations?action=create" class="btn">➕ Ajouter une destination</a>
<table>
  <tr>
    <th>ID</th>
    <th>Nom</th>
    <th>Description</th>
    <th>Pays</th>
    <th>Actions</th>
  </tr>
  <c:forEach var="dest" items="${destinations}">
    <tr>
      <td>${dest.id}</td>
      <td>${dest.name}</td>
      <td>${dest.description}</td>
      <td>${dest.country}</td>
      <td>
        <a href="destinations?action=edit&id=${dest.id}">Modifier</a>
        <a href="destinations?action=delete&id=${dest.id}" onclick="return confirm('Supprimer cette destination ?');">Supprimer</a>
      </td>
    </tr>
  </c:forEach>
</table>
<a href="trips?action=list" class="btn">← Retour aux voyages</a>
</body>
</html>
