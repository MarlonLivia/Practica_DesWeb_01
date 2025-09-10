package com.example.practica.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

@WebServlet("/addPlato")
public class AddPlatoServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        request.getRequestDispatcher("addPlato.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        String precioStr = request.getParameter("precio");

        try {
            double precio = Double.parseDouble(precioStr);

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/restaurante", "root", "");
            String sql = "INSERT INTO Plato (nombre, descripcion, precio) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setDouble(3, precio);

            ps.executeUpdate();
            ps.close();
            con.close();

            response.sendRedirect("listPlatos");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error al agregar plato: " + e.getMessage());
        }
    }
}
