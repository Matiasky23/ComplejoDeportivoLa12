package com.example.complejodeportivola12.modelo;

public interface IReservable {
    boolean validarDisponibilidad(int reservasCliente, int reservasTipo);
    String generarComprobante();
}