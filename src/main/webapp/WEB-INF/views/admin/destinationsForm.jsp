<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    com.tripplanner.models.Destination dest = (com.tripplanner.models.Destination) request.getAttribute("destination");
    boolean isEdit = dest != null;
%>
<html>
<head>
    <title><%= isEdit ? "Modifier" : "Ajouter" %> une Destination</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f6f7fb; padding: 30px; }
        h1 { text-align: center; color: #333; }
        form { background: white; max-width: 600px; margin: auto; padding: 25px; border-radius: 8px; box-shadow: 0 0 8px rgba(0,0,0,0.1); }
        label { display: block; margin-top: 15px; font-weight: bold; }
        input, textarea, select {
            width: 100%; padding: 10px; margin-top: 5px;
            border-radius: 4px; border: 1px solid #ccc;
        }
        button {
            margin-top: 20px; padding: 10px 20px; background: #673AB7;
            color: white; border: none; border-radius: 5px; cursor: pointer;
        }
        button:hover { background: #5E35B1; }
        a { display: block; text-align: center; margin-top: 15px; color: #333; text-decoration: none; }
        a:hover { text-decoration: underline; }
    </style>
</head>
<body>
<h1><%= isEdit ? "Modifier" : "Ajouter" %> une Destination</h1>

<form action="adminDestinations?action=<%= isEdit ? "update" : "create" %>" method="post">
    <% if (isEdit) { %>
    <input type="hidden" name="id" value="<%= dest.getId() %>">
    <% } %>

    <label>Ville :</label>
    <input type="text" name="city" value="<%= isEdit ? dest.getCity() : "" %>" required>

    <label>Pays :</label>
    <input type="text" name="country" value="<%= isEdit ? dest.getCountry() : "" %>" required>

    <label>Description :</label>
    <textarea name="description" rows="4"><%= isEdit ? dest.getDescription() : "" %></textarea>

    <label>Catégorie :</label>
    <select name="category" required>
        <option value="">-- Choisir une catégorie --</option>
        <option value="Culture" <%= isEdit && "Culture".equals(dest.getCategory()) ? "selected" : "" %>>Culture</option>
        <option value="Plage" <%= isEdit && "Plage".equals(dest.getCategory()) ? "selected" : "" %>>Plage</option>
        <option value="Aventure" <%= isEdit && "Aventure".equals(dest.getCategory()) ? "selected" : "" %>>Aventure</option>
        <option value="Nature" <%= isEdit && "Nature".equals(dest.getCategory()) ? "selected" : "" %>>Nature</option>
    </select>

    <button type="submit"><%= isEdit ? "Mettre à jour" : "Créer" %></button>
</form>

<a href="adminDestinations?action=list">← Retour à la liste</a>
</body>
</html>
