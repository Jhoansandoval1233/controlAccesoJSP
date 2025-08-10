package utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/acceso_porteria_bd";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection conectar() {
        Connection con = null;
        try {
            System.out.println("🔄 Intentando cargar el driver JDBC...");
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ Driver cargado correctamente.");

            System.out.println("🔄 Intentando conectar a la base de datos...");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión exitosa a la base de datos: " + URL);

        } catch (ClassNotFoundException e) {
            System.out.println("❌ No se encontró el driver JDBC. Verifica que el conector esté en el classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Error al conectar con la base de datos. Verifica:");
            System.out.println("   - ¿La base de datos '" + URL + "' existe?");
            System.out.println("   - ¿El usuario y la contraseña son correctos?");
            System.out.println("   - ¿El servidor MySQL está encendido?");
            e.printStackTrace();
        }

        return con;
    }

    // Compatibilidad con otros métodos usados en DAOs
    public static Connection getConnection() throws SQLException {
        return conectar();
    }

    public static Connection getconnection() throws SQLException {
        return conectar();
    }

    public static Connection obtenerConexion() throws SQLException {
        return conectar();
    }
}