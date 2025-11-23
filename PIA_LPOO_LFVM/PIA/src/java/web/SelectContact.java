package web;

// Importar PreparedStatement y ResultSet para la seguridad de la consulta
import java.sql.PreparedStatement;
import DBCOn.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SelectContact extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {

        // 1. Obtener el ID del formulario y validar
        String idStr = request.getParameter("id_consulta"); 
        int idConsulta = 0;
        
        try {
            idConsulta = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            // Manejar error si el usuario no envía un número válido
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Error de Entrada</h1>");
                out.println("<p>Por favor, ingrese un ID numérico válido.</p>");
            }
            return;
        }

        DBConnection dbc = new DBConnection();
        // Usar try-with-resources para asegurar el cierre de todos los recursos
        try (Connection conn = dbc.getDbConn();
             // 2. Usar PreparedStatement para buscar por el ID
             PreparedStatement ps = conn.prepareStatement(
                 "SELECT id, nombre, apellido,telefono, email FROM agenda WHERE id = ?")) { 

            ps.setInt(1, idConsulta);
            
            try (ResultSet rs = ps.executeQuery();
                 PrintWriter out = response.getWriter()) {

                response.setContentType("text/html;charset=UTF-8");

                out.println("<html><body>");
                
                // --- INICIO DE LA TABLA ---
                out.println("<h1>Resultado de la Consulta</h1>");
                out.println("<table border='1'>");
                out.println("<tr><th>ID</th><th>Nombre</th><th>Apellido</th><th>Email</th></tr>");
                
                // 3. Imprimir el resultado (solo se ejecutará 0 o 1 vez)
                if (rs.next()){
                    // Se encontró el contacto, se imprime la fila
                    out.println("<tr>");
                    out.println("<td>" + rs.getInt("id") + "</td>");
                    out.println("<td>" + rs.getString("nombre") + "</td>");
                    out.println("<td>" + rs.getString("apellido") + "</td>");
                    out.println("<td>" + rs.getString("telefono") + "</td>");
                    out.println("<td>" + rs.getString("email") + "</td>");
                    out.println("</tr>");
                } else {
                    // 4. Si no hay resultados, solo se imprime un mensaje
                    out.println("<tr><td colspan='4'>No se encontró el empleado con ID: " + idConsulta + "</td></tr>");
                }

                out.println("</table>");
                out.println("</body></html>");
            } // Cierre de ResultSet y PrintWriter

        } // Cierre automático de Connection y PreparedStatement
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Llama a la lógica principal y maneja la excepción SQL
            processRequest(request, response);
        } catch (SQLException ex) {
            ex.printStackTrace();
            response.getWriter().println("<h1>ERROR DE BASE DE DATOS</h1>");
            response.getWriter().println("<p>Problema al consultar la base de datos: " + ex.getMessage() + "</p>");
        }
    }
}