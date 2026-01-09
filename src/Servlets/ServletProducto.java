package Servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Beans.Producto;
import Dao.MySQLProductoDAO;
import Service.ProductoService;

/**
 * Servlet implementation class ServletProducto
 */
@WebServlet("/ServletProducto")
public class ServletProducto extends HttpServlet {
	private static final long serialVersionUID = 1L;
    ProductoService serviProducto = new ProductoService();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletProducto() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String tipo = request.getParameter("tipo");
		if(tipo.equals("listar")) 
			listar(request, response);
		else if(tipo.equals("buscarcod")) 
			buscarcod(request, response);
		else if(tipo.equals("registrar")) 
			registrar(request, response);
		else if(tipo.equals("actualizar")) 
			actualizar(request, response);
		else if(tipo.equals("buscar")) 
			buscar(request, response);
		else if(tipo.equals("eliminar")) 
			eliminar(request, response);
	}

	private void eliminar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		int cod = Integer.parseInt(request.getParameter("cod"));
		serviProducto.eliminarProducto(cod);
		listar(request, response);
	}

	private void buscar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		int cod = Integer.parseInt(request.getParameter("cod"));
		request.setAttribute("Producto", serviProducto.buscarProducto(cod));
		request.getRequestDispatcher("actualizaProducto.jsp").forward(request, response);
		
	}

	private void actualizar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		String stock, cod;
		cod = request.getParameter("txt_cod");
		String nomProd = request.getParameter("txt_nomProd");
		String descripcion = request.getParameter("txt_descripcion");
		stock = request.getParameter("txt_stock");
		String pre = request.getParameter("txt_pre");	
		int proveedor =  Integer.parseInt(request.getParameter("cbo_proveedor"));
		
		
		Producto obj = new Producto();
		obj.setCodProd(Integer.parseInt(cod));
		obj.setNomProd(nomProd);
		obj.setDesProd(descripcion);
		obj.setStock(Integer.parseInt(stock));
		obj.setPrecio(Double.parseDouble(pre));
		obj.setCodProve(proveedor);
		serviProducto.actualizarProducto(obj);
		listar(request, response);
	}

	private void registrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		int proveedor, stock;
		String nomProd = request.getParameter("txt_nomProd");
		String descripcion = request.getParameter("txt_descripcion");
		double pre = Double.parseDouble(request.getParameter("txt_pre"));
		stock = Integer.parseInt(request.getParameter("txt_stock"));
		proveedor = Integer.parseInt(request.getParameter("cbo_proveedor"));
		
		
		Producto obj = new Producto();
		obj.setNomProd(nomProd);
		obj.setDesProd(descripcion);
		obj.setPrecio(pre);
		obj.setStock(stock);
		obj.setCodProve(proveedor);
		serviProducto.registrarProducto(obj);
		listar(request, response);
	}

	private void buscarcod(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		String dato = request.getParameter("cod1");
		int codigo = Integer.parseInt(dato);
		List<Producto> info = new MySQLProductoDAO().BuscarProductoxCod(codigo);
		request.setAttribute("data", info);
		request.getRequestDispatcher("listaProducto.jsp").forward(request, response);
		
	}

	private void listar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		List<Producto> info = new MySQLProductoDAO().listarProducto();
		request.setAttribute("data", info);
		request.getRequestDispatcher("listaProducto.jsp").forward(request, response);
	}

	
	

}
