<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    com.tripplanner.models.Transportation t = (com.tripplanner.models.Transportation) request.getAttribute("transportation");
    boolean isEdit = t != null;
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= isEdit ? "Modifier" : "Ajouter" %> un Transport</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f5f5f5; padding: 30px; }
        h1 { text-align: center; color: #333; margin-bottom: 20px; }
        form { background: #fff; padding: 20px; max-width: 500px; margin: auto; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        label { display: block; margin-top: 15px; font-weight: bold; }
        input, select { width: 100%; padding: 8px; margin-top: 5px; border-radius: 4px; border: 1px solid #ccc; }
        button { margin-top: 20px; padding: 10px 20px; background: #2196F3; color: #fff; border: none; border-radius: 4px; cursor: pointer; }
        button:hover { background: #1976D2; }
        a { display: block; text-align: center; margin-top: 15px; color: #555; text-decoration: none; }
        a:hover { text-decoration: underline; }
    </style>
</head>
<body>

<h1><%= isEdit ? "Modifier" : "Ajouter" %> un Transport</h1>

<form action="adminTransportations?action=<%= isEdit ? "update" : "create" %>" method="post">
    <% if(isEdit){ %>
    <input type="hidden" name="id" value="<%= t.getId() %>">
    <% } %>

    <label>Type :</label>
    <input type="text" name="type" value="<%= isEdit ? t.getType() : "" %>" required>

    <label>Compagnie :</label>
    <input type="text" name="company" value="<%= isEdit ? t.getCompany() : "" %>" required>

    <label>Prix :</label>
    <input type="number" name="price" step="0.01" value="<%= isEdit ? t.getPrice() : "0" %>" required>

    <label>Ville :</label>
    <input type="text" name="city" value="<%= isEdit ? t.getCity() : "" %>" placeholder="Ex : Paris" required>

    <button type="submit"><%= isEdit ? "Mettre à jour" : "Ajouter" %></button>
</form>

<a href="adminTransportations?action=list">← Retour à la liste</a>
</body>
</html>
