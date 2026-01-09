<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv = "Content-Type" content = "text/html; charset=ISO-8859-1">
<link rel = "stylesheet" href="https://maxcdn.bootstrapcdn.com/font-awesome/4.7.0/font-awesome.min.css">
<link rel = "stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css">
<link href="https://fonts.googleapis.com/css?family=Nunito&amp;display=swap" rel="stylesheet">
<link href="https://fonts.googleapis.com/css?family=Overpass&amp;display=swap" rel="stylesheet">
<link rel="stylesheet" href="css/login.css">
<title>LOGEO PERSONAL</title>
</head>
<body style="background-image: url(img/fondo.jpg)">
	<div id="contenedor">
	<div id="central">
	<div id="login">
	<div class="titulo">BIENVENIDO</div>
	<img alt="" src="img/usuario.png" id="img">
	<form action="ServletEmpleado?tipo=iniciarSesion" name="frmsesion" method="post" id="loginform">
		<input type="text" name="txt_login" placeholder="USUARIO" required>
		<input type="password" name="txt_pass" placeholder="CONTRASEÑA" required>
			<tr>
				<td colspan="2" align="right"><input type="submit"
					value="Iniciar Sesion"></td>
			</tr>
	</form>
	</div>
	</div>
	</div>
	
</body>
</html>