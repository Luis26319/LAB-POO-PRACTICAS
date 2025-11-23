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

public class DeleteContact extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {

        DBConnection dbc = new DBConnection();
        Connection conn = dbc.getDbConn();

        int id = Integer.parseInt(request.getParameter("id"));

        String sql = "DELETE FROM agenda WHERE id = ?"; // ← CORREGIDO

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);

        int filas = stmt.executeUpdate();

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            out.println("<html><body>");

            if (filas > 0) {
                out.println("<h2>Contacto eliminado correctamente</h2>");
                out.println("<p>ID eliminado: " + id + "</p>");
            } else {
                out.println("<h2>No se encontró el registro</h2>");
                out.println("<p>ID: " + id + "</p>");
            }

            out.println("</body></html>");
        }

        conn.close();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            processRequest(request, response);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
