package com.astrea.core;

import org.junit.Test;

import static org.junit.Assert.*;

public class NaveTest {

    @Test
    public void debeCrearNaveCargaCorrectamente()
            throws AstreaException {

        NaveCarga nave = new NaveCarga(
                "CAR-001",
                "Titan",
                100.0,
                200.0,
                40.0,
                100.0
        );

        assertEquals("CAR-001", nave.getMatricula());
        assertEquals("Titan", nave.getModelo());
        assertEquals(100.0, nave.getCombustible(), 0.001);
        assertEquals(200.0, nave.getCapacidadCombustible(), 0.001);
        assertEquals(40.0, nave.getCargaActual(), 0.001);
    }

    @Test
    public void debeCrearNaveExploracionCorrectamente()
            throws AstreaException {

        NaveExploracion nave = new NaveExploracion(
                "EXP-001",
                "Odyssey",
                100.0,
                150.0
        );

        assertEquals(100.0, nave.getIntegridadEscudo(), 0.001);
        assertTrue(nave.isHiperviajeListo());
    }

    @Test
    public void debeRepostarCombustibleCorrectamente()
            throws AstreaException {

        NaveExploracion nave = new NaveExploracion(
                "EXP-002",
                "Voyager",
                50.0,
                100.0
        );

        nave.repostarCombustible(30.0);

        assertEquals(80.0, nave.getCombustible(), 0.001);
    }

    @Test
    public void debeConsumirCombustibleNormalEnNaveCarga()
            throws AstreaException {

        NaveCarga nave = new NaveCarga(
                "CAR-002",
                "Atlas",
                100.0,
                150.0,
                50.0,
                100.0
        );

        nave.viajar(10.0);

        // 10 años luz por 1.5 = 15 unidades
        assertEquals(85.0, nave.getCombustible(), 0.001);
    }

    @Test
    public void debeDuplicarConsumoCuandoSuperaMitadDeCarga()
            throws AstreaException {

        NaveCarga nave = new NaveCarga(
                "CAR-003",
                "Hercules",
                100.0,
                150.0,
                60.0,
                100.0
        );

        nave.viajar(10.0);

        // 10 años luz por 3.0 = 30 unidades
        assertEquals(70.0, nave.getCombustible(), 0.001);
    }

    @Test
    public void debeConsumirCeroPuntoOchoPorAnioLuz()
            throws AstreaException {

        NaveExploracion nave = new NaveExploracion(
                "EXP-003",
                "Pioneer",
                100.0,
                150.0
        );

        nave.viajar(10.0);

        // 10 años luz por 0.8 = 8 unidades
        assertEquals(92.0, nave.getCombustible(), 0.001);
    }

    @Test
    public void viajeFallidoDebeConservarCombustible()
            throws AstreaException {

        NaveCarga nave = new NaveCarga(
                "CAR-004",
                "Mercury",
                10.0,
                100.0,
                20.0,
                100.0
        );

        assertThrows(
                CombustibleInsuficienteException.class,
                () -> nave.viajar(10.0)
        );

        assertEquals(10.0, nave.getCombustible(), 0.001);
    }

    @Test
    public void debeRechazarRepostajeQueSupereCapacidad()
            throws AstreaException {

        NaveExploracion nave = new NaveExploracion(
                "EXP-004",
                "Nova",
                90.0,
                100.0
        );

        assertThrows(
                AstreaException.class,
                () -> nave.repostarCombustible(20.0)
        );

        assertEquals(90.0, nave.getCombustible(), 0.001);
    }

    @Test
    public void debeRechazarRepostajeNegativo()
            throws AstreaException {

        NaveExploracion nave = new NaveExploracion(
                "EXP-005",
                "Aurora",
                60.0,
                100.0
        );

        assertThrows(
                AstreaException.class,
                () -> nave.repostarCombustible(-10.0)
        );

        assertEquals(60.0, nave.getCombustible(), 0.001);
    }

    @Test
    public void hiperviajeSinCombustibleDebeConservarEstado()
            throws AstreaException {

        NaveExploracion nave = new NaveExploracion(
                "EXP-006",
                "Apollo",
                40.0,
                100.0
        );

        assertThrows(
                CombustibleInsuficienteException.class,
                () -> nave.activarHiperviaje(8.0)
        );

        assertEquals(40.0, nave.getCombustible(), 0.001);
    }

    @Test
    public void hiperviajeNormalDebeConsumirCincuentaUnidades()
            throws AstreaException {

        NaveExploracion nave = new NaveExploracion(
                "EXP-007",
                "Discovery",
                100.0,
                150.0
        );

        nave.activarHiperviaje(8.0);

        assertEquals(50.0, nave.getCombustible(), 0.001);
    }

    @Test
    public void warpExtremoPuedeProvocarFalla()
            throws AstreaException {

        boolean ocurrioFalla = false;

        /*
         * Se crean varias naves para comprobar la probabilidad de falla.
         * Cada intento utiliza una nave nueva para no agotar combustible.
         */
        for (int intento = 0; intento < 100; intento++) {
            NaveExploracion nave = new NaveExploracion(
                    "EXP-WARP-" + intento,
                    "Quantum",
                    100.0,
                    150.0
            );

            try {
                nave.activarHiperviaje(9.5);
            } catch (FallaSistemasException exception) {
                ocurrioFalla = true;

                assertFalse(nave.isHiperviajeListo());
                assertEquals(
                        100.0,
                        nave.getCombustible(),
                        0.001
                );

                break;
            }
        }

        assertTrue(
                "No se produjo ninguna falla en 100 intentos",
                ocurrioFalla
        );
    }

    @Test
    public void impactoDebeReducirIntegridadDelEscudo()
            throws AstreaException {

        NaveExploracion nave = new NaveExploracion(
                "EXP-008",
                "Guardian",
                100.0,
                150.0
        );

        nave.recibirImpacto(25.0);

        assertEquals(75.0, nave.getIntegridadEscudo(), 0.001);
    }

    @Test
    public void impactoDestructivoDebeLanzarExcepcion()
            throws AstreaException {

        NaveExploracion nave = new NaveExploracion(
                "EXP-009",
                "Sentinel",
                100.0,
                150.0
        );

        assertThrows(
                EscudoCriticoException.class,
                () -> nave.recibirImpacto(100.0)
        );

        assertEquals(0.0, nave.getIntegridadEscudo(), 0.001);
    }
}