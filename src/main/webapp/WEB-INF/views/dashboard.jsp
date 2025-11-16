<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Tableau de bord - Trip Planner</title>
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;500;700&display=swap" rel="stylesheet">
    <style>
        body { margin:0; font-family:'Roboto', sans-serif; background:#f4f6f8; display:flex; }
        nav { width:230px; background:#2575fc; color:white; height:100vh; flex-direction:column; padding-top:25px; position:fixed; }
        nav h2 { text-align:center; margin-bottom:40px; }
        nav a { color:white; text-decoration:none; padding:12px 25px; display:block; transition:0.3s; }
        nav a:hover { background:#6a11cb; }
        .main { margin-left:230px; flex-grow:1; padding:30px; }
        header { background:#fff; padding:15px 30px; border-radius:12px; box-shadow:0 2px 10px rgba(0,0,0,0.1); margin-bottom:25px; display:flex; justify-content:space-between; align-items:center; }
        .btn { background:#2575fc; color:#fff; border:none; padding:10px 16px; border-radius:6px; cursor:pointer; text-decoration:none; }
        .btn:hover { background:#6a11cb; }
        .section { background:white; padding:20px; border-radius:12px; margin-bottom:20px; box-shadow:0 4px 12px rgba(0,0,0,0.08); }
        .trip-card { background:#fff; border-radius:12px; box-shadow:0 4px 12px rgba(0,0,0,0.1); padding:15px; margin-bottom:12px; }
        .trip-card:hover { transform:scale(1.01); transition:0.3s; }
        .trip-links a { color:#2575fc; text-decoration:none; margin-right:10px; }
        table { width:100%; border-collapse:collapse; margin-top:10px; }
        table th, table td { border:1px solid #ddd; padding:8px; text-align:center; }
        table th { background-color:#f2f2f2; color:#333; }
    </style>
</head>
<body>

<nav>
    <h2>Trip Planner</h2>
    <a href="dashboard"> Tableau de bord</a>
    <a href="trips?action=list"> Mes voyages</a>
    <a href="logout"> Déconnexion</a>
</nav>

<div class="main">
    <header>
        <h1>Bienvenue, ${sessionScope.utilisateur.fullName}</h1>
        <a href="manageTrip?action=add" class="btn">➕ Créer un voyage</a>
    </header>

    <div class="section">
        <h2> Mes Voyages</h2>
        <c:choose>
            <c:when test="${empty trips}">
                <p>Aucun voyage pour l’instant.</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="trip" items="${trips}">
                    <div class="trip-card">
                        <strong>${trip.title}</strong> <br>
                         Du ${trip.startDate} au ${trip.endDate} <br>
                         Budget : ${trip.estimatedBudget} MAD

                        <h4> Hébergements</h4>
                        <c:forEach var="acc" items="${accommodationsMap[trip.id]}">
                            <p>${acc.name} - ${acc.address}</p>
                        </c:forEach>

                        <h4>Activités</h4>
                        <c:forEach var="act" items="${activitiesMap[trip.id]}">
                            <p>${act.name} - ${act.destination.city} - ${act.price} MAD</p>
                        </c:forEach>

                        <h4> Transports</h4>
                        <c:forEach var="tr" items="${transportationsMap[trip.id]}">
                            <p>${tr.type}: ${tr.departure} → ${tr.arrival} (${tr.departureTime})</p>
                        </c:forEach>

                        <h4> Matchs</h4>
                        <c:forEach var="m" items="${matchesMap[trip.id]}">
                            <p>${m.teamA} vs ${m.teamB} - Stade: ${m.stadium} - ${m.date} ${m.time}</p>
                        </c:forEach>

                        <h4> Événements</h4>
                        <c:forEach var="e" items="${eventsMap[trip.id]}">
                            <p>${e.name} - ${e.venue} - ${e.startTime}</p>
                        </c:forEach>

                        <div class="trip-links">
                            <a href="planning?tripId=${trip.id}">🗺 Voir Planning</a>
                            <a href="manageTrip?action=edit&id=${trip.id}">✏ Modifier</a>
                            <a href="manageTrip?action=delete&id=${trip.id}" onclick="return confirm('Supprimer ce voyage ?')">🗑 Supprimer</a>

                        </div>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </div>
</div>
</body>
</html>
