<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.tripplanner.models.Trip"%>
<%
    Trip trip = (Trip) request.getAttribute("trip");
%>
<html>
<head>
    <title>Modifier Voyage</title>
    <style>
        body {
            font-family: 'Roboto', sans-serif;
            background-color: #f4f6f8;
            margin: 0;
            padding: 20px;
        }
        .container {
            background: #fff;
            padding: 30px;
            border-radius: 12px;
            width: 500px;
            margin: auto;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        }
        h1 {
            text-align: center;
            margin-bottom: 20px;
            color: #333;
        }
        label {
            display: block;
            margin-top: 15px;
            font-weight: bold;
        }
        input {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            border-radius: 6px;
            border: 1px solid #ccc;
            font-size: 14px;
        }
        button {
            margin-top: 20px;
            width: 100%;
            padding: 12px;
            background-color: #2575fc;
            border: none;
            color: white;
            font-size: 16px;
            border-radius: 8px;
            cursor: pointer;
        }
        button:hover {
            background-color: #6a11cb;
        }
        a {
            display: inline-block;
            margin-top: 15px;
            text-decoration: none;
            color: #2575fc;
        }
        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<div class="container">
    <h1>Modifier le voyage</h1>
    <form action="trips?action=update" method="post">
        <input type="hidden" name="id" value="${trip.id}">

        <label for="title">Titre :</label>
        <input type="text" name="title" id="title" value="${trip.title}" required>

        <label for="startDate">Date de début :</label>
        <input type="date" name="startDate" id="startDate" value="${trip.startDate}" required>

        <label for="endDate">Date de fin :</label>
        <input type="date" name="endDate" id="endDate" value="${trip.endDate}" required>

        <label for="estimatedBudget">Budget estimé :</label>
        <input type="number" name="estimatedBudget" id="estimatedBudget" step="0.01" value="${trip.estimatedBudget}" required>

        <button type="submit">Mettre à jour</button>
    </form>
    <a href="trips?action=list">← Retour à la liste des voyages</a>
</div>

</body>
</html>
