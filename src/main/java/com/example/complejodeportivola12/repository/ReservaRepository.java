package com.example.complejodeportivola12.repository;

import com.example.complejodeportivola12.dao.IReservaDAO;
import com.example.complejodeportivola12.modelo.Cliente;
import com.example.complejodeportivola12.modelo.ReservaCancha;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReservaRepository {
    private final IReservaDAO reservaDAO;
    private final List<ReservaCancha> cacheReservas;

    public ReservaRepository(IReservaDAO reservaDAO) {
        this.reservaDAO = reservaDAO;
        this.cacheReservas = new ArrayList<>();
    }

    public List<ReservaCancha> obtenerTodas() throws SQLException {
        cacheReservas.clear();
        cacheReservas.addAll(reservaDAO.listarTodas());
        return new ArrayList<>(cacheReservas);
    }

    public boolean registrar(ReservaCancha reserva) throws SQLException {
        boolean exito = reservaDAO.insertarReserva(reserva);
        if (exito) cacheReservas.add(reserva);
        return exito;
    }

    public boolean actualizar(ReservaCancha reserva) throws SQLException {
        return reservaDAO.actualizarReserva(reserva);
    }

    public boolean eliminar(String codigoReserva) throws SQLException {
        boolean exito = reservaDAO.eliminarReserva(codigoReserva);
        if (exito) {
            cacheReservas.removeIf(r -> r.getCodigoReserva().equals(codigoReserva));
        }
        return exito;
    }

    public boolean existeCodigo(String codigoReserva) throws SQLException {
        return reservaDAO.existeCodigo(codigoReserva);
    }

    public Cliente buscarCliente(String rut) throws SQLException {
        return reservaDAO.buscarClientePorRut(rut);
    }

    public int contarActivasCliente(String rut) throws SQLException {
        return reservaDAO.contarActivasPorCliente(rut);
    }

    public int contarActivasTipo(String tipo) throws SQLException {
        return reservaDAO.contarActivasPorTipo(tipo);
    }
}