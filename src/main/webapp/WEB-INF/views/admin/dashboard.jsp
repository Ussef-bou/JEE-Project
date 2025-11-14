<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard Admin - Trip Planner</title>
<%--    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/dash.css">--%>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f9f9f9;
            color: #333;
        }

        header {
            background-color: #4CAF50;
            color: white;
            padding: 15px;
            text-align: center;
            border-radius: 5px;
            margin-bottom: 20px;
        }

        nav {
            display: flex;
            flex-wrap: wrap;
            gap: 10px;
            margin-bottom: 20px;
        }

        nav a {
            padding: 8px 12px;
            background-color: #eee;
            color: #333;
            text-decoration: none;
            border-radius: 4px;
            transition: background-color 0.2s;
        }

        nav a:hover {
            background-color: #ddd;
        }

        .container {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }

        .panel {
            background: white;
            border: 1px solid #ddd;
            border-radius: 5px;
            padding: 15px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.05);
        }

        .panel h2 {
            margin-top: 0;
            color: #4CAF50;
        }

        .btn {
            display: inline-block;
            padding: 8px 12px;
            margin: 5px 0;
            background-color: #4CAF50;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            transition: background-color 0.2s;
        }

        .btn:hover {
            background-color: #45a049;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 10px;
        }

        table th, table td {
            border: 1px solid #ddd;
            padding: 8px;
            text-align: center;
        }

        table th {
            background-color: #f2f2f2;
            color: #333;
        }

    </style>

</head>
<body>
<header>
    <h1>Dashboard Administrateur</h1>
    <p>Bienvenue, ${sessionScope.user.fullName}</p>
</header>

<nav>
    <a href="admin/dashboard">🏠 Accueil</a>
    <a href="manageUser?action=list">👥 Utilisateurs</a>
    <a href="trips?action=list">🌍 Voyages</a>
    <a href="adminActivities?action=list">🎯 Activités</a>
    <a href="adminEvent?action=list">🏟️ Événements</a>
    <a href="adminDestinations?action=list">📍 Destinations</a>
    <a href="adminAccommodations?action=list">🏨 Hébergements</a>
    <a href="adminTransportations?action=list">🚗 Transports</a>
    <a href="adminmatches?action=list">⚽ Matchs</a>
    <a href="logout">🚪 Déconnexion</a>
</nav>

