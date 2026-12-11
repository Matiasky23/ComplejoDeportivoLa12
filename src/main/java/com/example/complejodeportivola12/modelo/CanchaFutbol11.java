package com.example.complejodeportivola12.modelo;

import java.time.LocalDate;

public class CanchaFutbol11 extends ReservaCancha {
    private boolean iluminacionTorres;
    private int cantidadBalonesPro;

    public CanchaFutbol11(String codigoReserva, LocalDate fecha, int horasArriendo,
                          boolean esHorarioPrime, String estado, Cliente cliente,
                          boolean iluminacionTorres, int cantidadBalonesPro) {
        super(codigoReserva, fecha, horasArriendo, esHorarioPrime, estado, cliente);
        this.iluminacionTorres = iluminacionTorres;
        this.cantidadBalonesPro = cantidadBalonesPro;
    }

    @Override
    public double calcularCostoTotal() {
        double total = (getHorasArriendo() * 50000.0) + calcularRecargoPrime();
        if (iluminacionTorres) total += 12000.0;
        total += (cantidadBalonesPro * 2000.0);
        return total;
    }

    @Override
    public String getTipoCancha() { return "Fútbol 11"; }

    @Override
    public boolean validarDisponibilidad(int reservasCliente, int reservasTipo) {
        return reservasCliente < 3 && reservasTipo < 2;
    }

    public boolean isIluminacionTorres() { return iluminacionTorres; }
    public void setIluminacionTorres(boolean iluminacionTorres) { this.iluminacionTorres = iluminacionTorres; }
    public int getCantidadBalonesPro() { return cantidadBalonesPro; }
    public void setCantidadBalonesPro(int cantidadBalonesPro) { this.cantidadBalonesPro = cantidadBalonesPro; }
}