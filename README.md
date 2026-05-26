# BBC Bank — Sistema de Créditos Web

Aplicación web bancaria desarrollada con **Java EE (Servlets + JSP)** para la gestión de clientes, cuentas y créditos con cálculo automático de tabla de amortización.

---

## Características

- **Gestión de clientes** — Crear, editar y eliminar clientes con saldo inicial
- **Gestión de créditos** — Registrar créditos asociados a clientes con cálculo automático de cuota fija
- **Tabla de amortización** — Generación automática del plan de pagos mes a mes (capital, interés, deuda restante)
- **Gestión de cuentas** — CRUD completo de cuentas bancarias
- **Pool de conexiones** — Apache Commons DBCP2 para manejo eficiente de conexiones a MySQL
- **UI moderna** — Interfaz responsiva con tema bancario azul marino y dorado

---

## Tecnologías

| Capa | Tecnología | Versión |
|---|---|---|
| Lenguaje | Java (JDK) | 1.8 |
| API empresarial | Jakarta EE | 8.0.0 |
| Servidor de aplicaciones | GlassFish | 5.1.0 |
| Base de datos | MySQL | 8.x |
| Driver JDBC | mysql-connector-java | 8.0.17 |
| Pool de conexiones | Apache Commons DBCP2 | 2.11.0 |
| Build | Apache Maven | 3.x |
| Plugin compilador | maven-compiler-plugin | 3.1 |
| Plugin WAR | maven-war-plugin | 3.1.0 |
| Frontend | HTML5 + CSS3 custom | — |

---

## Estructura del proyecto

```
BancoWeb/
├── src/main/
│   ├── java/
│   │   ├── datos/               # Capa de acceso a datos (DAOs)
│   │   │   ├── Conexion.java
│   │   │   ├── ClienteDao.java
│   │   │   ├── CuentaDao.java
│   │   │   ├── CreditoDao.java
│   │   │   └── DetalleCreditoDao.java
│   │   ├── dominio/             # Entidades / modelos
│   │   │   ├── Cliente.java
│   │   │   ├── Cuenta.java
│   │   │   ├── Credito.java
│   │   │   └── DetalleCredito.java
│   │   └── web/                 # Controladores (Servlets)
│   │       ├── ServletControlador.java
│   │       ├── ServletCliente.java
│   │       ├── ServletCredito.java
│   │       └── ServletCuenta.java
│   └── webapp/
│       ├── css/style.css        # Estilos globales
│       ├── index.jsp
│       ├── cliente.jsp
│       ├── creditos.jsp
│       ├── registrarcliente.jsp
│       ├── registrarcredito.jsp
│       └── WEB-INF/
│           ├── modificarcliente.jsp
│           └── tablaamortizacion.jsp
└── pom.xml
```

---

## Requisitos previos

- Java JDK 1.8
- Apache Maven 3.x
- MySQL 8.x
- GlassFish Server 5.1.0
- NetBeans IDE (recomendado) o cualquier IDE compatible con Maven/Jakarta EE

---

## Configuración de la base de datos

1. Crear la base de datos en MySQL:

```sql
CREATE DATABASE bancoweb;
USE bancoweb;
```

2. Crear las tablas:

```sql
CREATE TABLE cliente (
    idCliente   INT          AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(100) NOT NULL,
    apellido    VARCHAR(100) NOT NULL,
    email       VARCHAR(150) NOT NULL,
    telefono    VARCHAR(20)  NOT NULL,
    saldo       DOUBLE       NOT NULL DEFAULT 0
);

CREATE TABLE cuenta (
    ctaId       INT          AUTO_INCREMENT PRIMARY KEY,
    ctaCliente  INT          NOT NULL,
    ctaTipo     VARCHAR(50)  NOT NULL,
    ctaNumero   VARCHAR(30)  NOT NULL,
    ctaRegistro DATETIME     NOT NULL,
    FOREIGN KEY (ctaCliente) REFERENCES cliente(idCliente)
);

CREATE TABLE credito (
    credId      INT          AUTO_INCREMENT PRIMARY KEY,
    credCliente INT          NOT NULL,
    credValor   DOUBLE       NOT NULL,
    credTasa    DOUBLE       NOT NULL,
    credTiempo  INT          NOT NULL,
    credFecha   DATETIME     NOT NULL,
    FOREIGN KEY (credCliente) REFERENCES cliente(idCliente)
);

CREATE TABLE detalle_credito (
    detalleId           INT    AUTO_INCREMENT PRIMARY KEY,
    detalleCreditoId    INT    NOT NULL,
    detalleNumCuota     INT    NOT NULL,
    detalleValorMensual DOUBLE NOT NULL,
    detalleInteres      DOUBLE NOT NULL,
    detalleCapital      DOUBLE NOT NULL,
    detalleDeudaTotal   DOUBLE NOT NULL,
    detalleFechaRegistro DATETIME NOT NULL,
    FOREIGN KEY (detalleCreditoId) REFERENCES credito(credId)
);
```

3. Verificar la configuración de conexión en `src/main/java/datos/Conexion.java`:

```java
private static final String JDBC_URL =
    "jdbc:mysql://localhost:3306/bancoweb?useSSL=false&serverTimezone=UTC";
private static final String JDBC_USER     = "root";
private static final String JDBC_PASSWORD = "";  // ajustar según tu entorno
```

---

## Instalación y ejecución

```bash
# 1. Clonar el repositorio
git clone https://github.com/tu-usuario/BancoWeb.git
cd BancoWeb

# 2. Compilar y empaquetar
mvn clean package

# 3. Desplegar el WAR en GlassFish
# Copiar target/BancoWeb-1.war al directorio de despliegue de GlassFish
# o usar el panel de administración de GlassFish (puerto 4848)
```

Con NetBeans basta con hacer clic derecho en el proyecto → **Run** y el IDE despliega automáticamente en GlassFish.

La aplicación queda disponible en:
```
http://localhost:8080/BancoWeb/
```

---

## Fórmula de amortización

La cuota fija mensual se calcula con la fórmula estándar de anualidades:

```
R = (A × i) / (1 − (1 + i)^−n)
```

| Variable | Descripción |
|---|---|
| `R` | Cuota fija mensual |
| `A` | Monto del crédito |
| `i` | Tasa de interés mensual (en decimal) |
| `n` | Número de meses |

---

## Flujo de la aplicación

```
Inicio → Lista de Clientes
           ├── Registrar cliente
           ├── Editar cliente
           ├── Eliminar cliente
           └── Ver créditos del sistema
                    ├── Registrar crédito (genera tabla de amortización automáticamente)
                    ├── Ver tabla de amortización
                    └── Eliminar crédito
```
