package com.amalitech.web;

import com.amalitech.enumerators.Roles;
import com.amalitech.services.UserServices;
import com.amalitech.models.UserModel;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserServices userServices = new UserServices();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        Roles role = Roles.valueOf(request.getParameter("role").toUpperCase());

        UserModel user = userServices.register(username, password, email, role);

        response.getWriter().println("User registered: " + user.getUsername());
    }
}
