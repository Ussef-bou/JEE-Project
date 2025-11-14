<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
  com.tripplanner.models.User user = (com.tripplanner.models.User) session.getAttribute("utilisateur");
  if (user == null) { response.sendRedirect("login.jsp"); return; }
  com.tripplanner.models.Trip trip = (com.tripplanner.models.Trip) request.getAttribute("trip");
  java.util.Map<String, java.util.List<String>> planning = (java.util.Map<String, java.util.List<String>>) request.getAttribute("planning");
%>
<html>
<head>
  <title>Planning du voyage - ${trip.title}</title>
  <style>
    body { font-family: Arial, sans-serif; background: #f5f5f5; padding: 30px; }
    h1, h2 { text-align: center; color: #333; }
    .day-plan { background: #fff; margin: 15px auto; padding: 15px; max-width: 800px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
    ul { list-style: none; padding-left: 0; }
    li { padding: 5px 0; border-bottom: 1px solid #eee; }
    .back-link { display: block; text-align: center; margin-top: 20px; color: #555; text-decoration: none; }
    .back-link:hover { text-decoration: underline; }
  </style>
</head>
<body>
<h1>Planning du voyage : ${trip.title}</h1>
<h2>Budget estimé : ${trip.estimatedBudget} €</h2>

<c:forEach var="entry" items="${planning}">
  <div class="day-plan">
    <h3>${entry.key}</h3>
    <ul>
      <c:forEach var="item" items="${entry.value}">
        <li>${item}</li>
      </c:forEach>
    </ul>
  </div>
</c:forEach>

<a href="trips?action=list" class="back-link">← Retour au dashboard</a>
</body>
</html>
