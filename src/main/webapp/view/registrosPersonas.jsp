<%-- 
    Document   : RegistrosPersonas.jsp
    Created on : 7/08/2025, 3:55:05 p. m.
    Author     : sando
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registro de Persona</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #006241;
            margin: 0;
            padding: 20px;
        }

        .form-container {
            background-color: white;
            max-width: 500px;
            margin: auto;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.2);
        }

        h2 {
            text-align: center;
            color: #006241;
        }

        label {
            display: block;
            margin-top: 10px;
            color: #333;
        }

        input, select {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
            border-radius: 4px;
            border: 1px solid #ccc;
        }

        .btn {
            background-color: #006241;
            color: white;
            padding: 10px;
            margin-top: 20px;
            border: none;
            width: 100%;
            border-radius: 4px;
            cursor: pointer;
        }

        .btn:hover {
            background-color: #004d34;
        }
    </style>
</head>
<body>

<div class="form-container">
    <h2>Registrar Persona</h2>
    <form action="PersonaController" method="post">
        <input type="hidden" name="accion" value="registrar">
        
        <label>Nombre:</label>
        <input type="text" name="nombre" required>

        <label>Apellido:</label>
        <input type="text" name="apellido" required>

        <label>Tipo de Documento:</label>
        <select name="tipo_documento" required>
            <option value="CC">Cédula de Ciudadanía</option>
            <option value="TI">Tarjeta de Identidad</option>
            <option value="Pasaporte">Pasaporte</option>
        </select>

        <label>Número de Documento:</label>
        <input type="text" name="numero_documento" required>

        <label>Teléfono:</label>
        <input type="text" name="telefono">

        <label>Correo:</label>
        <input type="email" name="correo">

        <label>Tipo de Rol:</label>
        <select name="tipo_rol" required>
            <option value="Visitante">Visitante</option>
            <option value="Empleado">Empleado</option>
            <option value="Proveedor">Proveedor</option>
            <option value="Aprendiz">Aprendiz</option>
        </select>

        <button type="submit" class="btn">Registrar</button>
    </form>
</div>

</body>
</html>