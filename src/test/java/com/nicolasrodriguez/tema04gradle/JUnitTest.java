package com.nicolasrodriguez.tema04gradle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class JUnitTest {

    //Ejercicio1
    @Test
    void probarPositivo() {
        assertEquals(1, JUnit.signo(2));
    }

    @Test
    void probarNegativo() {
        assertEquals(-1, JUnit.signo(-2));
    }

    @Test
    void probarCero() {
        assertEquals(0, JUnit.signo(0));
    }

    //Ejercicio2
    @Test
    void probarEdadNoValida() {
        assertThrows(IllegalArgumentException.class, () -> {
            JUnit.clasificarEdad(-1);
        });
    }

    @Test
    void probarInfancia() {
        assertEquals("Infancia", JUnit.clasificarEdad(0));
        assertEquals("Infancia", JUnit.clasificarEdad(5));
    }

    @Test
    void probarNinyez() {
        assertEquals("Niñez", JUnit.clasificarEdad(6));
    }

    @Test
    void probarAdolescencia() {
        assertEquals("Adolescencia", JUnit.clasificarEdad(12));
    }

    @Test
    void probarJuventud() {
        assertEquals("Juventud", JUnit.clasificarEdad(18));
    }

    @Test
    void probarAdultez() {
        assertEquals("Adultez", JUnit.clasificarEdad(25));
    }

    @Test
    void probarVejez() {
        assertEquals("Vejez", JUnit.clasificarEdad(60));
    }

    //Ejercicio3
    @Test
    void ArrayVacio(){
        int[] entrada={};
        assertEquals(0,JUnit.contarPositivos(entrada));
    }

    @Test
    void ArrayNegativos(){
        int[] entrada={-1, -2, -3};
        assertEquals(0,JUnit.contarPositivos(entrada));
    }

    @Test
    void ArrayMezcla(){
        int[] entrada={0, 1, -2};
        assertEquals(1,JUnit.contarPositivos(entrada));
    }

    //Ejercicio4
    @Test
    void probarNotaNoValida() {
        assertThrows(IllegalArgumentException.class, () -> JUnit.calificacion(-1));
        assertThrows(IllegalArgumentException.class, () -> JUnit.calificacion(12));
    }

    @Test
    void probarSuspenso() {
        assertEquals("SUSPENSO", JUnit.calificacion(4));
        assertEquals("SUSPENSO", JUnit.calificacion(0));
    }

    @Test
    void probarSuficiente() {
        assertEquals("SUFICIENTE", JUnit.calificacion(5));
    }

    @Test
    void probarBien() {
        assertEquals("BIEN", JUnit.calificacion(6));
    }

    @Test
    void probarNotable() {
        assertEquals("NOTABLE", JUnit.calificacion(7));
        assertEquals("NOTABLE", JUnit.calificacion(8));
    }

    @Test
    void probarSobresaliente() {
        assertEquals("SOBRESALIENTE", JUnit.calificacion(9));
        assertEquals("SOBRESALIENTE", JUnit.calificacion(10));
    }

    @ParameterizedTest
    @CsvSource({
            "0, SUSPENSO",
            "4, SUSPENSO",
            "5, SUFICIENTE",
            "6, BIEN",
            "7, NOTABLE",
            "8, NOTABLE",
            "9, SOBRESALIENTE",
            "9, SOBRESALIENTE"
    })
    void testParametizado(int nota, String esperado) {
        assertEquals(esperado, JUnit.calificacion(0));
    }

    //Ejercicio5
    @Test
    void probarBisiestos() {
        assertTrue(JUnit.esBisiesto(2024));
        assertTrue(JUnit.esBisiesto(2000));
    }

    @Test
    void probarNoBisiestos() {
        assertFalse(JUnit.esBisiesto(1900));
        assertFalse(JUnit.esBisiesto(2023));
    }

    //Ejercicio6
    @Test
    void testJugadaNoValida() {
        assertThrows(IllegalArgumentException.class, () -> JUnit.jugar("HOLA", "PIEDRA"));
    }

    @Test
    void testEmpate() {
        assertEquals("EMPATE", JUnit.jugar("TIJERA", "TIJERA"));
    }

    @Test
    void testGanaJugador1() {
        assertEquals("GANA JUGADOR 1", JUnit.jugar("PIEDRA", "TIJERA"));
        assertEquals("GANA JUGADOR 1", JUnit.jugar("PAPEL", "PIEDRA"));
        assertEquals("GANA JUGADOR 1", JUnit.jugar("TIJERA", "PAPEL"));
    }

    @Test
    void testGanaJugador2() {
        assertEquals("GANA JUGADOR 2", JUnit.jugar("TIJERA", "PIEDRA"));
    }

    //Ejercicio7
    @Test
    void testContraDebil() {
        // 1 punto
        assertEquals("DEBIL", JUnit.evaluarContrasenya("1234"));
        // 2 puntos (límite)
        assertEquals("DEBIL", JUnit.evaluarContrasenya("a123"));
    }

    @Test
    void testContraMedia() {
        // 3 puntos
        assertEquals("MEDIA", JUnit.evaluarContrasenya("Aa123"));
        // 4 puntos
        assertEquals("MEDIA", JUnit.evaluarContrasenya("Aa123!"));
    }

    @Test
    void testContraFuerte() {
        // 5 puntos
        assertEquals("FUERTE", JUnit.evaluarContrasenya("Aa123!€#"));
    }
}