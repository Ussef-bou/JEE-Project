<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<style>
    body { font-family: Arial, sans-serif; background: #f5f5f5; padding: 30px; }
    h2 { text-align: center; color: #333; }
    form {
        background: #fff; padding: 20px; max-width: 500px;
        margin: 20px auto; border-radius: 8px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }
    label { display: block; margin-top: 15px; font-weight: bold; }
    input, select { width: 100%; padding: 8px; margin-top: 5px; border-radius: 4px; border: 1px solid #ccc; }
    button {
        margin-top: 20px; padding: 10px 20px;
        background: #0d6efd; color: white; border: none; border-radius: 4px;
        cursor: pointer; font-weight: bold;
    }
    button:hover { background: #0b5ed7; }
    a { display: block; text-align: center; margin-top: 15px; color: #0d6efd; text-decoration: none; }
    a:hover { text-decoration: underline; }
</style>

<h2>${user != null ? "Modifier" : "Ajouter"} un utilisateur</h2>

<form action="manageUser" method="post">
    <c:if test="${user != null}">
        <input type="hidden" name="id" value="${user.id}" />
    </c:if>

    <label>Nom :</label>
    <input type="text" name="nom" value="${user != null ? user.fullName : ''}" required />

    <label>Email :</label>
    <input type="email" name="email" value="${user != null ? user.email : ''}" required />

    <label>Mot de passe :</label>
    <input type="password" name="password" required />

    <label>Rôle :</label>
    <select name="role">
        <option value="ADMIN" ${user != null && user.role == 'ADMIN' ? 'selected' : ''}>ADMIN</option>
        <option value="USER" ${user != null && user.role == 'USER' ? 'selected' : ''}>USER</option>
    </select>

    <button type="submit" name="action" value="${user != null ? 'edit' : 'add'}">
        Enregistrer
    </button>
</form>
<a href="manageUser">← Retour à la liste des utilisateurs</a>
