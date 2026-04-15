import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    // Conexion con base de datos MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/tesepet_db";
    private static final String USER = "root"; 
    private static final String PASSWORD = "Admin"; // <-- Si pusiste contraseña en el instalador, escríbela aquí

    public static Connection conectar() {
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("¡Conexión exitosa con TESEPET!");
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return conexion;
    }
}