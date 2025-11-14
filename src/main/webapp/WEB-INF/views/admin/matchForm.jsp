<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%
    com.tripplanner.models.Match match = (com.tripplanner.models.Match) request.getAttribute("match");
    boolean edit = (match != null);
%>

<html>
<style>
    body { font-family: Arial, sans-serif; background: #f5f5f5; padding: 30px; }
    h1 { text-align: center; color: #333; }
    form { background: #fff; padding: 20px; max-width: 600px; margin: auto; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
    label { display: block; margin-top: 15px; font-weight: bold; }
    input { width: 100%; padding: 8px; margin-top: 5px; border-radius: 4px; border: 1px solid #ccc; }
    button { margin-top: 20px; padding: 10px 20px; background: #9C27B0; color: #fff; border: none; border-radius: 4px; cursor: pointer; }
    button:hover { background: #7B1FA2; }
    a { display: block; text-align: center; margin-top: 15px; color: #555; text-decoration: none; }
    a:hover { text-decoration: underline; }
</style>
<head>
    <title><%= edit ? "Modifier" : "Ajouter" %> un Match</title>
</head>

<body>
<jsp:include page="navbar.jsp" />

<h2><%= edit ? "Modifier" : "Ajouter" %> un match</h2>

<form action="adminmatches?action=<%= edit ? "update" : "create" %>" method="post">

    <% if (edit) { %>
    <input type="hidden" name="id" value="<%= match.getId() %>">
    <% } %>

    <label>Équipe A :</label>
    <input type="text" name="teamA" value="<%= edit ? match.getTeamA() : "" %>" required><br>

    <label>Équipe B :</label>
    <input type="text" name="teamB" value="<%= edit ? match.getTeamB() : "" %>" required><br>

    <label>Stade :</label>
    <select name="stadeId" required>
        <option value="">-- Choisir un stade --</option>
        <c:forEach var="s" items="${stades}">
            <option value="${s.id}"
                    <%= edit && match.getStade().getId().equals(((com.tripplanner.models.Stade)pageContext.findAttribute("s")).getId()) ? "selected" : "" %>>
                    ${s.nom} - ${s.ville}
            </option>
        </c:forEach>
    </select>

    <a href="adminStades">Créer un stade</a><br>

    <label>Date :</label>
    <input type="date" name="date" value="<%= edit ? match.getDate() : "" %>" required><br>

    <label>Heure :</label>
    <input type="time" name="time" value="<%= edit ? match.getTime() : "" %>" required><br>

    <label>Tournoi :</label>
    <input type="text" name="tournament" value="CAN 2025" readonly><br>

    <button type="submit"><%= edit ? "Mettre à jour" : "Ajouter" %></button>
</form>

</body>
</html>
