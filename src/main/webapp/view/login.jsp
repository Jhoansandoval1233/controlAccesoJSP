<%-- 
    Document   : login
    Created on : 24/07/2025, 2:59:23 a. m.
    Author     : sando
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Iniciar Sesión - Control Acceso Portería</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            background-color: #006241; /* Verde SENA */
            font-family: Arial, sans-serif;
        }
        .login-container {
            width: 350px;
            margin: 100px auto;
            padding: 30px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0px 0px 10px rgba(0,0,0,0.3);
        }
        h2 {
            text-align: center;
            color: #006241;
        }
        label {
            display: block;
            margin-top: 15px;
            color: #333;
        }
        input[type="text"], input[type="password"] {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
        .btn {
            width: 100%;
            padding: 10px;
            background-color: #006241;
            color: white;
            border: none;
            border-radius: 4px;
            margin-top: 20px;
            cursor: pointer;
        }
        .links {
            text-align: center;
            margin-top: 15px;
        }
        .links a {
            color: #006241;
            text-decoration: none;
            margin: 0 10px;
            font-size: 0.9em;
        }
        .links a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<div class="login-container">
    <h2>Iniciar Sesión</h2>
    <form action="LoginController" method="post">
        <label for="email">Correo:</label>
        <input type="text" id="email" name="email" required>
        <label for="contrasena">Contraseña:</label>
        <input type="password" id="contrasena" name="contrasena" required>
        <button type="submit" class="btn">Ingresar</button>
    </form>
    <div class="links">
        <a href="registrosUsuarios.jsp">¿Nuevo usuario?</a>
        <a href="restablecer.jsp">¿Olvidó su contraseña?</a>
    </div>
</div>
</body>
</html>