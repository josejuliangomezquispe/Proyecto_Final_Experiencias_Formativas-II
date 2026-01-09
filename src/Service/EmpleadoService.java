package Service;

import Beans.Empleado;
import Dao.DAOFactory;
import Interfaces.EmpleadoDAO;
import Utils.Constantes;

public class EmpleadoService {

	DAOFactory fabrica =DAOFactory.getDAOFactory(Constantes.ORIGEN_DE_DATOS_MYSQL);
	EmpleadoDAO objEmp = fabrica.getEmpleado();
	
	public Empleado iniciarSesion(String login) {
		return objEmp.iniciarSesion(login);
	}
}
