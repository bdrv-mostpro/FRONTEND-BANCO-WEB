<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<fmt:setLocale value="es_CO"/>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Tabla de Amortizaci&oacute;n - BBC Bank</title>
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
                <h1 class="page-title">Tabla de Amortizaci&oacute;n</h1>
                <p class="page-subtitle">Plan de pagos mensual del cr&eacute;dito &mdash; Planeaci&oacute;n de pago</p>
            </div>

            <div class="summary-grid">
                <div class="summary-card">
                    <div class="summary-label">Cuota Fija Mensual</div>
                    <div class="summary-value">$${cuotaFija}</div>
                </div>
                <div class="summary-card">
                    <div class="summary-label">Inter&eacute;s Total Pagado</div>
                    <div class="summary-value">$${interesTotal}</div>
                </div>
            </div>

            <div class="table-card">
                <div class="table-toolbar">
                    <span class="table-title">Detalle Mensual de Pagos</span>
                    <div class="actions">
                        <a href="${pageContext.request.contextPath}/ServletCredito" class="btn btn-outline btn-sm">
                            &larr; Ver Cr&eacute;ditos
                        </a>
                        <a href="${pageContext.request.contextPath}/ServletControlador" class="btn btn-outline btn-sm">
                            Clientes
                        </a>
                    </div>
                </div>
                <table>
                    <thead>
                        <tr>
                            <th>Cuota #</th>
                            <th>Cuota Fija Mensual</th>
                            <th>Inter&eacute;s Mensual</th>
                            <th>Amortizaci&oacute;n Capital</th>
                            <th>Deuda Total</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="detalle" items="${detalles}">
                            <tr>
                                <td><span class="badge badge-blue">${detalle.detalleNumCuota}</span></td>
                                <td>
                                    $<fmt:formatNumber value="${detalle.detalleValorMensual}"
                                                      maxFractionDigits="0"
                                                      groupingUsed="true"/>
                                </td>
                                <td>
                                    $<fmt:formatNumber value="${detalle.detalleInteres}"
                                                      maxFractionDigits="0"
                                                      groupingUsed="true"/>
                                </td>
                                <td>
                                    $<fmt:formatNumber value="${detalle.detalleCapital}"
                                                      maxFractionDigits="0"
                                                      groupingUsed="true"/>
                                </td>
                                <td>
                                    $<fmt:formatNumber value="${detalle.detalleDeudaTotal}"
                                                      maxFractionDigits="0"
                                                      groupingUsed="true"/>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </body>
</html>
