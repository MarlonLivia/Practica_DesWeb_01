package com.example.practica.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

import com.example.practica.model.Plato;

@WebServlet("/editPlato")
public class EditPlatoServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");

        if (idStr == null || idStr.isEmpty()) {
            response.sendRedirect("listPlatos");
            return;
        }

        try {
            int id = Integer.parseInt(idStr);

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/restaurante", "root", "");

            String sql = "SELECT * FROM Plato WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Plato plato = new Plato(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getDouble("precio")
                );
                request.setAttribute("plato", plato);
                request.getRequestDispatcher("editPlato.jsp").forward(request, response);
            } else {
                response.sendRedirect("listPlatos");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("listPlatos");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        String precioStr = request.getParameter("precio");

        if (idStr == null || idStr.isEmpty() || nombre == null || descripcion == null || precioStr == null) {
            response.getWriter().println("Error: Todos los campos son obligatorios.");
            return;
        }

        try {
            int id = Integer.parseInt(idStr);
            double precio = Double.parseDouble(precioStr);

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/restaurante", "root", "");

            String sql = "UPDATE Plato SET nombre=?, descripcion=?, precio=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setDouble(3, precio);
            ps.setInt(4, id);

            ps.executeUpdate();
            ps.close();
            con.close();

            response.sendRedirect("listPlatos");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error al editar plato: " + e.getMessage());
        }
    }
}
