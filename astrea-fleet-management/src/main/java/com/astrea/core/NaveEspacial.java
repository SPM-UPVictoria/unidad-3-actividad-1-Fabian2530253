package com.astrea.core;

public abstract class NaveEspacial {

    protected String matricula;
    protected String modelo;
    protected double combustible;
    protected double capacidadCombustible;

    public NaveEspacial(
            String matricula,
            String modelo,
            double combustibleInicial,
            double capacidadCombustible
    ) throws AstreaException {

        if (matricula == null || matricula.isBlank()) {
            throw new AstreaException("La matrícula no puede estar vacía");
        }

        if (modelo == null || modelo.isBlank()) {
            throw new AstreaException("El modelo no puede estar vacío");
        }

        if (combustibleInicial <= 0) {
            throw new AstreaException(
                    "El combustible inicial debe ser positivo"
            );
        }

        if (capacidadCombustible <= 0) {
            throw new AstreaException(
                    "La capacidad de combustible debe ser positiva"
            );
        }

        if (combustibleInicial > capacidadCombustible) {
            throw new AstreaException(
                    "El combustible inicial no puede superar la capacidad"
            );
        }

        this.matricula = matricula;
        this.modelo = modelo;
        this.combustible = combustibleInicial;
        this.capacidadCombustible = capacidadCombustible;
    }

    public void repostarCombustible(double cantidad)
            throws AstreaException {

        if (cantidad < 0) {
            throw new AstreaException(
                    "La cantidad de combustible no puede ser negativa"
            );
        }

        if (combustible + cantidad > capacidadCombustible) {
            throw new AstreaException(
                    "El repostaje supera la capacidad máxima"
            );
        }

        combustible += cantidad;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getModelo() {
        return modelo;
    }

    public double getCombustible() {
        return combustible;
    }

    public double getCapacidadCombustible() {
        return capacidadCombustible;
    }

    public abstract void viajar(double distanciaAniosLuz)
            throws CombustibleInsuficienteException, AstreaException;
}