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
    <title>${trip != null ? "Modifier le voyage" : "Créer un nouveau voyage"}</title>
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
<h1>${trip != null ? "Modifier le voyage" : "Créer un nouveau voyage"}</h1>

<form action="manageTrip" method="post">
    <input type="hidden" name="action" value="${trip != null ? "edit" : "add"}"/>
    <c:if test="${trip != null}">
        <input type="hidden" name="id" value="${trip.id}"/>
    </c:if>
    <input type="hidden" name="userId" value="${user.id}"/>

    <label>Titre du voyage :</label>
    <input type="text" name="title" value="${trip != null ? trip.title : ''}" required>

    <label>Date de début :</label>
    <input type="date" name="startDate" value="${trip != null ? trip.startDate : ''}" required>

    <label>Date de fin :</label>
    <input type="date" name="endDate" value="${trip != null ? trip.endDate : ''}" required>

    <label>Budget estimé :</label>
    <input type="number" name="estimatedBudget" step="0.01" value="${trip != null ? trip.estimatedBudget : ''}" required>

    <label>Choisir les destinations :</label>
    <select name="destinationIds" multiple class="multi-select" required>
        <c:forEach var="dest" items="${destinations}">
            <option value="${dest.id}" <c:if test="${trip != null && trip.destinations.contains(dest)}">selected</c:if>>
                    ${dest.city}, ${dest.country}
            </option>
        </c:forEach>
    </select>

    <label>Choisir les événements :</label>
    <select name="eventIds" multiple class="multi-select">
        <c:forEach var="ev" items="${events}">
            <option value="${ev.id}" <c:if test="${trip != null && trip.events.contains(ev)}">selected</c:if>>
                    ${ev.name}
            </option>
        </c:forEach>
    </select>

    <button type="submit">${trip != null ? "Mettre à jour" : "Créer le voyage"}</button>
</form>

<a href="manageTrip" style="display:block; text-align:center; margin-top:20px;">← Retour à la liste</a>
</body>
</html>
