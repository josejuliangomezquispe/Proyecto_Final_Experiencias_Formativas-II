package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Beans.Producto;

import Interfaces.ProductoDAO;
import Utils.MYSQLDBConexion;


public class MySQLProductoDAO implements ProductoDAO {

	public List<Producto> listarProducto(){
		List<Producto> data = new ArrayList<Producto>();
		
		Producto obj = null;
		Connection cn = null;
		PreparedStatement pstm = null;
		ResultSet rs = null;
		
		try {
			cn = MYSQLDBConexion.getConexion();
			String sql = "SELECT P.CODPROD, P.NOMPROD, P.DESPROD, P.STOCKPROD, P.PRECIO, PR.NOMPROV FROM TB_PRODUCTOS P INNER JOIN TB_PROVEEDOR PR ON P.CODPROV = PR.CODPROV ORDER BY CODPROD ASC";
			pstm = cn.prepareStatement(sql);
			rs = pstm.executeQuery();
			while(rs.next()) {
				obj = new Producto();
				obj.setCodProd(rs.getInt(1));
				obj.setNomProd(rs.getString(2));
				obj.setDesProd(rs.getString(3));
				obj.setStock(rs.getInt(4));
				obj.setPrecio(rs.getDouble(5));
				obj.setNomProve(rs.getString(6));
				data.add(obj);
			}
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return data;
	}
	
	public List<Producto> BuscarProductoxCod(int cod){
		Producto pro = null;
		List<Producto> data = new ArrayList<Producto>();
		Connection cn = null;
		PreparedStatement  pstm = null;
		ResultSet rs = null;
		try {
			cn = MYSQLDBConexion.getConexion();
			String sql = "SELECT P.CODPROD, P.NOMPROD, P.DESPROD, P.STOCKPROD, P.PRECIO, PR.NOMPROV FROM TB_PRODUCTOS P INNER JOIN TB_PROVEEDOR PR ON P.CODPROV = PR.CODPROV WHERE CODPROD = ?";
			pstm =  cn.prepareStatement(sql);
			pstm.setInt(1, cod);
			rs = pstm.executeQuery();
			if(rs.next()) {
				pro = new Producto();
				pro.setCodProd(rs.getInt(1));
				pro.setNomProd(rs.getString(2));
				pro.setDesProd(rs.getString(3));
				pro.setStock(rs.getInt(4));
				pro.setPrecio(rs.getDouble(5));
				pro.setNomProve(rs.getString(6));
				data.add(pro);
			}
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return data;
	}
	
	public int eliminarProducto(int cod) {
		int estado = -1;
		Connection cn = null;
		PreparedStatement  pstm = null;
		try {
			cn = MYSQLDBConexion.getConexion();
			String sql = "DELETE FROM TB_PRODUCTOS WHERE CODPROD = ?";
			pstm =  cn.prepareStatement(sql);
			pstm.setInt(1, cod);
			estado = pstm.executeUpdate();
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return estado;
	}
	
	public int actualizarProducto(Producto obj) {
		int estado = -1;
		Connection cn = null;
		PreparedStatement  pstm = null;
		try {
			cn = MYSQLDBConexion.getConexion();
			String sql = "UPDATE TB_PRODUCTOS SET NOMPROD=?, DESPROD=?, STOCKPROD=?, PRECIO=?, CODPROV=? WHERE CODPROD=?";
			pstm =  cn.prepareStatement(sql);
			pstm.setString(1, obj.getNomProd());
			pstm.setString(2, obj.getDesProd());
			pstm.setInt(3, obj.getStock());
			pstm.setDouble(4, obj.getPrecio());
			pstm.setInt(5, obj.getCodProve());
			pstm.setInt(6, obj.getCodProd());
			estado = pstm.executeUpdate();
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return estado;
	}
	
	public int registrarProducto(Producto obj) {
		int estado = -1;
		Connection cn = null;
		PreparedStatement  pstm = null;
		try {
			cn = MYSQLDBConexion.getConexion();
			String sql = "INSERT INTO TB_PRODUCTOS VALUES(NULL,?,?,?,?,?)";
			pstm =  cn.prepareStatement(sql);
			pstm.setString(1, obj.getNomProd());
			pstm.setString(2, obj.getDesProd());
			pstm.setInt(3, obj.getStock());
			pstm.setDouble(4, obj.getPrecio());
			pstm.setInt(5, obj.getCodProve());
			estado = pstm.executeUpdate();
		}catch(Exception ex) {
			ex.printStackTrace();

		}
		return estado;
	}

	@Override
	public Producto buscarProducto(int cod) {
		Producto obj = null;
		Connection cn = null;
		PreparedStatement pstm = null;
		ResultSet rs = null;
		try {
			cn = MYSQLDBConexion.getConexion();
			String sql = "SELECT * FROM TB_PRODUCTOS WHERE CODPROD = ?";
			pstm = cn.prepareStatement(sql);
			pstm.setInt(1, cod);
			rs = pstm.executeQuery();
			if(rs.next()) {
				obj =  new Producto();
				obj.setCodProd(rs.getInt(1));
				obj.setNomProd(rs.getString(2));
				obj.setDesProd(rs.getString(3));
				obj.setStock(rs.getInt(4));
				obj.setPrecio(rs.getDouble(5));
				obj.setNomProve(rs.getString(6));
				
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return obj;
	}


}
