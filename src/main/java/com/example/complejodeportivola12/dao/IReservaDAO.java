package com.example.complejodeportivola12.dao;

import com.example.complejodeportivola12.modelo.Cliente;
import com.example.complejodeportivola12.modelo.ReservaCancha;
import java.sql.SQLException;
import java.util.List;

public interface IReservaDAO {
    boolean insertarReserva(ReservaCancha reserva) throws SQLException;
    List<ReservaCancha> listarTodas() throws SQLException;
    boolean actualizarReserva(ReservaCancha reserva) throws SQLException;
    boolean eliminarReserva(String codigoReserva) throws SQLException;
    boolean existeCodigo(String codigoReserva) throws SQLException;
    Cliente buscarClientePorRut(String rut) throws SQLException;
    boolean guardarOActualizarCliente(Cliente cliente) throws SQLException;
    int contarActivasPorCliente(String rut) throws SQLException;
    int contarActivasPorTipo(String tipoCancha) throws SQLException;
}