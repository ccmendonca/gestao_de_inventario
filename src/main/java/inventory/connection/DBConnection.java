package inventory.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @claudomendonca
 */

public class DBConnection {
    
    
   
    private static String URL = "jdbc:mysql://localhost:3306/gestaodeinventario?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
  
    private static String DRIVERMYSQL8 = "com.mysql.cj.jdbc.Driver";
    private static String DRIVERMYSQL5 = "com.mysql.jdbc.Driver";
    private static String USER = "informatica";
    private static String PASSWORD = "Hangalo%123*";
    private static Connection conn;

    public static Connection getConexao() {
      
        try {

            Class.forName(DRIVERMYSQL8);
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException ex) {
            System.err.println("Erro na conexao com a base de dados: " + ex.getMessage());
            return null;
        }
        return conn;
    }

   

    public static void closeConnection(Connection conn) {
        DBConnection.close(conn, null, null);
    }

    public static void closeConnection(Connection conn, PreparedStatement ps) {
        DBConnection.close(conn, ps, null);
    }

    public static void closeConnection(Connection conn, PreparedStatement ps, ResultSet rs) {
        DBConnection.close(conn, ps, rs);
    }

    private static void close(Connection conn, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (conn == null) {
                return;
            }
            conn.close();
        } catch (SQLException ex) {
            System.err.println("Erro ao desalocar recurso: " + ex.getMessage());
        }
    }
}
  

