<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
  com.tripplanner.models.User user = (com.tripplanner.models.User) session.getAttribute("utilisateur");
  if (user == null) {
    response.sendRedirect("login.jsp");
    return;
  }
%>
<html>
<head>
  <title>Créer un nouveau voyage</title>
  <style>
    body { font-family: Arial, sans-serif; background: #f5f5f5; padding: 30px; }
    h1 { text-align: center; color: #333; }
    form { background: #fff; padding: 20px; max-width: 700px; margin: auto; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
    label { display: block; margin-top: 15px; font-weight: bold; }
    input, select, button { width: 100%; padding: 8px; margin-top: 5px; border-radius: 4px; border: 1px solid #ccc; }
    button { background: #4CAF50; color: #fff; border: none; cursor: pointer; }
    button:hover { background: #45a049; }
    .multi-select { height: 150px; }
  </style>
</head>
<body>
<h1>Créer un nouveau voyage</h1>
<form action="trips?action=create" method="post">
  <label>Titre du voyage :</label>
  <input type="text" name="title" required>

  <label>Date de début :</label>
  <input type="date" name="startDate" required>

  <label>Date de fin :</label>
  <input type="date" name="endDate" required>

  <label>Ville de départ :</label>
  <input type="text" name="departureCity" required>

  <label>Choisir les destinations :</label>
  <select name="destinationIds" multiple class="multi-select" required>
    <c:forEach var="dest" items="${destinations}">
      <option value="${dest.id}">${dest.city}, ${dest.country}</option>
    </c:forEach>
  </select>

  <label>Choisir les activités :</label>
  <select name="activityIds" multiple class="multi-select">
    <c:forEach var="act" items="${activities}">
      <option value="${act.id}">${act.name} (${act.category}) à ${act.destination.city}</option>
    </c:forEach>
  </select>

  <button type="submit">Créer le voyage</button>
</form>
<a href="trips?action=list" style="display:block; text-align:center; margin-top:20px;">← Retour au dashboard</a>
</body>
</html>
