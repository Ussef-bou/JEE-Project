<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    com.tripplanner.models.Accommodation acc =
            (com.tripplanner.models.Accommodation) request.getAttribute("accommodation");
    boolean isEdit = acc != null;
%>
<html>
<head>
    <title><%= isEdit ? "Modifier" : "Ajouter" %> un Hébergement</title>
    <style>
        body { font-family: 'Roboto', sans-serif; background-color: #f5f7fa; margin: 0; padding: 20px; }
        .container { background: white; padding: 30px; width: 400px; margin: auto;
            border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
        h1 { text-align: center; color: #2575fc; margin-bottom: 20px; }
        label { display: block; margin-top: 15px; font-weight: bold; }
        input { width: 100%; padding: 10px; margin-top: 5px;
            border-radius: 6px; border: 1px solid #ccc; font-size: 14px; }
        button { margin-top: 20px; width: 100%; padding: 12px; background-color: #2575fc;
            border: none; color: white; font-size: 16px; border-radius: 8px; cursor: pointer; }
        button:hover { background-color: #6a11cb; }
        a.btn { display: inline-block; margin-top: 15px; text-decoration: none;
            color: white; background-color: #6a11cb; padding: 6px 12px; border-radius: 5px; }
        a.btn:hover { background-color: #2575fc; }
    </style>
</head>
<body>
<div class="container">
    <h1><%= isEdit ? "Modifier" : "Ajouter" %> un Hébergement</h1>

    <form action="accommodations?action=<%= isEdit ? "update" : "create" %>" method="post">
        <% if (isEdit) { %>
        <input type="hidden" name="id" value="<%= acc.getId() %>">
        <% } %>

        <label>Nom :</label>
        <input type="text" name="name" value="<%= isEdit ? acc.getName() : "" %>" required>

        <label>Type :</label>
        <input type="text" name="type" value="<%= isEdit ? acc.getType() : "" %>" required>

        <label>Prix :</label>
        <input type="number" name="price" step="0.01"
               value="<%= isEdit ? acc.getPrice() : "0" %>" required>

        <label>Adresse :</label>
        <input type="text" name="address"
               value="<%= isEdit ? acc.getAddress() : "" %>" required>

        <button type="submit"><%= isEdit ? "Mettre à jour" : "Ajouter" %></button>
    </form>

    <a href="accommodations?action=list" class="btn">← Retour</a>
</div>
</body>
</html>
