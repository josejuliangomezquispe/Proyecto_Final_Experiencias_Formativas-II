<jsp:include page="Validar.jsp"></jsp:include>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv = "Content-Type" content = "text/html; charset=ISO-8859-1">
<link rel = "stylesheet" href="https://maxcdn.bootstrapcdn.com/font-awesome/4.7.0/font-awesome.min.css">
<link rel = "stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css">
<title>REGISTRAR PRODUCTO</title>
</head>
<body>
	<jsp:include page="Menu.jsp"/>
	<h1 align="center">REGISTRAR PRODUCTO</h1>
	<div class="container" align="left">
		<h4 align="left">POR FAVOR, INGRESE LOS DATOS DEL PRODUCTO</h4>
		<form action="ServletProducto?tipo=registrar" id="frmagregar"
			method="post">
			<table class="table">
				<tr>
					<td>NOMBRE:</td>
					<td><input type="text" name="txt_nomProd"></td>
				</tr>
				<tr>
					<td>DESCRIPCION:</td>
					<td><input type="text" name="txt_descripcion" class="required"></td>
				</tr>
				<tr>
					<td>STOCK:</td>
					<td><input type="text" name="txt_stock" class="required"></td>
				</tr>
				<tr>
					<td>PRECIO:</td>
					<td><input type="text" name="txt_pre" class="required"></td>
				</tr>
				<tr>
					<td>PROVEEDOR:</td>
					<td><select name="cbo_proveedor" style="width: 150px">
							<option value="1">ADEDAS</option>
							<option value="2">NAIK</option>
							<option value="3">REBOK</option>
							<option value="4">PUMA</option>
							<option value="5">H&M</option>
					</select></td>
				</tr>
				<tr>
					<td colspan="2" align="right"><input type="submit"
						value="Registrar" class="btn btn-success"></td>
				</tr>
			</table>
		</form>
		<br> <a class="btn btn-success" href="listaProducto.jsp">VOLVER AL MENU</a>
	</div>

</body>
</html>