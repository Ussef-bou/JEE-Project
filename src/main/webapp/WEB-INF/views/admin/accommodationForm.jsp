<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  com.tripplanner.models.Accommodation acc =
          (com.tripplanner.models.Accommodation) request.getAttribute("accommodation");
  java.util.List<com.tripplanner.models.Destination> destinations =
          (java.util.List<com.tripplanner.models.Destination>) request.getAttribute("destinations");
  boolean isEdit = acc != null;
%>
<html>
<head>
  <title><%= isEdit ? "Modifier" : "Ajouter" %> un Hébergement (Admin)</title>
  <style>
    body { font-family: 'Roboto', sans-serif; background-color: #f5f7fa; margin: 0; padding: 20px; }
    .container { background: white; padding: 30px; width: 400px; margin: auto; border-radius: 12px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
    label { display: block; margin-top: 15px; font-weight: bold; }
    input, select { width: 100%; padding: 10px; margin-top: 5px; border-radius: 6px; border: 1px solid #ccc; }
    button { margin-top: 20px; width: 100%; padding: 12px; background-color: #2575fc; border: none;
      color: white; border-radius: 8px; font-size: 16px; cursor: pointer; }
    button:hover { background-color: #6a11cb; }
    .add-destination {
      display: block;
      text-align: center;
      margin-top: 10px;
      font-size: 14px;
      text-decoration: none;
      color: #2575fc;
    }
    .add-destination:hover {
      text-decoration: underline;
    }
  </style>
</head>
<body>
<div class="container">
  <h1><%= isEdit ? "Modifier" : "Ajouter" %> un Hébergement</h1>

  <form action="adminAccommodations?action=<%= isEdit ? "update" : "create" %>" method="post">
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

    <label>Destination :</label>
    <select name="destinationId" required>
      <option value="">-- Choisir une destination --</option>
      <% for (com.tripplanner.models.Destination d : destinations) { %>
      <option value="<%= d.getId() %>"
              <%= isEdit && acc.getDestination() != null && acc.getDestination().getId().equals(d.getId()) ? "selected" : "" %>>
        <%= d.getCity() %>
      </option>
      <% } %>
    </select>

    <!-- Lien pour créer une nouvelle destination -->
    <a href="adminDestinations?action=create" class="add-destination">
      ➕ Ajouter une nouvelle destination
    </a>

    <button type="submit"><%= isEdit ? "Mettre à jour" : "Créer" %></button>
  </form>
</div>
</body>
</html>
