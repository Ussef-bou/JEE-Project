<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard Admin - Trip Planner</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f9f9f9; color: #333; }
        header { background-color: #4CAF50; color: white; padding: 15px; text-align: center; border-radius: 5px; margin-bottom: 20px; }
        nav { display: flex; flex-wrap: wrap; gap: 10px; margin-bottom: 20px; }
        nav a { padding: 8px 12px; background-color: #eee; color: #333; text-decoration: none; border-radius: 4px; transition: background-color 0.2s; }
        nav a:hover { background-color: #ddd; }
        .container { display: grid; grid-template-columns: 1fr 1fr; gap: 20px; }
        .panel { background: white; border: 1px solid #ddd; border-radius: 5px; padding: 15px; box-shadow: 0 2px 4px rgba(0,0,0,0.05); }
        .panel h2 { margin-top: 0; color: #4CAF50; }
        .btn { display: inline-block; padding: 8px 12px; margin: 5px 0; background-color: #4CAF50; color: white; text-decoration: none; border-radius: 4px; transition: background-color 0.2s; }
        .btn:hover { background-color: #45a049; }
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        table th, table td { border: 1px solid #ddd; padding: 8px; text-align: center; }
        table th { background-color: #f2f2f2; color: #333; }
    </style>
</head>
<body>
<header>
    <h1>Dashboard Administrateur</h1>
    <p>Bienvenue, ${sessionScope.utilisateur.fullName}</p>
</header>

<nav>
    <a href="admin/dashboard"> Accueil</a>
    <a href="manageUser?action=list"> Utilisateurs</a>
    <a href="trips?action=list">Voyages</a>
    <a href="adminActivities?action=list"> Activités</a>
    <a href="adminEvent?action=list"> Événements</a>
    <a href="adminDestinations?action=list"> Destinations</a>
    <a href="adminAccommodations?action=list"> Hébergements</a>
    <a href="adminTransportations?action=list"> Transports</a>
    <a href="adminmatches?action=list"> Matchs</a>
    <a href="logout"> Déconnexion</a>
</nav>

<div class="container">


    <div class="panel">
        <h2>👥 Utilisateurs</h2>
        <a href="manageUser?action=add" class="btn"> Ajouter</a>
        <table>
            <tr><th>Nom</th><th>Email</th><th>Rôle</th><th>Actions</th></tr>
            <c:forEach var="u" items="${users}">
                <tr>
                    <td>${u.fullName}</td>
                    <td>${u.email}</td>
                    <td>${u.role}</td>
                    <td>
                        <a href="manageUser?action=edit&id=${u.id}">Modifier</a>
                        <a href="manageUser?action=delete&id=${u.id}">Suprimmer</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>


    <div class="panel">
        <h2> Voyages</h2>
        <a href="manageTrip?action=add" class="btn"> Créer un voyage</a>
        <table>
            <tr><th>Titre</th><th>Début</th><th>Fin</th><th>Actions</th></tr>
            <c:forEach var="t" items="${trips}">
                <tr>
                    <td>${t.title}</td>
                    <td>${t.startDate}</td>
                    <td>${t.endDate}</td>

                    <td>
                        <a href="manageTrip?action=edit&id=${t.id}">Modifier</a>
                        <a href="manageTrip?action=delete&id=${t.id}">Supprimer</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>


    <div class="panel">
        <h2> Destinations</h2>
        <a href="adminDestinations?action=add" class="btn"> Ajouter</a>
        <table>
            <tr><th>Ville</th><th>Pays</th><th>Voyage</th><th>Actions</th></tr>
            <c:forEach var="d" items="${destinations}">
                <tr>
                    <td>${d.city}</td>
                    <td>${d.country}</td>
                    <td><c:out value="${d.trip != null ? d.trip.title : '—'}"/></td>
                    <td>
                        <a href="adminDestinations?action=edit&id=${d.id}">Modifier</a>
                        <a href="adminDestinations?action=delete&id=${d.id}">Suprimmer</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>


    <div class="panel">
        <h2> Hébergements</h2>
        <a href="adminAccommodations?action=create" class="btn"> Ajouter</a>
        <table>
            <tr><th>Nom</th><th>Adresse</th><th>Voyage / Ville</th><th>Actions</th></tr>
            <c:forEach var="h" items="${accommodations}">
                <tr>
                    <td>${h.name}</td>
                    <td>${h.address}</td>
                    <td>
                        <c:choose>
                            <c:when test="${h.trip != null}">${h.trip.title}</c:when>
                            <c:when test="${h.destination != null}">${h.destination.city}</c:when>
                            <c:otherwise>—</c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <a href="adminAccommodations?action=edit&id=${h.id}">Modifier</a>
                        <a href="adminAccommodations?action=delete&id=${h.id}">Suprimmer</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>


    <div class="panel">
        <h2> Transports</h2>
        <a href="adminTransportations?action=create" class="btn"> Ajouter</a>
        <table>
            <tr><th>Type</th><th>Départ</th><th>Arrivée</th><th>Ville</th><th>Date/Heure</th><th>Voyage</th><th>Actions</th></tr>
            <c:forEach var="trp" items="${transportations}">
                <tr>
                    <td>${trp.type}</td>
                    <td>${trp.departure}</td>
                    <td>${trp.arrival}</td>
                    <td>${trp.city}</td>
                    <td>
                        <c:choose>
                            <c:when test="${trp.departureTime != null}">
                                <fmt:formatDate value="${trp.departureTime}" pattern="yyyy-MM-dd HH:mm"/>
                            </c:when>
                            <c:otherwise>—</c:otherwise>
                        </c:choose>
                    </td>
                    <td><c:out value="${trp.trip != null ? trp.trip.title : '—'}"/></td>
                    <td>
                        <a href="transportations?action=edit&id=${trp.id}">Editer</a>
                        <a href="transportations?action=delete&id=${trp.id}">Suprimmer</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>


    <div class="panel">
        <h2> Activités</h2>
        <a href="adminActivities?action=create" class="btn"> Ajouter</a>
        <table>
            <tr><th>Nom</th><th>Lieu</th><th>Prix</th><th>Voyage</th><th>Actions</th></tr>
            <c:forEach var="a" items="${activities}">
                <tr>
                    <td>${a.name}</td>
                    <td>
                        <c:choose>
                            <c:when test="${a.destination != null}">${a.destination.city}</c:when>
                            <c:when test="${not empty a.city}">${a.city}</c:when>
                            <c:otherwise>—</c:otherwise>
                        </c:choose>
                    </td>
                    <td>${a.price}</td>
                    <td><c:out value="${a.trip != null ? a.trip.title : '—'}"/></td>
                    <td>
                        <a href="activities?action=edit&id=${a.id}">Mdifier</a>
                        <a href="activities?action=delete&id=${a.id}">Suprimmer</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>


    <div class="panel">
        <h2> Événements</h2>
        <a href="adminEvent?action=create" class="btn"> Ajouter</a>
        <table>
            <tr><th>Nom</th><th>Lieu</th><th>Date</th><th>Voyage / Ville</th><th>Actions</th></tr>
            <c:forEach var="e" items="${events}">
                <tr>
                    <td>${e.name}</td>
                    <td>${e.venue}</td>
                    <td>${e.startTime}</td>

                    <td>
                        <c:choose>
                            <c:when test="${e.trip != null}">${e.trip.title}</c:when>
                            <c:when test="${e.destination != null}">${e.destination.city}</c:when>
                            <c:otherwise>—</c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <a href="adminEvent?action=edit&id=${e.id}">Modifier</a>
                        <form action="adminEvent?action=delete" method="post" style="display:inline;">
                            <input type="hidden" name="id" value="${e.id}">
                            <button type="submit">Supprimmer</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>


    <div class="panel">
        <h2> Matchs</h2>
        <a href="adminmatches?action=create" class="btn">Ajouter</a>
        <table>
            <tr><th>Équipe 1</th><th>Équipe 2</th><th>Stade</th><th>Date</th><th>Heure</th><th>Voyage</th><th>Actions</th></tr>
            <c:forEach var="m" items="${matches}">
                <tr>
                    <td>${m.teamA}</td>
                    <td>${m.teamB}</td>
                    <td><c:out value="${m.stade != null ? m.stade.nom : '—'}"/></td>
                    <td><c:out value="${m.date != null ? m.date : '—'}"/></td>
                    <td><c:out value="${m.time != null ? m.time : '—'}"/></td>
                    <td><c:out value="${m.trip != null ? m.trip.title : '—'}"/></td>
                    <td>
                        <a href="adminmatches?action=edit&id=${m.id}">Modifier</a>
                        <a href="adminmatches?action=delete&id=${m.id}">Supprimmer</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>

</div>
</body>
</html>
