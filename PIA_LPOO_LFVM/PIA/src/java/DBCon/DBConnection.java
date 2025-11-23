/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBCOn;

import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author velaz
 */
public class DBConnection {
    //myDriver = "org.gjt.mm.mysql.Driver";

    public static final String URL = "jdbc:mysql://localhost:3306/labpoo";
    public static final String USER = "root";
    public static final String CLAVE = "Luis104626319";
    
    public Connection getDbConn(){
        Connection con = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            con = (Connection) DriverManager.getConnection(URL, USER, CLAVE);
        }catch(Exception e){
                e.printStackTrace();
        }
        return con;
    }

}

