package Interfaces;

import java.util.List;

import Beans.Producto;

public interface ProductoDAO {

	public List<Producto> listarProducto();
	public Producto buscarProducto(int cod);
	public int registrarProducto(Producto obj);
	public int actualizarProducto(Producto obj);
	public int eliminarProducto(int cod);
	
}
