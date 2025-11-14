<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<style>
    /* ========== NAVBAR ADMIN ========== */
    .admin-navbar {
        display: flex;
        justify-content: space-between;
        align-items: center;
        background-color: #0d6efd;
        padding: 12px 30px;
        color: white;
        box-shadow: 0 2px 5px rgba(0,0,0,0.1);
    }

    .admin-navbar .brand {
        color: white;
        font-weight: 600;
        font-size: 20px;
        text-decoration: none;
    }

    .admin-navbar ul {
        list-style: none;
        display: flex;
        margin: 0;
        padding: 0;
        gap: 15px;
    }

    .admin-navbar ul li a {
        color: white;
        text-decoration: none;
        font-weight: 500;
        transition: background 0.2s, color 0.2s;
        padding: 6px 10px;
        border-radius: 4px;
    }

    .admin-navbar ul li a:hover {
        background-color: white;
        color: #0d6efd;
    }

    hr.nav-separator {
        border: none;
        border-bottom: 2px solid #ddd;
        margin: 0;
    }
</style>

<nav class="admin-navbar">
    <div class="navbar-left">
        <a href="${pageContext.request.contextPath}/admin/dashboard" class="brand">TripPlanner Admin</a>
    </div>

    <div class="navbar-right">
        <ul>
            <li><a href="${pageContext.request.contextPath}/dashboard">🏠 Accueil</a></li>
            <li><a href="${pageContext.request.contextPath}/manageUser?action=list">👥 Utilisateurs</a></li>
            <li><a href="${pageContext.request.contextPath}/trips?action=list">🌍 Voyages</a></li>
            <li><a href="${pageContext.request.contextPath}/adminActivities?action=list">🎯 Activités</a></li>
            <li><a href="${pageContext.request.contextPath}/adminEvent?action=list">🏟️ Événements</a></li>
            <li><a href="${pageContext.request.contextPath}/adminDestinations?action=list">📍 Destinations</a></li>
            <li><a href="${pageContext.request.contextPath}/adminAccommodations?action=list">🏨 Hébergements</a></li>
            <li><a href="${pageContext.request.contextPath}/adminTransportations?action=list">🚗 Transports</a></li>
            <li><a href="${pageContext.request.contextPath}/adminmatches?action=list">⚽ Matchs</a></li>
            <li><a href="${pageContext.request.contextPath}/logout">🚪 Déconnexion</a></li>
        </ul>
    </div>
</nav>
<hr class="nav-separator">
