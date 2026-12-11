package com.example.complejodeportivola12.modelo;

import java.time.LocalDate;

public class CanchaBabyFutbol extends ReservaCancha {
    private boolean esTechada;
    private int cantidadPetos;

    public CanchaBabyFutbol(String codigoReserva, LocalDate fecha, int horasArriendo,
                            boolean esHorarioPrime, String estado, Cliente cliente,
                            boolean esTechada, int cantidadPetos) {
        super(codigoReserva, fecha, horasArriendo, esHorarioPrime, estado, cliente);
        this.esTechada = esTechada;
        this.cantidadPetos = cantidadPetos;
    }

    @Override
    public double calcularCostoTotal() {
        double total = (getHorasArriendo() * 18000.0) + calcularRecargoPrime();
        if (esTechada) total += 4000.0;
        total += (cantidadPetos * 500.0);
        return total;
    }

    @Override
    public String getTipoCancha() { return "Baby Fútbol"; }

    @Override
    public boolean validarDisponibilidad(int reservasCliente, int reservasTipo) {
        return reservasCliente < 3 && reservasTipo < 4;
    }

    public boolean isEsTechada() { return esTechada; }
    public void setEsTechada(boolean esTechada) { this.esTechada = esTechada; }
    public int getCantidadPetos() { return cantidadPetos; }
    public void setCantidadPetos(int cantidadPetos) { this.cantidadPetos = cantidadPetos; }
}