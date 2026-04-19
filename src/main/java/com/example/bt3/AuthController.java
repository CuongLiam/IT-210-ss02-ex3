package com.example.bt3;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class AuthController extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, jakarta.servlet.ServletException {

        String u = req.getParameter("username");
        String p = req.getParameter("password");

        if ("admin".equals(u) && "admin123".equals(p)) {
            HttpSession s = req.getSession();
            s.setAttribute("loggedUser", "admin");
            s.setAttribute("role", "ADMIN");
            resp.sendRedirect(req.getContextPath() + "/orders");

        } else if ("staff".equals(u) && "staff123".equals(p)) {
            HttpSession s = req.getSession();
            s.setAttribute("loggedUser", "staff");
            s.setAttribute("role", "STAFF");
            resp.sendRedirect(req.getContextPath() + "/orders");

        } else {
            req.setAttribute("error", "Sai tài khoản hoặc mật khẩu");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }
}