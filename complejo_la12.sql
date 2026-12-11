-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 11-12-2026 a las 22:32:00
-- Versión del servidor: 10.11.19-MariaDB
-- Versión de PHP: 8.3.37

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `complejo_la12`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
  `rut` varchar(12) NOT NULL,
  `nombre_completo` varchar(100) NOT NULL,
  `telefono` varchar(25) DEFAULT NULL,
  `correo` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`rut`, `nombre_completo`, `telefono`, `correo`) VALUES
('208810614', 'TOMAS', '99423212', 'hollaaa123@gmail.com'),
('213529706', 'Matias Cabezas', '994203476', 'matias.cabezas2003@gmail.com'),
('213529716', 'Matias Cabezas', '994203432', 'matias.cabezas2003@gmail.com'),
('MATIIAS', 'MATIAS CABEZAS', '994203245', 'mat.cabezas@gmail.com');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `reserva_cancha`
--

CREATE TABLE `reserva_cancha` (
  `codigo_reserva` varchar(8) NOT NULL,
  `tipo_cancha` varchar(20) NOT NULL,
  `fecha` date NOT NULL,
  `horas_arriendo` int(11) NOT NULL,
  `es_horario_prime` tinyint(1) NOT NULL,
  `estado` varchar(20) NOT NULL,
  `rut_cliente` varchar(12) NOT NULL,
  `tipo_superficie` varchar(30) DEFAULT NULL,
  `incluye_arbitro` tinyint(1) DEFAULT NULL,
  `es_techada` tinyint(1) DEFAULT NULL,
  `cantidad_petos` int(11) DEFAULT NULL,
  `iluminacion_torres` tinyint(1) DEFAULT NULL,
  `cantidad_balones` int(11) DEFAULT NULL,
  `costo_total` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `reserva_cancha`
--

INSERT INTO `reserva_cancha` (`codigo_reserva`, `tipo_cancha`, `fecha`, `horas_arriendo`, `es_horario_prime`, `estado`, `rut_cliente`, `tipo_superficie`, `incluye_arbitro`, `es_techada`, `cantidad_petos`, `iluminacion_torres`, `cantidad_balones`, `costo_total`) VALUES
('RES-001', 'Futbolito', '2026-12-11', 1, 1, 'Confirmada', '213529716', 'Pasto Natural', 1, NULL, NULL, NULL, NULL, 50000),
('RES-002', 'Baby Fútbol', '2026-12-11', 1, 0, 'Pendiente', 'MATIIAS', NULL, NULL, 0, 1, NULL, NULL, 18500),
('RES-005', 'Fútbol 11', '2026-12-11', 5, 0, 'Finalizada', '208810614', NULL, NULL, NULL, NULL, 1, 4, 270000);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`rut`);

--
-- Indices de la tabla `reserva_cancha`
--
ALTER TABLE `reserva_cancha`
  ADD PRIMARY KEY (`codigo_reserva`),
  ADD KEY `rut_cliente` (`rut_cliente`);

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `reserva_cancha`
--
ALTER TABLE `reserva_cancha`
  ADD CONSTRAINT `reserva_cancha_ibfk_1` FOREIGN KEY (`rut_cliente`) REFERENCES `cliente` (`rut`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
