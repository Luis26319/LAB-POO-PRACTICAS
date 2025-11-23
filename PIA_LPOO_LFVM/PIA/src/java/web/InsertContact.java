package web;

import DBCOn.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class InsertContact extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Recibir datos del formulario
        String nombre = request.getParameter("fname");
        String apellido = request.getParameter("lname");
        String telefono = request.getParameter("phone");
        String email = request.getParameter("email");

        // 2. Insertar en MySQL
        try {
            DBConnection dbc = new DBConnection();
            Connection conn = dbc.getDbConn();

            String sql = "INSERT INTO agenda (nombre, apellido, telefono, email) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, telefono);
            ps.setString(4, email);

            ps.executeUpdate();
            conn.close();

        } catch (SQLException e) {
            throw new ServletException("Error al insertar contacto", e);
        }

        // 3. Mostrar respuesta
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Contacto guardado correctamente</h2>");
        out.println("<p>Nombre: " + nombre + "</p>");
        out.println("<p>Apellido: " + apellido + "</p>");
        out.println("<p>Email: " + email + "</p>");
        out.println("<p>Teléfono: " + telefono + "</p>");
        out.println("</body></html>");
    }
        @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response); }
}

