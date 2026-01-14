package inventory.connection;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @claudomendonca
 */

public class DBConnection {

    public static Connection getConexao() throws SQLException {
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DBConnection.class.getName())
                    .log(Level.SEVERE, "Driver Mysql não encontrado:{0}", ex.getMessage());
        }
            final var url="jdbc:mysql://localhost:3306/gestaodeinventario?useSSL=false&serverTimezone=UTC";
            final var user ="root";
            return DriverManager.getConnection(url, user, getPassword());
    }
    
    private static String getPassword(){
        String senha = System.getenv("root");
        return senha != null ? senha : "root";
    }
}
