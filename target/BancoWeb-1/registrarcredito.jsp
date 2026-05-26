<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Registrar Cr&eacute;dito - BBC Bank</title>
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
                <h1 class="page-title">Nuevo Cr&eacute;dito</h1>
                <p class="page-subtitle">Simula y registra un cr&eacute;dito con tabla de amortizaci&oacute;n autom&aacute;tica</p>
            </div>

            <div class="form-card">
                <div class="form-header">
                    <h2>Datos del Cr&eacute;dito</h2>
                    <p>F&oacute;rmula: R = (A &times; i) / (1 &minus; (1+i)&minus;&sup;n)</p>
                </div>
                <div class="form-body">
                    <form action="${pageContext.request.contextPath}/ServletCredito" method="POST">
                        <input type="hidden" name="accion" value="insertar" />
                        <div class="form-group">
                            <label for="credCliente">Cliente</label>
                            <select id="credCliente" name="credCliente">
                                <c:forEach var="cliente" items="${clientes}">
                                    <option value="${cliente.idCliente}">
                                        #${cliente.idCliente} - ${cliente.nombre} ${cliente.apellido}
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="form-group">
                            <label for="credValor">Monto del Cr&eacute;dito (A)</label>
                            <input type="number" id="credValor" name="credValor"
                                   placeholder="0.00" step="0.01" min="0" required />
                        </div>
                        <div class="form-group">
                            <label for="credTasa">Tasa Mensual (i) en %</label>
                            <input type="number" id="credTasa" name="credTasa"
                                   placeholder="0.00" step="0.01" min="0" required />
                        </div>
                        <div class="form-group">
                            <label for="credTiempo">Tiempo en Meses (n)</label>
                            <input type="number" id="credTiempo" name="credTiempo"
                                   placeholder="12" min="1" required />
                        </div>
                        <div class="form-actions">
                            <button type="submit" class="btn btn-accent btn-lg">Calcular y Registrar</button>
                            <a href="${pageContext.request.contextPath}/ServletControlador" class="btn btn-outline btn-lg">Cancelar</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </body>
</html>
