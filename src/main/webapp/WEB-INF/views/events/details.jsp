<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Détails de l'Événement</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f8f9fa;
            margin: 40px;
            color: #333;
        }

        .card {
            width: 600px;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 0 15px rgba(0,0,0,0.1);
        }

        h1 {
            text-align: center;
            color: #007bff;
        }

        .info {
            margin: 15px 0;
        }

        .info label {
            font-weight: bold;
            display: inline-block;
            width: 150px;
            color: #555;
        }

        .buttons {
            text-align: center;
            margin-top: 30px;
        }

        .btn {
            display: inline-block;
            padding: 10px 18px;
            margin: 0 10px;
            border-radius: 6px;
            text-decoration: none;
            font-weight: bold;
            transition: 0.3s;
        }

        .btn-primary { background-color: #007bff; color: white; }
        .btn-warning { background-color: #ffc107; color: black; }
        .btn-secondary { background-color: #6c757d; color: white; }

        .btn:hover { opacity: 0.85; }
    </style>
</head>

<body>
<div class="card">
    <h1>${event.name}</h1>

    <div class="info"><label>Type :</label> ${event.type}</div>
    <div class="info"><label>Lieu :</label> ${event.venue}</div>
    <div class="info"><label>Date de début :</label> ${event.startTime}</div>
    <div class="info"><label>Date de fin :</label> ${event.endTime}</div>
    <div class="info"><label>Prix :</label> ${event.price} €</div>
    <div class="info"><label>Description :</label><br>${event.description}</div>

    <div class="buttons">
        <a href="events?action=edit&id=${event.id}" class="btn btn-warning">Modifier</a>
        <a href="events?action=list" class="btn btn-secondary">Retour à la liste</a>
    </div>
</div>
</body>
</html>
