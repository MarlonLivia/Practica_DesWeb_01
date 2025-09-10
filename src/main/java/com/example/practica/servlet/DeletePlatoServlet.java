package com.example.practica.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

@WebServlet("/deletePlato")
public class DeletePlatoServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");

        if (idStr == null) {
            response.sendRedirect("listPlatos");
            return;
        }

        try {
            int id = Integer.parseInt(idStr);

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/restaurante", "root", "");

            String sql = "DELETE FROM Plato WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();
            ps.close();
            con.close();

            response.sendRedirect("listPlatos");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error al eliminar plato: " + e.getMessage());
        }
    }
}
