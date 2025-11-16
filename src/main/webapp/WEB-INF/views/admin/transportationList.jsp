<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Transportations - Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">
</head>
<body>
<jsp:include page="navbar.jsp" />

<div class="container">
    <h1>Transportations</h1>
    <a href="adminTransportations?action=create" class="btn-add">+ Ajouter un moyen de transport</a>

    <table class="styled-table">
        <thead>
        <tr>
            <th>ID</th>
            <th>Type</th>
            <th>Départ</th>
            <th>Arrivée</th>
            <th>Prix</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="t" items="${transportations}">
            <tr>
                <td>${t.id}</td>
                <td>${t.type}</td>
                <td>${t.departure}</td>
                <td>${t.arrival}</td>
                <td>${t.price}</td>

                <td>
                    <a href="adminTransportations?action=edit&id=${t.id}" class="btn-edit">✏️</a>
                    <a href="adminTransportations?action=delete&id=${t.id}" class="btn-delete"
                       onclick="return confirm('Supprimer ce transport ?');">🗑️</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
