/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package buscaminasmadlg;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.sql.Statement;


public class Principal {
        private static String url = "jdbc:mysql://localhost:3306/BBuscaminas";
        private static String usuario = "root";
        private static String password = "";
        
    public static void main(String[] args) {
          ArrayList<Jugador> jugadores = buscarJugadores(url, usuario, password);
        try {
		Connection con = DriverManager.getConnection(url, usuario, password); 
                Scanner sc = new Scanner(System.in);
		
                jugadores.add(new Jugador("Juan", 3, 1, 4));
                jugadores.add(new Jugador("Nano", 1, 2, 3));
                jugadores.add(new Jugador("Cris", 0, 1, 1));
                for (Jugador j : jugadores) {  // para guardar en la BBDD los creados aqui (no tendría sentido con una BBDD real)
                    guardarJugador(con, j);
                }
		Jugador jugadorActual = Jugador.obtenerORegistrarJugador(jugadores); //esta sería la buena
                if (!jugadores.contains(jugadorActual)) {
                    guardarJugador(con, jugadorActual);
                    }
	
            System.out.println("Ranking jugadores: ");
            listaJugadores(jugadores);
        boolean otra = true;

        while (otra) {
            Partida pnueva = new Partida(jugadorActual);
            pnueva.inicializarTablero();
           System.out.println("\n¡¡COMIENZA EL JUEGO!!");

        // Lógica del turno de la partida
        int intentos = 0; // que sería las veces que puede pisar una mina sin que se reinicie el programa
            do {
                int fila = leerFila();
                int col = leerColumna();
                pnueva.procesar(fila, col);
                intentos++;
                pnueva.finalPartida();
            } while (intentos < 4 || !pnueva.isGanada());

        // Almacena la partida jugada
            jugadorActual.getPartidas().add(pnueva);
            jugadorActual.contarPartidas();
            actualizarJugador(con, jugadorActual);
        //Mostrar lista jugadores
        System.out.println("Ranking jugadores: ");
            listaJugadores(jugadores);
        // Preguntar si quiere otra
            System.out.println("¿Quieres jugar otra partida? (Si/No)");
            String respuesta = sc.next().trim().toLowerCase();
            otra = respuesta.equals("si");
        }
        
        con.close();
        } catch (Exception ex) {ex.printStackTrace();}
        
    }
    
	private static int leerFila() {	
		    Scanner sc = new Scanner(System.in);
		    int fila;
			do {System.out.print("Fila (1-8) ");fila = sc.nextInt()-1;} while (fila<0 || fila>7);
			return fila;
	}

	private static int leerColumna() {	
	    Scanner sc = new Scanner(System.in);
	    int col;
	    do {System.out.print("Col  (1-8) ");col  = sc.nextInt()-1;} while (col<0 || col>7);
	    return col;
        }
      public static ArrayList<Jugador> buscarJugadores(String url, String usuario, String password) {
		ArrayList<Jugador> jugadores = new ArrayList<Jugador>();
		
		try {
			Connection con= DriverManager.getConnection(url,usuario,password);
			
                        Statement st= con.createStatement();		
			String consulta="SELECT * FROM TJugador";

			ResultSet rs = st.executeQuery(consulta);	
                        while(rs.next()){
                            Jugador j = new Jugador(rs.getString(2), rs.getInt(3), rs.getInt(4), rs.getInt(5));
                            //suponemos que la primera columna es el id
                            jugadores.add(j);
                        }
                        
                       st.close();
                       rs.close();
                        } catch(Exception ex) {ex.printStackTrace();}
                
                return jugadores;
      }

        private static boolean guardarJugador(Connection con, Jugador j) {
            try {
		String consulta = "INSERT INTO TJugador (Alias, Ganadas, Perdidas, Totales) VALUES (?,?,?,?)";
		PreparedStatement ps = con.prepareStatement(consulta); 
                    ps.setString(1, j.getAlias());
                    ps.setInt(2, j.getPartidaganada());
                    ps.setInt(3, j.getPartidaperdida());
                    ps.setInt(4, j.getNumeropartidas());
                ps.executeUpdate();
                ps.close();
            
            } catch (Exception ex) {return false;} 
		return true;
	}
        private static boolean actualizarJugador(Connection con, Jugador j) {
            try {
		String consulta = "UPDATE TJugador SET Ganadas = ?, Perdidas = ?, Totales = ? WHERE Alias = ?";
		PreparedStatement ps = con.prepareStatement(consulta); 
                    ps.setInt(1, j.getPartidaganada());
                    ps.setInt(2, j.getPartidaperdida());
                    ps.setInt(3, j.getNumeropartidas());
                    ps.setString(4, j.getAlias());
                ps.executeUpdate();
                ps.close();
            
            } catch (Exception ex) {return false;} 
		return true;
	}
        private static void listaJugadores(ArrayList<Jugador> jugadores) {
            Collections.sort(jugadores);
            System.out.printf("%-12s | %7s | %8s | %5s\n", "Alias", "Ganadas", "Perdidas", "Total");
            System.out.println("--------------------------------------------"); 
                for (Jugador j : jugadores) {
                System.out.println(j);
            }
        }
}
