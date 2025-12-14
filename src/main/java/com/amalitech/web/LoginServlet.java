package com.amalitech.web;

import com.amalitech.services.UserServices;
import com.amalitech.models.UserModel;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserServices userServices = new UserServices();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserModel user = userServices.login(email, password);

        if (user != null) {
            response.getWriter().println("Login successful. Welcome " + user.getUsername());
        } else {
            response.getWriter().println("Invalid email or password");
        }
    }
}