<div class="container">

    <!-- Panel Utilisateurs -->
    <div class="panel">
        <h2>👥 Utilisateurs</h2>
        <a href="manageUser?action=add" class="btn">➕ Ajouter</a>
        <table>
            <tr><th>ID</th><th>Nom</th><th>Email</th><th>Rôle</th><th>Actions</th></tr>
            <c:forEach var="u" items="${users}">
                <tr>
                    <td>${u.id}</td>
                    <td>${u.fullName}</td>
                    <td>${u.email}</td>
                    <td>${u.role}</td>
                    <td>
                        <a href="manageUser?action=edit&id=${u.id}">✏️</a>
                        <a href="manageUser?action=delete&id=${u.id}">🗑️</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>

    <!-- Panel Voyages -->
    <div class="panel">
        <h2>🌍 Voyages</h2>
        <a href="manageTrip?action=add" class="btn">➕ Créer un voyage</a>
        <table>
            <tr><th>ID</th><th>Titre</th><th>Début</th><th>Fin</th><th>Actions</th></tr>
            <c:forEach var="t" items="${trips}">
                <tr>
                    <td>${t.id}</td>
                    <td>${t.title}</td>
                    <td>${t.startDate}</td>
                    <td>${t.endDate}</td>
                    <td>
                        <a href="manageTrip?action=edit&id=${t.id}">✏️</a>
                        <a href="manageTrip?action=delete&id=${t.id}">🗑️</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>

    <!-- Panel Destinations -->
    <div class="panel">
        <h2>📍 Destinations</h2>
        <a href="adminDestinations?action=add" class="btn">➕ Ajouter</a>
        <table>
            <tr><th>ID</th><th>Ville</th><th>Pays</th><th>Voyage</th><th>Actions</th></tr>
            <c:forEach var="d" items="${destinations}">
                <tr>
                    <td>${d.id}</td>
                    <td>${d.city}</td>
                    <td>${d.country}</td>
                    <td>${d.trip.title}</td>
                    <td>
                        <a href="adminDestinations?action=edit&id=${d.id}">✏️</a>
                        <a href="adminDestinations?action=delete&id=${d.id}">🗑️</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>

    <!-- Panel Hébergements -->
    <div class="panel">
        <h2>🏨 Hébergements</h2>
        <a href="adminAccommodations?action=create" class="btn">➕ Ajouter</a>
        <table>
            <tr><th>ID</th><th>Nom</th><th>Adresse</th><th>Voyage</th><th>Actions</th></tr>
            <c:forEach var="h" items="${accommodations}">
                <tr>
                    <td>${h.id}</td>
                    <td>${h.name}</td>
                    <td>${h.address}</td>
                    <td>${h.trip != null ? h.trip.name : "—"}</td>
                    <td>
                        <a href="adminAccommodations?action=edit&id=${h.id}">✏️</a>
                        <a href="adminAccommodations?action=delete&id=${h.id}">🗑️</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>

    <!-- Panel Transports -->
    <div class="panel">
        <h2>🚗 Transports</h2>
        <a href="adminTransportations?action=create" class="btn">➕ Ajouter</a>
        <table>
            <tr><th>ID</th><th>Type</th><th>Départ</th><th>Arrivée</th><th>Date/Heure</th><th>Voyage</th><th>Actions</th></tr>
            <c:forEach var="tr" items="${transportations}">
                <tr>
                    <td>${tr.id}</td>
                    <td>${tr.type}</td>
                    <td>${tr.departure}</td>
                    <td>${tr.arrival}</td>
                    <td>${tr.departureTime}</td>
                    <td>${tr.trip != null ? tr.trip.name : "—"}</td>
                    <td>
                        <a href="transportations?action=edit&id=${tr.id}">✏️</a>
                        <a href="transportations?action=delete&id=${tr.id}">🗑️</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>

    <!-- Panel Activités -->
    <div class="panel">
        <h2>🎯 Activités</h2>
        <a href="adminActivities?action=create" class="btn">➕ Ajouter</a>
        <table>
            <tr><th>ID</th><th>Nom</th><th>Lieu</th><th>Prix</th><th>Voyage</th><th>Actions</th></tr>
            <c:forEach var="a" items="${activities}">
                <tr>
                    <td>${a.id}</td>
                    <td>${a.name}</td>
                    <td>${a.destination != null ? a.destination.city : "—"}</td>
                    <td>${a.price}</td>
                    <td>${a.trip != null ? a.trip.name : "—"}</td>
                    <td>
                        <a href="activities?action=edit&id=${a.id}">✏️</a>
                        <a href="activities?action=delete&id=${a.id}">🗑️</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>

    <!-- Panel Événements -->
    <div class="panel">
        <h2>🏟️ Événements</h2>
        <a href="events?action=create" class="btn">➕ Ajouter</a>
        <table>
            <tr><th>ID</th><th>Nom</th><th>Lieu</th><th>Date</th><th>Voyage</th><th>Actions</th></tr>
            <c:forEach var="e" items="${events}">
                <tr>
                    <td>${e.id}</td>
                    <td>${e.name}</td>
                    <td>${e.venue}</td>
                    <td>${e.startTime}</td>
                    <td>${e.trip != null ? e.trip.name : "—"}</td>
                    <td>
                        <a href="events?action=edit&id=${e.id}">✏️</a>
                        <a href="events?action=delete&id=${e.id}">🗑️</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>

    <!-- Panel Matchs -->
    <div class="panel">
        <h2>⚽ Matchs</h2>
        <a href="adminmatches?action=create" class="btn">➕ Ajouter</a>
        <table>
            <tr><th>ID</th><th>Équipe 1</th><th>Équipe 2</th><th>Stade</th><th>Date/Heure</th><th>Voyage</th><th>Actions</th></tr>
            <c:forEach var="m" items="${matches}">
                <tr>
                    <td>${m.id}</td>
                    <td>${m.teamA}</td>
                    <td>${m.teamB}</td>
                    <td>${m.stadium}</td>
                    <td>${m.time}</td>
                    <td>${m.trip != null ? m.trip.name : "—"}</td>
                    <td>
                        <a href="adminmatches?action=edit&id=${m.id}">✏️</a>
                        <a href="adminmatches?action=delete&id=${m.id}">🗑️</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>

</div>
</body>
</html>