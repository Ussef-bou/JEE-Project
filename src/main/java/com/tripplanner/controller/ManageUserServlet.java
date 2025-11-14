package com.tripplanner.controller;

import com.tripplanner.models.User;
import com.tripplanner.services.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/manageUser")
public class ManageUserServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            request.getRequestDispatcher("/WEB-INF/views/admin/userForm.jsp").forward(request, response);
            return;
        }

        if ("edit".equals(action)) {
            Long id = Long.parseLong(request.getParameter("id"));
            User user = userService.getUserById(id);
            request.setAttribute("user", user);
            request.getRequestDispatcher("/WEB-INF/views/admin/userForm.jsp").forward(request, response);
            return;
        }

        if ("delete".equals(action)) {
            Long id = Long.parseLong(request.getParameter("id"));
            userService.deleteUser(id);
            response.sendRedirect("manageUser");
            return;
        }

        // Liste de tous les utilisateurs
        List<User> users = userService.getAllUsers();
        request.setAttribute("users", users);
        request.getRequestDispatcher("/WEB-INF/views/admin/userList.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        User user = new User();
        user.setFullName(request.getParameter("nom"));
        user.setEmail(request.getParameter("email"));
        user.setRole(request.getParameter("role"));
        user.setPasswordHash(request.getParameter("password")); // hibernate hash à gérer si nécessaire

        if ("add".equals(action)) {
            userService.saveUser(user);
        } else if ("edit".equals(action)) {
            user.setId(Long.parseLong(request.getParameter("id")));
            userService.updateUser(user);
        }

        response.sendRedirect("manageUser");
    }
}
