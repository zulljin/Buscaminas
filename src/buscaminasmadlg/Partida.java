/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buscaminasmadlg;


import java.util.Random;

/**
 *
 * @author MLarry
 */
public class Partida {
    private Jugador jugador;
    private int id;
    private boolean ganada;
    private int partida;

    private final int[][] tablero = new int[8][8]; // ahora es de instancia
    private final int AGUA = 0;
    private final int MINA = 1;
    private final int DESCUBIERTO = 2;

    private final int numMinas = 6;
    private int minasDescubiertas;

    public Partida(Jugador jugador) {
        this.jugador = jugador;
        this.partida = 0;
        this.minasDescubiertas = 0;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isGanada() {
        return ganada;
    }

    public void setGanada(boolean ganada) {
        this.ganada = ganada;
    }

    public int getPartida() {
        return partida;
    }

    public void setPartida(int partida) {
        this.partida = partida;
    }

    public int getMinasDescubiertas() {
        return minasDescubiertas;
    }

    public void setMinasDescubiertas(int minasDescubiertas) {
        this.minasDescubiertas = minasDescubiertas;
    }

    
    public void inicializarTablero() {
        for (int i = 0; i < tablero.length; i++)
            for (int j = 0; j < tablero[0].length; j++)
                tablero[i][j] = AGUA;

        Random rand = new Random();
        int minasColocadas = 0;
        while (minasColocadas < numMinas) {
            int fila = rand.nextInt(tablero.length);
            int col = rand.nextInt(tablero[0].length);
            if (tablero[fila][col] != MINA) {
                tablero[fila][col] = MINA;
                minasColocadas++;
            }
        }
    }

    public void procesar(int fila, int col) {
        if (tablero[fila][col] == MINA) {
            System.out.println("¡Perdiste! Había una mina en (" + (fila + 1) + "/" + (col + 1) + ")");
            partida++;
        } else if (tablero[fila][col] == DESCUBIERTO) {
            System.out.println("Ya habías descubierto esta casilla, intenta de nuevo");
        } else {
            System.out.println("Casilla (" + (fila + 1) + "/" + (col + 1) + ") libre de minas");
            descubrirCasillas(fila, col);
        }
    }

    public void descubrirCasillas(int fila, int col) {
        System.out.println("Estado de las casillas alrededor:");
        int nuevaFila, nuevaColumna;
        String estado;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                nuevaFila = fila + i;
                nuevaColumna = col + j;

                if (nuevaFila >= 0 && nuevaFila < tablero.length &&
                    nuevaColumna >= 0 && nuevaColumna < tablero[0].length &&
                    !(i == 0 && j == 0)) {

                    if (tablero[nuevaFila][nuevaColumna] == MINA) {
                        estado = "MINA";
                        minasDescubiertas++;
                        tablero[nuevaFila][nuevaColumna] = DESCUBIERTO;
                    } else if (tablero[nuevaFila][nuevaColumna] != DESCUBIERTO) {
                        estado = "AGUA";
                        tablero[nuevaFila][nuevaColumna] = DESCUBIERTO;
                    } else {
                        estado = "YA DESCUBIERTO";
                    }

                    System.out.println("Casilla (" + (nuevaFila + 1) + ", " + (nuevaColumna + 1) + ") --> " + estado);
                }
            }
        }

        tablero[fila][col] = DESCUBIERTO;
    }

    public boolean finalPartida() {
        if (minasDescubiertas == numMinas) {
            this.ganada = true;
            System.out.println("¡Has descubierto todas las minas! ¡Has ganado!");
            return true;
        } else {
            System.out.println("Sigue intentándolo...");
            this.ganada = false;
        }
        return false;
    }

   
}