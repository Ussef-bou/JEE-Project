<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    com.tripplanner.models.Event event = (com.tripplanner.models.Event) request.getAttribute("event");
    boolean isEdit = event != null;
%>
<html>
<head>
    <title><%= isEdit ? "Modifier" : "Ajouter" %> un Événement</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f5f5f5; padding: 30px; }
        h1 { text-align: center; color: #333; }
        form { background: #fff; padding: 20px; max-width: 600px; margin: auto; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        label { display: block; margin-top: 15px; font-weight: bold; }
        input { width: 100%; padding: 8px; margin-top: 5px; border-radius: 4px; border: 1px solid #ccc; }
        button { margin-top: 20px; padding: 10px 20px; background: #E91E63; color: #fff; border: none; border-radius: 4px; cursor: pointer; }
        button:hover { background: #C2185B; }
        a { display: block; text-align: center; margin-top: 15px; color: #555; text-decoration: none; }
        a:hover { text-decoration: underline; }
    </style>
</head>
<body>
<h1><%= isEdit ? "Modifier" : "Ajouter" %> un Événement</h1>
<form action="adminEvent?action=<%= isEdit ? "update" : "create" %>" method="post">

    <% if(isEdit){ %>
    <input type="hidden" name="id" value="<%= event.getId() %>">
    <% } %>

    <label>Nom :</label>
    <input type="text" name="name" value="<%= isEdit ? event.getName() : "CAN 2025" %>" required>

    <label>Type :</label>
    <input type="text" name="type" value="<%= isEdit ? event.getType() : "Football" %>" required>

    <label>Lieu :</label>
    <input type="text" name="venue" value="<%= isEdit ? event.getVenue() : "Maroc" %>" required>

    <label>Date de début :</label>
    <input type="date" name="start" value="<%= isEdit ? event.getStartTime().toString() : "" %>" required>

    <label>Date de fin :</label>
    <input type="date" name="end" value="<%= isEdit ? event.getEndTime().toString() : "" %>" required>

    <label>Description :</label>
    <input type="text" name="description" value="<%= isEdit ? event.getDescription() : "" %>">
    <label>Prix :</label>
    <input type="number" step="0.01" name="price" value="<%= isEdit ? event.getPrice() : "" %>" required>

    <button type="submit"><%= isEdit ? "Mettre à jour" : "Ajouter" %></button>
</form>
<a href="adminEvent?action=list">← Retour à la liste des événements</a>
</body>
</html>
