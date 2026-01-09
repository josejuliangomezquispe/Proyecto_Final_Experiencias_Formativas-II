<%@page import="Beans.Producto"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta http-equiv = "Content-Type" content = "text/html; charset=ISO-8859-1">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<meta http-equiv="X-UA-Compatible" content="ie=edge">
<link rel = "stylesheet" href="https://maxcdn.bootstrapcdn.com/font-awesome/4.7.0/font-awesome.min.css">
<link rel = "stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css">
<link rel="stylesheet" href="css/Actualiza.css">
<title>ACTUALIZAR PRODUCTO</title>
</head>
<body>
	<%
		Producto obj = (Producto) request.getAttribute("Producto");
	%>
	<div class="signupFrm">
		<form action="ServletProducto?tipo=actualizar" id="frmactualizar"
			method="post" class="form">

			<h1>ACTUALIZAR PRODUCTO</h1>
			<div class="inputContainer">
				<input type="hidden" name="txt_cod"
					value="${requestScope.Producto.codProd}">
			</div>
			<div class="inputContainer">
				<input type="text" name="txt_nomProd" class="input"
					value="${requestScope.Producto.nomProd}"> 
					<label for="" class="label">NOMBRE PRODUCTO</label>
			</div>
			<div class="inputContainer">
				<input type="text" name="txt_descripcion" class="input"
					value="${requestScope.Producto.desProd}"> 
					<label for="" class="label">DESCRIPCION PRODUCTO</label>
			</div>
			<div class="inputContainer">
				<input type="text" name="txt_stock" class="input"
					value="${requestScope.Producto.stock}">
				<label for="" class="label">STOCK</label>
			</div>
			<div class="inputContainer">
				<input type="text" name="txt_pre" class="input"
					value="${requestScope.Producto.precio}"> 
					<label for="" class="label">PRECIO</label>
			</div>
			<div class="inputContainer">
				<select name="cbo_proveedor" class="input">
					<%
                            String proveedor[] = { "", "ADEDAS", "NAIK", "REBOK","PUMA","H&M" };
                        String estado = ""; 
                        for (int i = 1; i < proveedor.length; i++) {
                            if (Integer.parseInt(obj.getNomProve()) == i) {
                                estado = "selected";
                            } else {
                                estado = "";
                            }
                        %>
					<option value="<%=i%>" <%=estado%>>
						<%=proveedor[i]%></option>
					<%
                            }
                        %>
				</select> <label for="" class="label">PROVEEDOR</label>
			</div>
			<input type="submit" class="submitBtn" value="Actualizar">
		</form>
	</div>
</body>
</html>