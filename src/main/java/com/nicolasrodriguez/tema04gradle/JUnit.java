package com.nicolasrodriguez.tema04gradle;

public class JUnit {

    //1
    public static int signo(int x) {
        if (x > 0) {
            return 1;
        } else if (x < 0) {
            return -1;
        }
        return 0;
    }

    //2
    public static String clasificarEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("Edad no válida");
        }
        if (edad < 6) {
            return "Infancia";
        } else if (edad < 12) {
            return "Niñez";
        } else if (edad < 18) {
            return "Adolescencia";
        } else if (edad < 25) {
            return "Juventud";
        } else if (edad < 60) {
            return "Adultez";
        } else {
            return "Vejez";
        }
    }

    //3
    public static int contarPositivos(int[] datos) {
        int contador = 0;
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] > 0) {
                contador++;
            }
        }
        return contador;
    }

    //4
    public static String calificacion(int nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota no válida");
        }
        return switch (nota) {
            case 0, 1, 2, 3, 4 -> "SUSPENSO";
            case 5 -> "SUFICIENTE";
            case 6 -> "BIEN";
            case 7, 8 -> "NOTABLE";
            default -> "SOBRESALIENTE";
        };
    }

    //5
    public static boolean esBisiesto(int anyo){
        if (anyo%400==0){
            return true;
        } else if (anyo%100==0) {
            return false;
        } else if (anyo%4==0) {
            return true;
        } else {
            return false;
        }
    }

    //6
    //valida que solo hayan estas tres jugadas
    public static boolean jugada(String tipo) {
        if (tipo.equals("PIEDRA")) {
            return true;
        } else if (tipo.equals("PAPEL")) {
            return true;
        } else if (tipo.equals("TIJERA"))  {
            return true;
        } else {
            return false;
        }
    }
    public static String jugar(String jugador1, String jugador2){

        if (!jugada(jugador1)||!jugada(jugador2))
            throw new IllegalArgumentException("Jugada no válida");

        if (jugador1.equals(jugador2)) {
            return "EMPATE";
        }

        if ((jugador1.equals("PIEDRA")&&jugador2.equals("TIJERA")) ||
                (jugador1.equals("PAPEL")&&jugador2.equals("PIEDRA")) ||
                (jugador1.equals("TIJERA")&&jugador2.equals("PAPEL"))) {
            return "GANA JUGADOR1";
        } else {
            return "GANA JUGADOR2";
        }
    }

    //7
    public static String evaluarContrasenya(String contra) {
        int puntos=0;
        if (contra==null) {
            return "Débil";
        }

        if (contra.matches(".*[A-Z].*")) puntos++;
        if (contra.matches(".*[a-z].*")) puntos++;
        if (contra.matches(".*[0-9].*")) puntos++;
        if (contra.matches(".*[^a-zA-Z0-9].*")) puntos++;

        if (puntos<=2) {
            return "Débil";
        } else if (puntos<=4) {
            return "Media";
        } else {
            return "Fuerte";
        }

    }


}
