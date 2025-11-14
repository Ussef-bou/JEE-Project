<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  com.tripplanner.models.Activity a = (com.tripplanner.models.Activity) request.getAttribute("activity");
  boolean isEdit = a != null;
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title><%= isEdit ? "Modifier" : "Ajouter" %> une Activité</title>
  <style>
    body { font-family: Arial, sans-serif; background: #f5f5f5; padding: 30px; }
    h1 { text-align: center; color: #333; margin-bottom: 20px; }
    form { background: #fff; padding: 20px; max-width: 600px; margin: auto; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
    label { display: block; margin-top: 15px; font-weight: bold; }
    input, textarea { width: 100%; padding: 8px; margin-top: 5px; border-radius: 4px; border: 1px solid #ccc; }
    button { margin-top: 20px; padding: 10px 20px; background: #FF9800; color: #fff; border: none; border-radius: 4px; cursor: pointer; }
    button:hover { background: #FB8C00; }
    a { display: block; text-align: center; margin-top: 15px; color: #555; text-decoration: none; }
    a:hover { text-decoration: underline; }
  </style>
</head>
<body>

<h1><%= isEdit ? "Modifier" : "Ajouter" %> une Activité</h1>

<form action="adminActivities?action=<%= isEdit ? "update" : "create" %>" method="post">

  <% if(isEdit){ %>
  <input type="hidden" name="id" value="<%= a.getId() %>">
  <% } %>

  <label>Nom :</label>
  <input type="text" name="name" value="<%= isEdit ? a.getName() : "" %>" required>

  <label>Catégorie :</label>
  <input type="text" name="category" value="<%= isEdit ? a.getCategory() : "" %>" required>

  <label>Prix :</label>
  <input type="number" name="price" step="0.01" value="<%= isEdit ? a.getPrice() : "0" %>" required>

  <label>Description :</label>
  <textarea name="description" rows="3" required><%= isEdit ? a.getDescription() : "" %></textarea>

  <label>Ville :</label>
  <input type="text" name="city" value="<%= isEdit ? a.getCity() : "" %>" placeholder="Ex : Agadir" required>

  <button type="submit"><%= isEdit ? "Mettre à jour" : "Ajouter" %></button>
</form>

<a href="adminActivities?action=list">← Retour à la liste des activités</a>

</body>
</html>
