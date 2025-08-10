<%-- 
    Document   : Registros.jsp
    Created on : 7/08/2025, 11:07:44 p. m.
    Author     : sando
--%>

<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registro de Visitas</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            background-color: #f5f5f5;
        }
        header {
            background-color: #39A900;
            padding: 15px;
            text-align: center;
            color: white;
        }
        .container {
            max-width: 600px;
            margin: 30px auto;
            background: white;
            padding: 25px;
            border-radius: 8px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        h2 {
            color: #39A900;
            margin-bottom: 20px;
            text-align: center;
        }
        label {
            display: block;
            margin-top: 12px;
            font-weight: bold;
            color: #333;
        }
        input, select, button {
            padding: 8px;
            margin-top: 5px;
            width: 100%;
            box-sizing: border-box;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
        input:focus, select:focus {
            border-color: #39A900;
            outline: none;
        }
        .opcional {
            margin-top: 10px;
            padding: 15px;
            background: #f4f4f4;
            border-radius: 4px;
        }
        button {
            background-color: #39A900;
            color: white;
            border: none;
            margin-top: 20px;
            cursor: pointer;
            font-size: 16px;
            border-radius: 4px;
        }
        button:hover {
            background-color: #2e8700;
        }
    </style>
    <script>
        function toggleVehiculo() {
            const vehiculoDiv = document.getElementById("vehiculoOpcional");
            vehiculoDiv.style.display = document.getElementById("checkVehiculo").checked ? "block" : "none";
        }

        function toggleElemento() {
            const elementoDiv = document.getElementById("elementoOpcional");
            elementoDiv.style.display = document.getElementById("checkElemento").checked ? "block" : "none";
        }
    </script>
</head>
<body>
    <header>
        <h1>Control de Acceso - Registro de Visitas</h1>
    </header>
    <div class="container">
        <h2>Formulario de Registro</h2>
        <form action="RegistroVisitaServlet" method="post">

            <!-- Número de Cédula -->
            <label for="cedula">Número de Cédula:</label>
            <input type="text" name="cedula" id="cedula" required>

            <!-- Tipo de Entrada -->
            <label for="tipoEntrada">Tipo de Movimiento:</label>
            <select name="tipoEntrada" id="tipoEntrada" required>
                <option value="">Seleccione...</option>
                <option value="entrada">Entrada</option>
                <option value="salida">Salida</option>
            </select>

            <!-- Vehículo Opcional -->
            <label>
                <input type="checkbox" id="checkVehiculo" onclick="toggleVehiculo()"> Registrar vehículo
            </label>
            <div id="vehiculoOpcional" class="opcional" style="display:none;">
                <label for="tipoVehiculo">Tipo de Vehículo:</label>
                <select name="tipoVehiculo" id="tipoVehiculo">
                    <option value="">Seleccione...</option>
                    <option value="moto">Moto</option>
                    <option value="carro">Carro</option>
                </select>

                <label for="placa">Placa:</label>
                <input type="text" name="placa" id="placa">
            </div>

            <!-- Elemento Opcional -->
            <label>
                <input type="checkbox" id="checkElemento" onclick="toggleElemento()"> Registrar elemento
            </label>
            <div id="elementoOpcional" class="opcional" style="display:none;">
                <label for="tipoElemento">Tipo de Elemento:</label>
                <input type="text" name="tipoElemento" id="tipoElemento" placeholder="Ej: Portátil, Tablet, Herramienta">

                <label for="serial">Serial del Elemento:</label>
                <input type="text" name="serial" id="serial">
            </div>

            <!-- Botón -->
            <button type="submit">Registrar Visita</button>
        </form>
    </div>
</body>
</html>