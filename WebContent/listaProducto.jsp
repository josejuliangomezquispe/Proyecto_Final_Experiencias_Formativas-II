<jsp:include page="Validar.jsp"></jsp:include>
<%@page import="Beans.Producto"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv = "Content-Type" content = "text/html; charset=ISO-8859-1">
<link rel = "stylesheet" href="https://maxcdn.bootstrapcdn.com/font-awesome/4.7.0/font-awesome.min.css">
<link rel = "stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css">
<title>LISTADO DE PRODUCTOS</title>
</head>
<body>
	<jsp:include page="Menu.jsp"/>
	<%
		List<Producto> pro = (List<Producto>) request.getAttribute("data");
	%>
	<br>
	<h2 align="center">LISTADO DE PRODUCTOS</h2>
	<p align="center">
	
	<form action="ServletProducto?tipo=buscarcod" id="frmbuscarcod"
		method="post" class="row g-4">
		<div class="col-auto">
			<input type="text" name="cod1" class="form-control"
				placeholder="Codigo de Producto">
		</div>
		<div class="col-auto">
			<input type="submit" value="Consultar" class="btn btn-success">
		</div>
	</form>
		<div class="col-auto" align="right">
		<form action="ServletEmpleado?tipo=cerrarSesion" method="post">
		<button class="btn btn-danger">CERRAR SESION</button>
		</form>
    </div>
	<br>
	<div class="col-auto" align="left">
		<form action="ServletProducto?tipo=listar" id="frmlistar"
			method="post">
			<button class="btn btn-primary">MOSTRAR LISTA</button>
		</form>
	</div>
	<br>
	<table class="table table-striped" aling="center" border="2" width="100%">
		<thead>
			<tr>
				<th>CODIGO</th>
				<th>NOMBRE</th>
				<th>DESCRIPCION</th>
				<th>STOCK</th>
				<th>PRECIO</th>
				<th>PROVEEDOR</th>
				<th colspan="2" scope="col">ACCIONES</th>
			</tr>
		</thead>
		<tbody>
			<%
				if (pro != null) {
				for (Producto a : pro) {
			%>
			<tr>
				<td><%=a.getCodProd()%></td>
				<td><%=a.getNomProd()%></td>
				<td><%=a.getDesProd()%></td>
				<td><%=a.getStock()%></td>
				<td><%=a.getPrecio()%></td>
				<td><%=a.getNomProve()%></td>
				<td colspan="2" align="center"><a
					href="ServletProducto?tipo=buscar&cod=<%=a.getCodProd()%>"><img
						title="Editar" src="img/edit.png"></a> <a
					href="ServletProducto?tipo=eliminar&cod=<%=a.getCodProd()%>"> <img
						title="Eliminar" src="img/delete.png"></a></td>
			</tr>
			<% 		
	}
}
%>
		</tbody>
	</table>
</body>
</html>