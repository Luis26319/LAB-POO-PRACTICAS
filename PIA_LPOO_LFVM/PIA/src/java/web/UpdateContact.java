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

public class UpdateContact extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {

        // --- 1. MANEJO SEGURO DEL ID (Corrige NumberFormatException/Null) ---
        String idStr = request.getParameter("id_actualizar"); // Usar el nombre del campo en HTML
        
        if (idStr == null || idStr.trim().isEmpty()) {
            // Manejar error si el ID no se proporciona
            response.getWriter().println("<h1>ERROR: ID de contacto no recibido.</h1>");
            return; 
        }

        int id = Integer.parseInt(idStr); // Ahora es seguro convertir, el error 500 debe desaparecer.
        
        // Recibir los demás datos del formulario (Usando los nombres del HTML que diseñamos)
        String nombre = request.getParameter("new_fname");
        String apellido = request.getParameter("new_lname");
        String telefono = request.getParameter("new_phone");
        String email = request.getParameter("new_email");

        // --- 2. SENTENCIA SQL CORREGIDA (Corrige el error de sintaxis SQL) ---
        String sql = "UPDATE agenda SET nombre = ?, apellido = ?, telefono = ?, email = ? WHERE id = ?";

        DBConnection dbc = new DBConnection();

        // --- 3. USO DE TRY-WITH-RESOURCES (Cierre automático de la conexión) ---
        try (Connection conn = dbc.getDbConn();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // --- 4. ASIGNACIÓN CORREGIDA (Corrige el error de lógica de índice) ---
            stmt.setString(1, nombre);
            stmt.setString(2, apellido);
            stmt.setString(3, telefono);
            stmt.setString(4, email);
            stmt.setInt(5, id); // El ID va en el último '?' de la cláusula WHERE

            stmt.executeUpdate();

            // Mensaje de éxito al usuario
            response.setContentType("text/html;charset=UTF-8");
            try(PrintWriter out = response.getWriter()){
                out.println("<html><body>");
                out.println("<h1>Empleado actualizado correctamente</h1>");
                out.println("<p>ID: "+ id +"</p>");
                out.println("<p>Nombre: "+ nombre +"</p>");
                out.println("<p>Apellido: "+ apellido +"</p>");
                out.println("<p>Telefono: "+ telefono +"</p>");
                out.println("<p>Email: "+ email +"</p>");
                out.println("</body></html>");
            }

        } catch(SQLException e){
            e.printStackTrace();
            response.getWriter().println("<h1>ERROR SQL</h1>");
            response.getWriter().println("<p>Hubo un problema con la base de datos: " + e.getMessage() + "</p>");
        } 
        // El bloque finally y conn.close() ya no son necesarios gracias al try-with-resources.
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