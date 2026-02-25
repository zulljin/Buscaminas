/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buscaminasmadlg;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author MLarry
 */
public class Jugador implements Comparable <Jugador> {
    private int id;
    private String alias;
    private ArrayList <Partida> partidas;
    private int partidaganada;
    private int partidaperdida;
    private int numeropartidas;

    public Jugador() {
    }

    public Jugador(String alias) {
        this.alias = alias;
        this.partidas = new ArrayList<>();
    }

    public Jugador(String alias, int partidaganada, int partidaperdida, int numeropartidas) {
        this.alias = alias;
        this.partidaganada = partidaganada;
        this.partidaperdida = partidaperdida;
        this.numeropartidas = numeropartidas;
        this.partidas = new ArrayList<>(); //para evitar null
    }
    

    public Jugador(int id, String alias, ArrayList<Partida> partidas, int partidaganada, int partidaperdida, int numeropartidas) {
        this.id = id;
        this.alias = alias;
        this.partidas = partidas;
        this.partidaganada = partidaganada;
        this.partidaperdida = partidaperdida;
        this.numeropartidas = numeropartidas;
    }

    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public ArrayList<Partida> getPartidas() {
        return partidas;
    }

    public void setPartidas(ArrayList<Partida> partidas) {
        this.partidas = partidas;
    }

    public int getPartidaganada() {
        return partidaganada;
    }

    public void setPartidaganada(int partidaganada) {
        this.partidaganada = partidaganada;
    }

    public int getPartidaperdida() {
        return partidaperdida;
    }

    public void setPartidaperdida(int partidaperdida) {
        this.partidaperdida = partidaperdida;
    }

    public int getNumeropartidas() {
        return numeropartidas;
    }

    public void setNumeropartidas(int numeropartidas) {
        this.numeropartidas = numeropartidas;
    }

    @Override
    public String toString() {
        return String.format("%-12s | %7d | %8d | %5d", alias, partidaganada, partidaperdida, numeropartidas);
    }

    
    public boolean equals (Jugador j){
        return this.alias.equals(j.alias);
    }

    @Override
    public int compareTo(Jugador j) {
      return j.partidaganada-this.partidaganada;
    }
    
    public static Jugador obtenerORegistrarJugador(ArrayList<Jugador> jugadores) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce tu alias: ");
        String alias = sc.next();
    
        // Buscar si ya existe
        for (Jugador j : jugadores) {
            if (j.getAlias().equals(alias)) {
                System.out.println("Bienvenido de vuelta, " + j.getAlias());
                return j;
            }
        }

        // Si no existe, crear nuevo jugador
        Jugador nuevoJugador = new Jugador(alias);
        jugadores.add(nuevoJugador);
        System.out.println("Bienvenido nuevo jugador, " + nuevoJugador.getAlias());
        return nuevoJugador;
}
    public void contarPartidas() {
   
    if (partidas != null) {
        for (Partida p : partidas) {
            if (p.isGanada()) {
                partidaganada++;
            } else {
                partidaperdida++;
            }
        }
    }
    numeropartidas = partidaganada + partidaperdida;
}
}
