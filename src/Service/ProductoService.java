package Service;

import java.util.List;

import Beans.Producto;
import Dao.DAOFactory;
import Interfaces.ProductoDAO;
import Utils.Constantes;

public class ProductoService {

	DAOFactory fabrica = DAOFactory.getDAOFactory(Constantes.ORIGEN_DE_DATOS_MYSQL);
	ProductoDAO objPro = fabrica.getProducto();
	public List<Producto> listarProducto(){
		return objPro.listarProducto();
	}
	
	public Producto buscarProducto(int cod) {
		return objPro.buscarProducto(cod);
	}
	
	public int registrarProducto(Producto obj) {
		return objPro.registrarProducto(obj);
	}
	
	public int actualizarProducto(Producto obj) {
		return objPro.actualizarProducto(obj);
	}
	
	public int eliminarProducto(int cod) {
		return objPro.eliminarProducto(cod);
	}

}
