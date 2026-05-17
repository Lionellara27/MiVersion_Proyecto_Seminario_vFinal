package ar.edu.unrn.seminario.accesos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {
	private static String DRIVER = "com.mysql.cj.jdbc.Driver";
	private static String URL_DB = "jdbc:mysql://localhost:3306/seminario_tp?useSSL=false&serverTimezone=UTC";
	private static final String USER = "root";
	private static final String PASS = "12345678";
	private static Connection conn = null;
	private ConnectionManager() {
    }
	
	public static void connect() {
		try {
			// Cargar el driver
			 Class.forName(DRIVER);

            // Crear la conexión
		       conn = DriverManager.getConnection(URL_DB, USER, PASS);
		        System.out.println("✅ Conexión exitosa a la base de datos.");
		    } catch (ClassNotFoundException e) {
		        System.out.println("❌ Driver no encontrado: " + DRIVER);
		        e.printStackTrace();
		    } catch (SQLException e) {
		        System.out.println("❌ No se ha podido conectar a " + URL_DB + ". " + e.getMessage());
		    }
		}

	public static void disconnect() {
	 if (conn != null) {
	    	try {
	          conn.close();
	    	} catch (SQLException e) {
	           System.err.println("Error al cerrar la conexión: " + e.getMessage());
	    	}
	      }
	}
	 
	public static void reconnect() {
		disconnect();
		connect();
	}

	public static Connection getConnection() {
	  try {
        Class.forName("com.mysql.cj.jdbc.Driver");// Carga el driver de MySQL update a driver viejo
        return DriverManager.getConnection(URL_DB, USER, PASS);// Devuelve una nueva conexión
        } catch (ClassNotFoundException e) {
           throw new RuntimeException("No se encontró el driver JDBC de MySQL", e);
        } catch (SQLException e) {
           throw new RuntimeException("Error al conectar a la base de datos: " + URL_DB, e);
        }
}

}


