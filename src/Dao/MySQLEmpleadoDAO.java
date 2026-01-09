package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Beans.Empleado;
import Interfaces.EmpleadoDAO;
import Utils.MYSQLDBConexion;

public class MySQLEmpleadoDAO implements EmpleadoDAO {

	public Empleado iniciarSesion(String log) {
		Empleado obj = null;
		Connection cn = null;
		PreparedStatement pstm = null;
		ResultSet rs = null;
		
		try {
			cn = MYSQLDBConexion.getConexion();
			String sql = "SELECT * FROM TB_EMPLEADO WHERE LOGIN_EMPLEADO=?";
			pstm = cn.prepareStatement(sql);
			pstm.setString(1, log);
			rs = pstm.executeQuery();
			if(rs.next()) {
				obj = new Empleado();
				obj.setCodigo(rs.getInt(1));
				obj.setNombres(rs.getString(2));
				obj.setApellidos(rs.getString(3));
				obj.setLogin(rs.getString(4));
				obj.setClave(rs.getString(5));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return obj;
	}
}
