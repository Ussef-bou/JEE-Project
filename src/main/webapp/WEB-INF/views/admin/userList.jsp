<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<style>
    body { font-family: Arial, sans-serif; background: #f5f5f5; padding: 30px; }
    h2 { text-align: center; color: #333; margin-bottom: 20px; }
    a.add-user {
        display: inline-block; margin-bottom: 15px;
        padding: 8px 12px; background: #0d6efd; color: white; border-radius: 4px;
        text-decoration: none; font-weight: bold;
    }
    a.add-user:hover { background: #0b5ed7; }
    table {
        width: 100%; border-collapse: collapse; background: #fff;
        box-shadow: 0 0 10px rgba(0,0,0,0.1); border-radius: 8px; overflow: hidden;
    }
    th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }
    th { background: #0d6efd; color: white; }
    tr:hover { background: #f1f1f1; }
    a.action-link {
        margin-right: 10px; color: #0d6efd; text-decoration: none; font-weight: bold;
    }
    a.action-link:hover { text-decoration: underline; }
</style>

<h2>Liste des utilisateurs</h2>
<a href="manageUser?action=add" class="add-user">➕ Ajouter un utilisateur</a>

<table>
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Email</th>
        <th>Rôle</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="u" items="${users}">
        <tr>
            <td>${u.id}</td>
            <td>${u.fullName}</td>
            <td>${u.email}</td>
            <td>${u.role}</td>
            <td>
                <a href="manageUser?action=edit&id=${u.id}" class="action-link">Modifier</a>
                <a href="manageUser?action=delete&id=${u.id}" class="action-link"
                   onclick="return confirm('Voulez-vous vraiment supprimer cet utilisateur ?');">
                    Supprimer
                </a>
            </td>
        </tr>
    </c:forEach>
</table>
