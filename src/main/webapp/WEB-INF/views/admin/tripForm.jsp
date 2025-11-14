<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>${trip != null ? "Modifier" : "Ajouter"} un Voyage</title>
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
            width: 400px;
            margin: auto;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        }

        h1 {
            text-align: center;
            margin-bottom: 20px;
        }

        label {
            display: block;
            margin-top: 15px;
            font-weight: bold;
        }

        input, select {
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
    </style>
</head>
<body>
<div class="container">
    <h1>${trip != null ? "Modifier" : "Ajouter"} un Voyage</h1>
    <form action="manageTrip" method="post">
        <input type="hidden" name="action" value="${trip != null ? 'edit' : 'add'}"/>
        <c:if test="${trip != null}">
            <input type="hidden" name="id" value="${trip.id}"/>
        </c:if>

        <label for="name">Titre du voyage</label>
        <input type="text" name="name" id="name" value="${trip != null ? trip.title : ''}" required/>

        <label for="startDate">Date de début</label>
        <input type="date" name="startDate" id="startDate" value="${trip != null ? trip.startDate : ''}" required/>

        <label for="endDate">Date de fin</label>
        <input type="date" name="endDate" id="endDate" value="${trip != null ? trip.endDate : ''}" required/>

        <label for="budget">Budget estimé</label>
        <input type="number" step="0.01" name="budget" id="budget" value="${trip != null ? trip.estimatedBudget : ''}" required/>

        <label for="userId">Utilisateur</label>
        <select name="userId" id="userId" required>
            <c:forEach var="user" items="${allUsers}">
                <option value="${user.id}" ${trip != null && trip.user.id == user.id ? 'selected' : ''}>
                        ${user.fullName} (${user.role})
                </option>
            </c:forEach>
        </select>

        <button type="submit">${trip != null ? "Mettre à jour" : "Ajouter"}</button>
    </form>
</div>
</body>
</html>
