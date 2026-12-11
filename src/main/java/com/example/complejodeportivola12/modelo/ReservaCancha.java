package com.example.complejodeportivola12.modelo;

import java.time.LocalDate;

public abstract class ReservaCancha implements IReservable {
    private String codigoReserva;
    private LocalDate fecha;
    private int horasArriendo;
    private boolean esHorarioPrime;
    private String estado;
    private Cliente cliente;

    public ReservaCancha(String codigoReserva, LocalDate fecha, int horasArriendo,
                         boolean esHorarioPrime, String estado, Cliente cliente) {
        this.codigoReserva = codigoReserva;
        this.fecha = fecha;
        this.horasArriendo = horasArriendo;
        this.esHorarioPrime = esHorarioPrime;
        this.estado = estado;
        this.cliente = cliente;
    }

    public abstract double calcularCostoTotal();
    public abstract String getTipoCancha();

    protected double calcularRecargoPrime() {
        return this.esHorarioPrime ? 5000.0 : 0.0;
    }

    @Override
    public String generarComprobante() {
        return "Reserva: " + codigoReserva + " | Tipo: " + getTipoCancha() +
                " | Cliente: " + cliente.getNombreCompleto() + " | Total: $" + calcularCostoTotal();
    }

    public String getCodigoReserva() { return codigoReserva; }
    public void setCodigoReserva(String codigoReserva) { this.codigoReserva = codigoReserva; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public int getHorasArriendo() { return horasArriendo; }
    public void setHorasArriendo(int horasArriendo) { this.horasArriendo = horasArriendo; }
    public boolean isEsHorarioPrime() { return esHorarioPrime; }
    public void setEsHorarioPrime(boolean esHorarioPrime) { this.esHorarioPrime = esHorarioPrime; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
}