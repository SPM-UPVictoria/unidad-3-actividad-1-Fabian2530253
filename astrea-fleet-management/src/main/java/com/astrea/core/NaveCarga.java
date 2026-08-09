package com.astrea.core;

public class NaveCarga extends NaveEspacial {

    private double cargaActual;
    private double cargaMaxima;

    public NaveCarga(
            String matricula,
            String modelo,
            double combustibleInicial,
            double capacidadCombustible,
            double cargaActual,
            double cargaMaxima
    ) throws AstreaException {

        super(
                matricula,
                modelo,
                combustibleInicial,
                capacidadCombustible
        );

        if (cargaActual < 0) {
            throw new AstreaException(
                    "La carga actual no puede ser negativa"
            );
        }

        if (cargaMaxima <= 0) {
            throw new AstreaException(
                    "La carga máxima debe ser positiva"
            );
        }

        if (cargaActual > cargaMaxima) {
            throw new AstreaException(
                    "La carga actual no puede superar la carga máxima"
            );
        }

        this.cargaActual = cargaActual;
        this.cargaMaxima = cargaMaxima;
    }

    @Override
    public void viajar(double distanciaAniosLuz)
            throws CombustibleInsuficienteException, AstreaException {

        if (distanciaAniosLuz <= 0) {
            throw new AstreaException(
                    "La distancia debe ser positiva"
            );
        }

        double consumoPorAnioLuz = 1.5;

        if (cargaActual > cargaMaxima * 0.5) {
            consumoPorAnioLuz = 3.0;
        }

        double combustibleNecesario =
                distanciaAniosLuz * consumoPorAnioLuz;

        if (combustible < combustibleNecesario) {
            throw new CombustibleInsuficienteException(
                    "No hay combustible suficiente para realizar el viaje"
            );
        }

        combustible -= combustibleNecesario;
    }

    public double getCargaActual() {
        return cargaActual;
    }

    public double getCargaMaxima() {
        return cargaMaxima;
    }
}