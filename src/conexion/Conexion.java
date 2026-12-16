package conexion;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;
/**
 *
 * @author joeld
 */
public class Conexion {
    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;
    
    static {
        Properties pro = new Properties();
        try(FileInputStream in = new FileInputStream("config.properties")) {
            pro.load(in);
        } catch(IOException e) {
            throw new ExceptionInInitializerError(
                    "No se pudo cargar el config.properties. Usa el config.example.properties y usa tus datos");
        }
        URL = pro.getProperty("db.url");
        USER = pro.getProperty("db.user");
        PASSWORD = pro.getProperty("db.password", "");
    }
    
    
    public static Connection conectar() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    public static void main(String[] args) {
        try(Connection con = Conexion.conectar()) {
            System.out.println("Conexion Exitosa!");
        }catch(SQLException e) {
            e.printStackTrace();
        }
    }
}
