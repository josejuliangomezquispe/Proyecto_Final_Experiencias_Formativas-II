package Utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class MYSQLDBConexion {

public static Connection getConexion() {
		
		Connection cn = null;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			cn = DriverManager.getConnection("jdbc:mysql://localhost/DB_ALMACEN", "root", "mysql");
		}catch(Exception e) {
			e.printStackTrace();
		}
		return cn;
	}
}
