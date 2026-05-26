<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Clientes - BBC Bank</title>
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
                <h1 class="page-title">Gesti&oacute;n de Clientes</h1>
                <p class="page-subtitle">Administra los clientes registrados en el sistema</p>
            </div>

            <div class="stat-grid">
                <div class="stat-card">
                    <div class="stat-label">Total Clientes</div>
                    <div class="stat-value">${totalClientes}</div>
                </div>
                <div class="stat-card">
                    <div class="stat-label">Saldo Total</div>
                    <div class="stat-value">$${saldoTotal}</div>
                </div>
            </div>

            <div class="table-card">
                <div class="table-toolbar">
                    <span class="table-title">Listado de Clientes</span>
                    <div class="actions">
                        <a href="${pageContext.request.contextPath}/registrarcliente.jsp" class="btn btn-accent">
                            + Nuevo Cliente
                        </a>
                        <a href="${pageContext.request.contextPath}/ServletCredito?accion=nuevo" class="btn btn-primary">
                            + Nuevo Cr&eacute;dito
                        </a>
                        <a href="${pageContext.request.contextPath}/ServletCredito" class="btn btn-outline">
                            Ver Cr&eacute;ditos
                        </a>
                    </div>
                </div>
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nombre</th>
                            <th>Apellido</th>
                            <th>Email</th>
                            <th>Tel&eacute;fono</th>
                            <th>Saldo</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="cliente" items="${clientes}">
                            <tr>
                                <td><span class="badge badge-blue">#${cliente.idCliente}</span></td>
                                <td>${cliente.nombre}</td>
                                <td>${cliente.apellido}</td>
                                <td>${cliente.email}</td>
                                <td>${cliente.telefono}</td>
                                <td>$${cliente.saldo}</td>
                                <td>
                                    <div class="actions">
                                        <a href="ServletControlador?accion=editar&amp;idCliente=${cliente.idCliente}"
                                           class="btn btn-outline btn-sm">Editar</a>
                                        <a href="ServletControlador?accion=eliminar&amp;idCliente=${cliente.idCliente}"
                                           onclick="return confirm('&iquest;Seguro que desea eliminar este cliente?')"
                                           class="btn btn-danger btn-sm">Eliminar</a>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </body>
</html>
