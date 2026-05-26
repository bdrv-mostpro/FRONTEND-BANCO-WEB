<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Editar Cliente - BBC Bank</title>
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
                <h1 class="page-title">Editar Cliente</h1>
                <p class="page-subtitle">Modificando datos del cliente #${cliente.idCliente}</p>
            </div>

            <div class="form-card">
                <div class="form-header">
                    <h2>Actualizar Datos</h2>
                    <p>Modifique los campos que desea actualizar</p>
                </div>
                <div class="form-body">
                    <form action="${pageContext.request.contextPath}/ServletControlador" method="POST">
                        <input type="hidden" name="accion" value="modificar" />
                        <input type="hidden" name="idCliente" value="${cliente.idCliente}" />

                        <div class="form-group">
                            <label for="nombre">Nombre</label>
                            <input type="text" id="nombre" name="nombre" value="${cliente.nombre}" required />
                        </div>
                        <div class="form-group">
                            <label for="apellido">Apellido</label>
                            <input type="text" id="apellido" name="apellido" value="${cliente.apellido}" required />
                        </div>
                        <div class="form-group">
                            <label for="email">Correo Electr&oacute;nico</label>
                            <input type="email" id="email" name="email" value="${cliente.email}" required />
                        </div>
                        <div class="form-group">
                            <label for="telefono">Tel&eacute;fono</label>
                            <input type="text" id="telefono" name="telefono" value="${cliente.telefono}" required />
                        </div>
                        <div class="form-group">
                            <label for="saldo">Saldo</label>
                            <input type="number" id="saldo" name="saldo" value="${cliente.saldo}"
                                   step="0.01" min="0" required />
                        </div>
                        <div class="form-actions">
                            <button type="submit" class="btn btn-accent btn-lg">Guardar Cambios</button>
                            <a href="${pageContext.request.contextPath}/ServletControlador" class="btn btn-outline btn-lg">Cancelar</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </body>
</html>
