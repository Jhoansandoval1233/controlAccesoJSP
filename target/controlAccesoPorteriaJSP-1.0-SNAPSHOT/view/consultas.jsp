<%-- 
    Document   : Consultas
    Created on : 7/08/2025, 11:36:41 a. m.
    Author     : sando
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Consultas de Registros</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f5f5f5;
        }
        h1 {
            color: #39A900;
            text-align: center;
            margin-bottom: 20px;
        }
        form {
            margin-bottom: 20px;
            text-align: center;
        }
        label {
            font-weight: bold;
            color: #333333;
        }
        input[type="text"] {
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 5px;
            margin-left: 5px;
        }
        .btn {
            background-color: #39A900;
            color: white;
            padding: 8px 12px;
            text-decoration: none;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            margin-left: 10px;
        }
        .btn:hover {
            background-color: #2d8200;
        }
        table {
            border-collapse: collapse;
            width: 100%;
            background-color: white;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        th, td {
            border: 1px solid #ddd;
            padding: 8px;
            text-align: left;
        }
        th {
            background-color: #39A900;
            color: white;
        }
        tr:nth-child(even) {
            background-color: #f9f9f9;
        }
        tr:hover {
            background-color: #e6ffe6;
        }
        p {
            text-align: center;
            color: #666666;
            margin-top: 20px;
        }
    </style>
</head>
<body>

<h1>Consultas de Registros</h1>

<!-- Formulario de búsqueda -->
<form action="ConsultasController" method="get">
    <label for="idRegistro">Buscar por ID de Registro:</label>
    <input type="text" id="idRegistro" name="idRegistro" placeholder="Ingrese ID">
    <button type="submit" class="btn">Buscar</button>
</form>

<!-- Tabla de resultados -->
<table>
    <thead>
    <tr>
        <th>ID Registro</th>
        <th>Fecha y Hora</th>
        <th>Persona</th>
        <th>Vehículo</th>
        <th>Elemento</th>
        <th>Tipo</th>
        <th>Observaciones</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="registro" items="${listaRegistros}">
        <tr>
            <td>${registro.idRegistro}</td>
            <td>${registro.fechaHora}</td>
            <td>${registro.persona.nombre}</td>
            <td>
                <c:if test="${not empty registro.vehiculo}">
                    ${registro.vehiculo.placa} - ${registro.vehiculo.modelo}
                </c:if>
                <c:if test="${empty registro.vehiculo}">
                    Sin vehículo
                </c:if>
            </td>
            <td>
                <c:if test="${not empty registro.elemento}">
                    ${registro.elemento.nombre}
                </c:if>
                <c:if test="${empty registro.elemento}">
                    Sin elemento
                </c:if>
            </td>
            <td>${registro.tipo}</td>
            <td>${registro.observaciones}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<!-- Si no hay registros -->
<c:if test="${empty listaRegistros}">
    <p>No se encontraron registros.</p>
</c:if>

</body>
</html>