<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Créer un Événement</title>
</head>
<body>
<h1>Ajouter un événement</h1>
<form action="events?action=create" method="post">
  <label>Nom : </label>
  <input type="text" name="name" required><br><br>

  <label>Date : </label>
  <input type="date" name="date" required><br><br>

  <label>Prix : </label>
  <input type="number" name="price" step="0.01" required><br><br>

  <label>Lieu : </label>
  <input type="text" name="location" required><br><br>

  <button type="submit">Ajouter</button>
</form>
<a href="events?action=list">Retour à la liste</a>
</body>
</html>
