<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Registrar Cliente - BBC Bank</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>
    <body>
        <nav class="navbar">
            <a href="${pageContext.request.contextPath}/ServletControlador" class="navbar-brand">
                <div class="brand-icon">B</div>
                <div>
                    <span class="brand-text">BBC Bank</span>
                    <span class="brand-sub">Cr&eacute;ditos &amp; Financiamiento</span>
                </div>
            </a>
            <ul class="navbar-nav">
                <li><a href="${pageContext.request.contextPath}/ServletControlador">Clientes</a></li>
                <li><a href="${pageContext.request.contextPath}/ServletCredito">Cr&eacute;ditos</a></li>
            </ul>
        </nav>

        <div class="page">
            <div class="page-header">
                <h1 class="page-title">Nuevo Cliente</h1>
                <p class="page-subtitle">Complete los datos para registrar un nuevo cliente</p>
            </div>

            <div class="form-card">
                <div class="form-header">
                    <h2>Datos del Cliente</h2>
                    <p>Todos los campos son obligatorios</p>
                </div>
                <div class="form-body">
                    <form action="${pageContext.request.contextPath}/ServletControlador?accion=insertar" method="POST">
                        <div class="form-group">
                            <label for="nombre">Nombre</label>
                            <input type="text" id="nombre" name="nombre" placeholder="Ingrese el nombre" required>
                        </div>
                        <div class="form-group">
                            <label for="apellido">Apellido</label>
                            <input type="text" id="apellido" name="apellido" placeholder="Ingrese el apellido" required>
                        </div>
                        <div class="form-group">
                            <label for="email">Correo Electr&oacute;nico</label>
                            <input type="email" id="email" name="email" placeholder="ejemplo@correo.com" required>
                        </div>
                        <div class="form-group">
                            <label for="telefono">Tel&eacute;fono</label>
                            <input type="tel" id="telefono" name="telefono" placeholder="N&uacute;mero de tel&eacute;fono" required>
                        </div>
                        <div class="form-group">
                            <label for="saldo">Saldo Inicial</label>
                            <input type="number" id="saldo" name="saldo" placeholder="0.00" step="0.01" min="0" required>
                        </div>
                        <div class="form-actions">
                            <button type="submit" class="btn btn-accent btn-lg">Registrar Cliente</button>
                            <a href="${pageContext.request.contextPath}/ServletControlador" class="btn btn-outline btn-lg">Cancelar</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </body>
</html>
