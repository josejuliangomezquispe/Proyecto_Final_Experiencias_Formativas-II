package Servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Beans.Empleado;
import Service.EmpleadoService;

/**
 * Servlet implementation class ServletEmpleado
 */
@WebServlet("/ServletEmpleado")
public class ServletEmpleado extends HttpServlet {
	EmpleadoService m = new EmpleadoService();
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public ServletEmpleado() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String xtipo = request.getParameter("tipo");
		if(xtipo.equals("iniciarSesion")) {
			iniciarSesion(request, response);
		}else if(xtipo.equals("cerrarSesion")) {
			cerrarSesion(request, response);
		}
		
	}

	private void cerrarSesion(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		HttpSession sesion = request.getSession();
		sesion.invalidate();
		request.setAttribute("msg", "INICIE SU SESION!!");
		request.getRequestDispatcher("Index.jsp").forward(request, response);
	}

	private void iniciarSesion(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		String xlogin = request.getParameter("txt_login");
		String xpass = request.getParameter("txt_pass");
		Empleado obj = m.iniciarSesion(xlogin);
		if(obj != null) {
			if(obj.getClave().equals(xpass)) {
				HttpSession sesion = request.getSession();
				sesion.setAttribute("datos", obj);
				request.getRequestDispatcher("Menu.jsp").forward(request, response);
			}else {
				request.setAttribute("msg", "CONTRASEÑA INCORRECTA!!");
				request.getRequestDispatcher("Index.jsp").forward(request, response);
			}
		}else {
			request.setAttribute("msg", "USUARIO NO EXISTE!!");
			request.getRequestDispatcher("Index.jsp").forward(request, response);
		}
	}

}
