<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.tripplanner.models.Event"%>
<%
  Event event = (Event) request.getAttribute("event");
%>
<html>
<head>
  <title>Modifier Événement</title>
</head>
<body>
<h1>Modifier l'événement</h1>
<form action="events?action=update" method="post">
  <input type="hidden" name="id" value="${event.id}">
  <label>Nom : </label>
  <input type="text" name="name" value="${event.name}" required><br><br>

  <label>Date : </label>
  <input type="date" name="date" value="${event.date}" required><br><br>

  <label>Prix : </label>
  <input type="number" name="price" step="0.01" value="${event.price}" required><br><br>

  <label>Lieu : </label>
  <input type="text" name="location" value="${event.location}" required><br><br>

  <button type="submit">Mettre à jour</button>
</form>
<a href="events?action=list">Retour à la liste</a>
</body>
</html>
