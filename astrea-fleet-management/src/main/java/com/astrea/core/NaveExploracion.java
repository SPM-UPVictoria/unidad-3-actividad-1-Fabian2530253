package com.astrea.core;

public class NaveExploracion extends NaveEspacial
        implements Propulsable, Defendible {

    private double integridadEscudo;
    private boolean hiperviajeListo;

    public NaveExploracion(
            String matricula,
            String modelo,
            double combustibleInicial,
            double capacidadCombustible
    ) throws AstreaException {

        super(
                matricula,
                modelo,
                combustibleInicial,
                capacidadCombustible
        );

        this.integridadEscudo = 100.0;
        this.hiperviajeListo = true;
    }

    @Override
    public void viajar(double distanciaAniosLuz)
            throws CombustibleInsuficienteException, AstreaException {

        if (distanciaAniosLuz <= 0) {
            throw new AstreaException(
                    "La distancia debe ser positiva"
            );
        }

        double combustibleNecesario =
                distanciaAniosLuz * 0.8;

        if (combustible < combustibleNecesario) {
            throw new CombustibleInsuficienteException(
                    "No hay combustible suficiente para realizar el viaje"
            );
        }

        combustible -= combustibleNecesario;
    }

    @Override
    public void activarHiperviaje(double factorWarp)
            throws FallaSistemasException,
                   CombustibleInsuficienteException {

        if (combustible < 50.0) {
            throw new CombustibleInsuficienteException(
                    "Se necesitan al menos 50 unidades de combustible"
            );
        }

        if (factorWarp > 9.0 && Math.random() < 0.30) {
            hiperviajeListo = false;

            throw new FallaSistemasException(
                    "El núcleo de hiperviaje sufrió una falla"
            );
        }

        combustible -= 50.0;
    }

    @Override
    public void recibirImpacto(double potenciaDano)
            throws EscudoCriticoException {

        if (integridadEscudo <= 0.0) {
            throw new EscudoCriticoException(
                    "Los escudos están inhabilitados"
            );
        }

        double integridadRestante =
                integridadEscudo - potenciaDano;

        if (integridadRestante <= 0.0) {
            integridadEscudo = 0.0;

            throw new EscudoCriticoException(
                    "El impacto destruyó los escudos"
            );
        }

        integridadEscudo = integridadRestante;
    }

    public double getIntegridadEscudo() {
        return integridadEscudo;
    }

    public boolean isHiperviajeListo() {
        return hiperviajeListo;
    }
}