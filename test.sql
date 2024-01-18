-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: localhost
-- Tiempo de generación: 18-01-2024 a las 05:04:29
-- Versión del servidor: 11.3.1-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `test`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `bonos`
--

CREATE TABLE IF NOT EXISTS `bonos` (
  `ID_Empleado` varchar(255) UNIQUE DEFAULT NULL,
  `Nombre` varchar(255) DEFAULT NULL,
  `Monto` double DEFAULT NULL,
  `Fecha_De_Entrega` varchar(255) DEFAULT NULL,
  `Recurrente` tinyint(1) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `bonos`
--

INSERT INTO `bonos` (`ID_Empleado`, `Nombre`, `Monto`, `Fecha_De_Entrega`, `Recurrente`) VALUES
('11111', 'Bono 1', 1234, '1/14/2024', 0);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `contratos`
--

CREATE TABLE IF NOT EXISTS `contratos` (
  `ID_Contrato` varchar(50) UNIQUE DEFAULT NULL,
  `Tipo_Contrato` varchar(50) DEFAULT NULL,
  `Fecha_Inicio` date DEFAULT NULL,
  `Fecha_Final` date DEFAULT NULL,
  `Salario` longtext DEFAULT NULL,
  `Tiempo_Libre` int(11) DEFAULT NULL,
  `Horario_Laboral` longtext DEFAULT NULL,
  `ID_Empleado` varchar(250) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `contratos`
--

INSERT INTO `contratos` (`ID_Contrato`, `Tipo_Contrato`, `Fecha_Inicio`, `Fecha_Final`, `Salario`, `Tiempo_Libre`, `Horario_Laboral`, `ID_Empleado`) VALUES
('123456', 'tipo x', '2024-01-14', '2025-01-14', '11111', 5, '11111', '11111');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `deducciones`
--

CREATE TABLE IF NOT EXISTS `deducciones` (
  `ID_Empleado` varchar(255) UNIQUE DEFAULT NULL,
  `Nombre` varchar(255) DEFAULT NULL,
  `Tipo` varchar(255) DEFAULT NULL,
  `Porcentaje` int(11) DEFAULT NULL,
  `Monto_Fijo` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `deducciones`
--

INSERT INTO `deducciones` (`ID_Empleado`, `Nombre`, `Tipo`, `Porcentaje`, `Monto_Fijo`) VALUES
('11111', 'Deduccion 1', 'tipo 1', 10, 4);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `departamentos`
--

CREATE TABLE IF NOT EXISTS `departamentos` (
  `Nombre` varchar(255) DEFAULT NULL,
  `Dependencia_Departamento` varchar(255) DEFAULT NULL,
  `ID_Departamento` varchar(255) UNIQUE DEFAULT NULL,
  `Contacto` varchar(255) DEFAULT NULL,
  `ID_Empleados` varchar(255) DEFAULT NULL,
  `Gerente` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `departamentos`
--

INSERT INTO `departamentos` (`Nombre`, `Dependencia_Departamento`, `ID_Departamento`, `Contacto`, `ID_Empleados`, `Gerente`) VALUES
('Dep. 1', NULL, '123456', '0414-1234567,0414-7654321', '11111', '11111'),
('Dep. 2', 'Dep. 1', '7890', '0414-1234567,0414-7654321', '', '22222');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `empleados`
--

CREATE TABLE IF NOT EXISTS `empleados` (
  `Nombre` varchar(50) DEFAULT NULL,
  `Edad` int(11) DEFAULT NULL,
  `Sexo` char(1) DEFAULT NULL,
  `Nacionalidad` varchar(50) DEFAULT NULL,
  `Identificacion` int(11) DEFAULT NULL,
  `Direccion` varchar(150) DEFAULT NULL,
  `Telefono` varchar(50) DEFAULT NULL,
  `Correo` varchar(50) DEFAULT NULL,
  `Estado_Civil` varchar(50) DEFAULT NULL,
  `Escolaridad` varchar(50) DEFAULT NULL,
  `Profesion` varchar(50) DEFAULT NULL,
  `ID_Empleado` tinytext UNIQUE DEFAULT NULL,
  `Experiencia_Laboral` longtext DEFAULT NULL,
  `Fecha` tinytext DEFAULT NULL,
  `Contratos` longtext DEFAULT NULL,
  `Habilidades` longtext DEFAULT NULL,
  `Departamento` varchar(50) DEFAULT NULL,
  `Beneficios` longtext DEFAULT NULL,
  `Reconocimientos` longtext DEFAULT NULL,
  `Puesto` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `empleados`
--

INSERT INTO `empleados` (`Nombre`, `Edad`, `Sexo`, `Nacionalidad`, `Identificacion`, `Direccion`, `Telefono`, `Correo`, `Estado_Civil`, `Escolaridad`, `Profesion`, `ID_Empleado`, `Experiencia_Laboral`, `Fecha`, `Contratos`, `Habilidades`, `Departamento`, `Beneficios`, `Reconocimientos`, `Puesto`) VALUES
('Luis', 18, 'M', 'Venezolano', 34567890, 'Calle 1', '0414-1234567', 'luis@gmail.com', 'Soltero', 'Bachiller', 'Ing. Informático', '11111', 'exp 1,exp 2', '25/12/2023', 'contrato generico', 'habilidad 1,habilidad 2', 'Recursos humanos', 'beneficio 1,beneficio 2', 'reconocimiento 1,reconocimiento 2', 'Jefe de Recursos Humanos');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `empresas`
--

CREATE TABLE IF NOT EXISTS `empresas` (
  `Nombre` varchar(255) DEFAULT NULL,
  `Direccion` varchar(255) DEFAULT NULL,
  `Departamentos` varchar(255) DEFAULT NULL,
  `Identificador` varchar(255) UNIQUE DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `empresas`
--

INSERT INTO `empresas` (`Nombre`, `Direccion`, `Departamentos`, `Identificador`) VALUES
('Empresa 1', 'Calle 1', '123456', '12345');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `gerentes`
--

CREATE TABLE IF NOT EXISTS `gerentes` (
  `ID_Gerente` varchar(255) UNIQUE DEFAULT NULL,
  `Departamento_A_Cargo` varchar(255) DEFAULT NULL,
  `Permisos` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `gerentes`
--

INSERT INTO `gerentes` (`ID_Gerente`, `Departamento_A_Cargo`, `Permisos`) VALUES
('11111', 'Dep. 1', NULL);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `horarios_laborales`
--

CREATE TABLE IF NOT EXISTS `horarios_laborales` (
  `ID_Empleado` varchar(255) UNIQUE DEFAULT NULL,
  `Inicio` time DEFAULT NULL,
  `Fin` time DEFAULT NULL,
  `Entrada` time DEFAULT NULL,
  `Salida` time DEFAULT NULL,
  `Horas_Extra` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `horarios_laborales`
--

INSERT INTO `horarios_laborales` (`ID_Empleado`, `Inicio`, `Fin`, `Entrada`, `Salida`, `Horas_Extra`) VALUES
('11111', '09:00:00', '16:00:00', '15:00:00', '14:00:00', 10);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `permisos`
--

CREATE TABLE IF NOT EXISTS `permisos` (
  `Nombre` varchar(255) DEFAULT NULL,
  `Identificador` varchar(255) UNIQUE DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `permisos`
--

INSERT INTO `permisos` (`Nombre`, `Identificador`) VALUES
('Permiso 1', '11111'),
('Permiso 2', '11111');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `salarios`
--

CREATE TABLE IF NOT EXISTS `salarios` (
  `ID_Empleado` varchar(255) UNIQUE DEFAULT NULL,
  `Salario_Basico` double DEFAULT NULL,
  `Bonificaciones` varchar(255) DEFAULT NULL,
  `Deducciones` varchar(255) DEFAULT NULL,
  `Salario_Neto` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `salarios`
--

INSERT INTO `salarios` (`ID_Empleado`, `Salario_Basico`, `Bonificaciones`, `Deducciones`, `Salario_Neto`) VALUES
('11111', 0, 'Bono 1', 'Deduccion 1', 0);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
