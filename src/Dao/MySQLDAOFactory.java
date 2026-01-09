package Dao;

import Interfaces.EmpleadoDAO;
import Interfaces.ProductoDAO;

public class MySQLDAOFactory extends DAOFactory{

	public ProductoDAO getProducto() {
		return new MySQLProductoDAO();
	}

	@Override
	public EmpleadoDAO getEmpleado() {
		// TODO Auto-generated method stub
		return new MySQLEmpleadoDAO();
	}
	
	
}
