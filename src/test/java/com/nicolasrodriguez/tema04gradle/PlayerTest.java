package com.nicolasrodriguez.tema04gradle;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void curarSumaVida(){
        Player player=new Player("Steve", 10, 10);
        player.curar(20);
        assertEquals(30, player.getVida());
    }

    @Test
    void curarAUnMuertoNoFunciona(){
        Player player=new Player("Pelli", 0, 10);
        player.curar(20);
        assertEquals(0, player.getVida());
    }

    @Test
    void curarNoSuperaMaximo(){
        Player player=new Player("Ayoub", 100, 10);
        player.curar(50);
        assertEquals(100, player.getVida());
    }

    @Test
    void constructorNoPermiteVidaNegativa() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Player("Mario", -10, 20);
        });
    }

    @Test
    void constructorNoPermiteAtaqueNegativo() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Player("Mario", 50, -10);
        });
    }

    @Test
    void constructorInicializaTodosLosCampos() {
        String nombre="Roberto";
        int vida=10;
        int ataque=10;

        Player player=new Player(nombre, vida, ataque);
        assertEquals("Roberto", player.getNombre());
        assertEquals(10, player.getVida());
        assertEquals(10, player.getAtaque());
    }

    @Test
    void recibirDanyoReduceVida() {
        Player player=new Player("Nico", 50, 10);
        player.recibirDanyo(20);
        assertEquals(30, player.getVida());
    }
}