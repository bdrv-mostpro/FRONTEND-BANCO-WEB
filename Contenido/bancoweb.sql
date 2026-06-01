-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1:3306
-- Tiempo de generación: 01-06-2026 a las 23:15:17
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `bancoweb`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
  `id_cliente` int(11) NOT NULL,
  `cliente_usuario` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `apellido` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `telefono` varchar(20) NOT NULL,
  `saldo` double NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`id_cliente`, `cliente_usuario`, `nombre`, `apellido`, `email`, `telefono`, `saldo`) VALUES
(1, 3, 'Anita', 'Moreno', 'anita@gmail.com', '3112223344', 5000000),
(2, 4, 'Santiago', 'Mora', 'santiago@gmail.com', '3187654321', 3200000),
(3, 5, 'Maria', 'Gonzalez', 'maria@gmail.com', '3209876543', 850000),
(4, 6, 'Andres', 'Pedraza', 'andres@gmail.com', '3154567890', 1500000),
(5, 7, 'Pedro', 'Lopez', 'pedro@gmail.com', '3167778899', 2000000);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `credito`
--

CREATE TABLE `credito` (
  `cred_id` int(11) NOT NULL,
  `cred_numero` varchar(30) NOT NULL,
  `cred_cliente` int(11) NOT NULL,
  `cred_asesor` int(11) NOT NULL,
  `cred_valor` double NOT NULL,
  `cred_tasa` float NOT NULL,
  `cred_tiempo` int(11) NOT NULL,
  `cred_tipo` varchar(30) NOT NULL,
  `cred_fecha` datetime NOT NULL DEFAULT current_timestamp(),
  `cred_estado` varchar(20) NOT NULL DEFAULT 'activo'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

--
-- Volcado de datos para la tabla `credito`
--

INSERT INTO `credito` (`cred_id`, `cred_numero`, `cred_cliente`, `cred_asesor`, `cred_valor`, `cred_tasa`, `cred_tiempo`, `cred_tipo`, `cred_fecha`, `cred_estado`) VALUES
(1, 'CR-2026-0001', 1, 1, 10000000, 1.9, 36, 'Inversion', '2026-06-01 16:14:44', 'activo'),
(2, 'CR-2026-0002', 2, 2, 5000000, 5, 12, 'Avance', '2026-06-01 16:14:44', 'activo'),
(3, 'CR-2026-0003', 3, 1, 8000000, 1.9, 36, 'Inversion', '2026-06-01 16:14:44', 'activo');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cuenta`
--

CREATE TABLE `cuenta` (
  `cta_id` int(11) NOT NULL,
  `cta_cliente` int(11) NOT NULL,
  `cta_tipo` varchar(50) NOT NULL,
  `cta_numero` varchar(30) NOT NULL,
  `cta_registro` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

--
-- Volcado de datos para la tabla `cuenta`
--

INSERT INTO `cuenta` (`cta_id`, `cta_cliente`, `cta_tipo`, `cta_numero`, `cta_registro`) VALUES
(1, 1, 'Ahorro', '001-100-001', '2026-06-01 16:14:44'),
(2, 2, 'Corriente', '001-100-002', '2026-06-01 16:14:44'),
(3, 3, 'Ahorro', '001-100-003', '2026-06-01 16:14:44'),
(4, 4, 'Nomina', '001-100-004', '2026-06-01 16:14:44'),
(5, 5, 'Ahorro', '001-100-005', '2026-06-01 16:14:44');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `detalle_credito`
--

CREATE TABLE `detalle_credito` (
  `detalle_id` int(11) NOT NULL,
  `detalle_credito_id` int(11) NOT NULL,
  `detalle_num_cuota` int(11) NOT NULL,
  `detalle_valor_mensual` double NOT NULL,
  `detalle_interes` float NOT NULL,
  `detalle_capital` float NOT NULL,
  `detalle_deuda_total` double NOT NULL,
  `detalle_fecha_registro` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

--
-- Volcado de datos para la tabla `detalle_credito`
--

INSERT INTO `detalle_credito` (`detalle_id`, `detalle_credito_id`, `detalle_num_cuota`, `detalle_valor_mensual`, `detalle_interes`, `detalle_capital`, `detalle_deuda_total`, `detalle_fecha_registro`) VALUES
(1, 1, 1, 406368, 190000, 216368, 9783632, '2026-06-01 16:14:44'),
(2, 1, 2, 406368, 185889, 220479, 9563153, '2026-06-01 16:14:44'),
(3, 1, 3, 406368, 181700, 224668, 9338485, '2026-06-01 16:14:44'),
(4, 2, 1, 564127, 250000, 314127, 4685873, '2026-06-01 16:14:44'),
(5, 2, 2, 564127, 234294, 329833, 4356040, '2026-06-01 16:14:44'),
(6, 2, 3, 564127, 217802, 346325, 4009715, '2026-06-01 16:14:44'),
(7, 3, 1, 325094, 152000, 173094, 7826906, '2026-06-01 16:14:44'),
(8, 3, 2, 325094, 148711, 176383, 7650523, '2026-06-01 16:14:44'),
(9, 3, 3, 325094, 145360, 179734, 7470789, '2026-06-01 16:14:44');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`id_cliente`),
  ADD UNIQUE KEY `cliente_usuario` (`cliente_usuario`);

--
-- Indices de la tabla `credito`
--
ALTER TABLE `credito`
  ADD PRIMARY KEY (`cred_id`),
  ADD UNIQUE KEY `cred_numero` (`cred_numero`),
  ADD KEY `cred_cliente` (`cred_cliente`),
  ADD KEY `cred_asesor` (`cred_asesor`);

--
-- Indices de la tabla `cuenta`
--
ALTER TABLE `cuenta`
  ADD PRIMARY KEY (`cta_id`),
  ADD UNIQUE KEY `cta_numero` (`cta_numero`),
  ADD KEY `cta_cliente` (`cta_cliente`);

--
-- Indices de la tabla `detalle_credito`
--
ALTER TABLE `detalle_credito`
  ADD PRIMARY KEY (`detalle_id`),
  ADD KEY `detalle_credito_id` (`detalle_credito_id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `cliente`
--
ALTER TABLE `cliente`
  MODIFY `id_cliente` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `credito`
--
ALTER TABLE `credito`
  MODIFY `cred_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `cuenta`
--
ALTER TABLE `cuenta`
  MODIFY `cta_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `detalle_credito`
--
ALTER TABLE `detalle_credito`
  MODIFY `detalle_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `cliente`
--
ALTER TABLE `cliente`
  ADD CONSTRAINT `cliente_ibfk_1` FOREIGN KEY (`cliente_usuario`) REFERENCES `usuario` (`user_id`);

--
-- Filtros para la tabla `credito`
--
ALTER TABLE `credito`
  ADD CONSTRAINT `credito_ibfk_1` FOREIGN KEY (`cred_cliente`) REFERENCES `cliente` (`id_cliente`),
  ADD CONSTRAINT `credito_ibfk_2` FOREIGN KEY (`cred_asesor`) REFERENCES `asesor` (`asesor_id`);

--
-- Filtros para la tabla `cuenta`
--
ALTER TABLE `cuenta`
  ADD CONSTRAINT `cuenta_ibfk_1` FOREIGN KEY (`cta_cliente`) REFERENCES `cliente` (`id_cliente`);

--
-- Filtros para la tabla `detalle_credito`
--
ALTER TABLE `detalle_credito`
  ADD CONSTRAINT `detalle_credito_ibfk_1` FOREIGN KEY (`detalle_credito_id`) REFERENCES `credito` (`cred_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
