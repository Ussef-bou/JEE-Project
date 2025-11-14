<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Activities - Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">
</head>
<body>
<jsp:include page="navbar.jsp" />

<div class="container">
    <h1>Activities</h1>
    <a href="adminActivities?action=create" class="btn-add">+ Ajouter une activité</a>

    <table class="styled-table">
        <thead>
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Lieu</th>
            <th>Prix</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="a" items="${activities}">
            <tr>
                <td>${a.id}</td>
                <td>${a.nom}</td>
                <td>${a.lieu}</td>
                <td>${a.prix}</td>
                <td>
                    <a href="adminActivities?action=edit&id=${a.id}" class="btn-edit">✏️</a>
                    <a href="adminActivities?action=delete&id=${a.id}" class="btn-delete"
                       onclick="return confirm('Supprimer cette activité ?');">🗑️</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
