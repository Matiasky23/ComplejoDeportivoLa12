package com.example.complejodeportivola12.modelo;

import java.time.LocalDate;

public class CanchaFutbolito extends ReservaCancha {
    private String tipoSuperficie;
    private boolean incluyeArbitro;

    public CanchaFutbolito(String codigoReserva, LocalDate fecha, int horasArriendo,
                           boolean esHorarioPrime, String estado, Cliente cliente,
                           String tipoSuperficie, boolean incluyeArbitro) {
        super(codigoReserva, fecha, horasArriendo, esHorarioPrime, estado, cliente);
        this.tipoSuperficie = tipoSuperficie;
        this.incluyeArbitro = incluyeArbitro;
    }

    @Override
    public double calcularCostoTotal() {
        double total = (getHorasArriendo() * 25000.0) + calcularRecargoPrime();
        if (incluyeArbitro) total += 15000.0;
        if ("Pasto Natural".equalsIgnoreCase(tipoSuperficie)) total += 5000.0;
        return total;
    }

    @Override
    public String getTipoCancha() { return "Futbolito"; }

    @Override
    public boolean validarDisponibilidad(int reservasCliente, int reservasTipo) {
        return reservasCliente < 3 && reservasTipo < 4;
    }

    public String getTipoSuperficie() { return tipoSuperficie; }
    public void setTipoSuperficie(String tipoSuperficie) { this.tipoSuperficie = tipoSuperficie; }
    public boolean isIncluyeArbitro() { return incluyeArbitro; }
    public void setIncluyeArbitro(boolean incluyeArbitro) { this.incluyeArbitro = incluyeArbitro; }
}