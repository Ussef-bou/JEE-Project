<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  com.tripplanner.models.Transportation t = (com.tripplanner.models.Transportation) request.getAttribute("transportation");
  boolean isEdit = t != null;
%>
<html>
<head>
  <title><%= isEdit ? "Modifier" : "Ajouter" %> un Transport</title>
  <style>
    body { font-family: 'Roboto', sans-serif; background-color: #f5f7fa; margin: 0; padding: 20px; }
    .container { background: white; padding: 30px; width: 400px; margin: auto; border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
    h1 { text-align: center; color: #2575fc; margin-bottom: 20px; }
    label { display: block; margin-top: 15px; font-weight: bold; }
    input, select { width: 100%; padding: 10px; margin-top: 5px; border-radius: 6px; border: 1px solid #ccc; font-size: 14px; }
    button { margin-top: 20px; width: 100%; padding: 12px; background-color: #2575fc; border: none; color: white; font-size: 16px; border-radius: 8px; cursor: pointer; }
    button:hover { background-color: #6a11cb; }
    a.btn { display: inline-block; margin-top: 15px; text-decoration: none; color: white; background-color: #6a11cb; padding: 6px 12px; border-radius: 5px; }
    a.btn:hover { background-color: #2575fc; }
  </style>
</head>
<body>
<div class="container">
  <h1><%= isEdit ? "Modifier" : "Ajouter" %> un Transport</h1>
  <form action="transportations?action=<%= isEdit ? "update" : "create" %>" method="post">
    <% if(isEdit){ %>
    <input type="hidden" name="id" value="<%= t.getId() %>">
    <% } %>

    <label>Type :</label>
    <input type="text" name="type" value="<%= isEdit ? t.getType() : "" %>" required>

    <label>Compagnie :</label>
    <input type="text" name="company" value="<%= isEdit ? t.getCompany() : "" %>" required>

    <label>Prix :</label>
    <input type="number" name="price" step="0.01" value="<%= isEdit ? t.getPrice() : "0" %>" required>

    <label>Départ :</label>
    <input type="text" name="departure" value="<%= isEdit ? t.getDeparture() : "" %>" required>

    <label>Arrivée :</label>
    <input type="text" name="arrival" value="<%= isEdit ? t.getArrival() : "" %>" required>

    <button type="submit"><%= isEdit ? "Mettre à jour" : "Ajouter" %></button>
  </form>
  <a href="transportations?action=list" class="btn">← Retour à la liste</a>
</div>
</body>
</html>
