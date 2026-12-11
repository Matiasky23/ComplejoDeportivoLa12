package com.example.complejodeportivola12.dao;

import com.example.complejodeportivola12.conexion.ConexionBD;
import com.example.complejodeportivola12.modelo.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAOImpl implements IReservaDAO {

    @Override
    public boolean insertarReserva(ReservaCancha r) throws SQLException {
        guardarOActualizarCliente(r.getCliente());
        String sql = "INSERT INTO reserva_cancha (codigo_reserva, tipo_cancha, fecha, horas_arriendo, "
                + "es_horario_prime, estado, rut_cliente, tipo_superficie, incluye_arbitro, "
                + "es_techada, cantidad_petos, iluminacion_torres, cantidad_balones, costo_total) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, r.getCodigoReserva());
            ps.setString(2, r.getTipoCancha());
            ps.setDate(3, Date.valueOf(r.getFecha()));
            ps.setInt(4, r.getHorasArriendo());
            ps.setBoolean(5, r.isEsHorarioPrime());
            ps.setString(6, r.getEstado());
            ps.setString(7, r.getCliente().getRut());

            ps.setNull(8, Types.VARCHAR);
            ps.setNull(9, Types.BOOLEAN);
            ps.setNull(10, Types.BOOLEAN);
            ps.setNull(11, Types.INTEGER);
            ps.setNull(12, Types.BOOLEAN);
            ps.setNull(13, Types.INTEGER);

            if (r instanceof CanchaFutbolito f) {
                ps.setString(8, f.getTipoSuperficie());
                ps.setBoolean(9, f.isIncluyeArbitro());
            } else if (r instanceof CanchaBabyFutbol b) {
                ps.setBoolean(10, b.isEsTechada());
                ps.setInt(11, b.getCantidadPetos());
            } else if (r instanceof CanchaFutbol11 f11) {
                ps.setBoolean(12, f11.isIluminacionTorres());
                ps.setInt(13, f11.getCantidadBalonesPro());
            }

            ps.setDouble(14, r.calcularCostoTotal());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<ReservaCancha> listarTodas() throws SQLException {
        List<ReservaCancha> lista = new ArrayList<>();
        String sql = "SELECT r.*, c.nombre_completo, c.telefono, c.correo "
                + "FROM reserva_cancha r INNER JOIN cliente c ON r.rut_cliente = c.rut";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cli = new Cliente(
                        rs.getString("rut_cliente"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                );

                String codigo = rs.getString("codigo_reserva");
                String tipo = rs.getString("tipo_cancha");
                LocalDate fecha = rs.getDate("fecha").toLocalDate();
                int horas = rs.getInt("horas_arriendo");
                boolean prime = rs.getBoolean("es_horario_prime");
                String estado = rs.getString("estado");

                ReservaCancha reserva = null;
                switch (tipo) {
                    case "Futbolito" -> reserva = new CanchaFutbolito(
                            codigo, fecha, horas, prime, estado, cli,
                            rs.getString("tipo_superficie"), rs.getBoolean("incluye_arbitro")
                    );
                    case "Baby Fútbol" -> reserva = new CanchaBabyFutbol(
                            codigo, fecha, horas, prime, estado, cli,
                            rs.getBoolean("es_techada"), rs.getInt("cantidad_petos")
                    );
                    case "Fútbol 11" -> reserva = new CanchaFutbol11(
                            codigo, fecha, horas, prime, estado, cli,
                            rs.getBoolean("iluminacion_torres"), rs.getInt("cantidad_balones")
                    );
                }
                if (reserva != null) lista.add(reserva);
            }
        }
        return lista;
    }

    @Override
    public boolean actualizarReserva(ReservaCancha r) throws SQLException {
        guardarOActualizarCliente(r.getCliente());
        String sql = "UPDATE reserva_cancha SET fecha=?, horas_arriendo=?, es_horario_prime=?, "
                + "estado=?, rut_cliente=?, tipo_superficie=?, incluye_arbitro=?, "
                + "es_techada=?, cantidad_petos=?, iluminacion_torres=?, cantidad_balones=?, costo_total=? "
                + "WHERE codigo_reserva=?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(r.getFecha()));
            ps.setInt(2, r.getHorasArriendo());
            ps.setBoolean(3, r.isEsHorarioPrime());
            ps.setString(4, r.getEstado());
            ps.setString(5, r.getCliente().getRut());

            ps.setNull(6, Types.VARCHAR);
            ps.setNull(7, Types.BOOLEAN);
            ps.setNull(8, Types.BOOLEAN);
            ps.setNull(9, Types.INTEGER);
            ps.setNull(10, Types.BOOLEAN);
            ps.setNull(11, Types.INTEGER);

            if (r instanceof CanchaFutbolito f) {
                ps.setString(6, f.getTipoSuperficie());
                ps.setBoolean(7, f.isIncluyeArbitro());
            } else if (r instanceof CanchaBabyFutbol b) {
                ps.setBoolean(8, b.isEsTechada());
                ps.setInt(9, b.getCantidadPetos());
            } else if (r instanceof CanchaFutbol11 f11) {
                ps.setBoolean(10, f11.isIluminacionTorres());
                ps.setInt(11, f11.getCantidadBalonesPro());
            }

            ps.setDouble(12, r.calcularCostoTotal());
            ps.setString(13, r.getCodigoReserva());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminarReserva(String codigoReserva) throws SQLException {
        String sql = "DELETE FROM reserva_cancha WHERE codigo_reserva = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigoReserva);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean existeCodigo(String codigoReserva) throws SQLException {
        String sql = "SELECT COUNT(*) FROM reserva_cancha WHERE codigo_reserva = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigoReserva);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    @Override
    public Cliente buscarClientePorRut(String rut) throws SQLException {
        String sql = "SELECT * FROM cliente WHERE rut = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                            rs.getString("rut"),
                            rs.getString("nombre_completo"),
                            rs.getString("telefono"),
                            rs.getString("correo")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public boolean guardarOActualizarCliente(Cliente c) throws SQLException {
        String sql = "INSERT INTO cliente (rut, nombre_completo, telefono, correo) VALUES (?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE nombre_completo=VALUES(nombre_completo), "
                + "telefono=VALUES(telefono), correo=VALUES(correo)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getRut());
            ps.setString(2, c.getNombreCompleto());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getCorreo());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public int contarActivasPorCliente(String rut) throws SQLException {
        String sql = "SELECT COUNT(*) FROM reserva_cancha WHERE rut_cliente = ? AND estado <> 'Finalizada'";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    @Override
    public int contarActivasPorTipo(String tipoCancha) throws SQLException {
        String sql = "SELECT COUNT(*) FROM reserva_cancha WHERE tipo_cancha = ? AND estado <> 'Finalizada'";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tipoCancha);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }
}