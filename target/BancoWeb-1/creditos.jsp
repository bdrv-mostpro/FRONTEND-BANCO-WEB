<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Cr&eacute;ditos - BBC Bank</title>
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
                <h1 class="page-title">Gesti&oacute;n de Cr&eacute;ditos</h1>
                <p class="page-subtitle">Lista de cr&eacute;ditos activos y simulaciones de pago</p>
            </div>

            <div class="table-card">
                <div class="table-toolbar">
                    <span class="table-title">Listado de Cr&eacute;ditos</span>
                    <div class="actions">
                        <a href="${pageContext.request.contextPath}/ServletCredito?accion=nuevo" class="btn btn-accent">
                            + Nuevo Cr&eacute;dito
                        </a>
                        <a href="${pageContext.request.contextPath}/ServletControlador" class="btn btn-outline">
                            &larr; Clientes
                        </a>
                    </div>
                </div>
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Cliente ID</th>
                            <th>Monto</th>
                            <th>Tasa %</th>
                            <th>Tiempo (meses)</th>
                            <th>Fecha</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="credito" items="${creditos}">
                            <tr>
                                <td><span class="badge badge-blue">#${credito.credId}</span></td>
                                <td>${credito.credCliente}</td>
                                <td>$${credito.credValor}</td>
                                <td>${credito.credTasa * 100}%</td>
                                <td>${credito.credTiempo} meses</td>
                                <td>${credito.credFecha}</td>
                                <td>
                                    <div class="actions">
                                        <a href="ServletCredito?accion=verDetalle&amp;credId=${credito.credId}"
                                           class="btn btn-primary btn-sm">Ver Tabla</a>
                                        <a href="ServletCredito?accion=eliminar&amp;credId=${credito.credId}"
                                           onclick="return confirm('&iquest;Seguro que desea eliminar este cr&eacute;dito?')"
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
