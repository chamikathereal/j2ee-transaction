package lk.jiat.ee.jta.servlet;

import jakarta.ejb.EJB;
import jakarta.persistence.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.jiat.ee.jta.ejb.local.UserBean;

import java.io.IOException;

@WebServlet("/home")
public class Home extends HttpServlet {

    @EJB
    UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        userBean.register("Chamika", "chami@gmail.com", "1234", "0703227990");
        response.sendRedirect("index.jsp");
    }
}
