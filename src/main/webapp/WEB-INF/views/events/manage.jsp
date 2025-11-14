<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>${event != null ? "Modifier" : "Créer"} un Événement</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f8f9fa;
            margin: 40px;
            color: #333;
        }

        form {
            background: white;
            padding: 25px;
            border-radius: 10px;
            width: 500px;
            margin: auto;
            box-shadow: 0 0 15px rgba(0,0,0,0.1);
        }

        h1 {
            text-align: center;
            color: #007bff;
        }

        label {
            display: block;
            margin-top: 15px;
            font-weight: bold;
        }

        input, textarea, select {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
            border-radius: 6px;
            border: 1px solid #ccc;
        }

        button {
            margin-top: 20px;
            width: 100%;
            padding: 10px;
            border: none;
            background: #007bff;
            color: white;
            font-size: 16px;
            border-radius: 6px;
            cursor: pointer;
        }

        button:hover {
            background: #0056b3;
        }

        a {
            display: block;
            text-align: center;
            margin-top: 15px;
            text-decoration: none;
            color: #555;
        }

        a:hover { text-decoration: underline; }
    </style>
</head>

<body>
<h1>${event != null ? "Modifier" : "Créer"} un Événement</h1>

<form action="events?action=${event != null ? 'update' : 'create'}" method="post">
    <c:if test="${event != null}">
        <input type="hidden" name="id" value="${event.id}">
    </c:if>

    <label>Titre :</label>
    <input type="text" name="title" value="${event.name}" required>

    <label>Type :</label>
    <input type="text" name="type" value="${event.type}" required>

    <label>Lieu :</label>
    <input type="text" name="venue" value="${event.venue}" required>

    <label>Date et heure de début :</label>
    <input type="datetime-local" name="startDate" value="${event.startTime}" required>

    <label>Date et heure de fin :</label>
    <input type="datetime-local" name="endDate" value="${event.endTime}" required>

    <label>Prix (€) :</label>
    <input type="number" name="price" step="0.01" value="${event.price}" required>

    <label>Description :</label>
    <textarea name="description" rows="3">${event.description}</textarea>

    <button type="submit">${event != null ? "Mettre à jour" : "Créer"}</button>
</form>

<a href="events?action=list">← Retour à la liste des événements</a>
</body>
</html>
