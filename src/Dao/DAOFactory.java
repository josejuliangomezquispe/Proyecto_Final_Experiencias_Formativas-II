package Dao;

import Interfaces.EmpleadoDAO;
import Interfaces.ProductoDAO;



public abstract class DAOFactory {

	public static final int MYSQL = 1;

	public static final int ORACLE = 2;

	public static final int DB2 = 3;

	public static final int SQLSERVER = 4;

	public static final int INFORMIX = 5;
	
	public abstract ProductoDAO getProducto();
	public abstract EmpleadoDAO getEmpleado();
	
	public static DAOFactory getDAOFactory(int whichFactory) {
		switch(whichFactory) {

		case MYSQL:

			return new MySQLDAOFactory();

		case ORACLE:

			// return new OracleDAOFactory();

		case SQLSERVER:

			// return new SQLServerDAOFactory();

	}
		return null;
	}

}
