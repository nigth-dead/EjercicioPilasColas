/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Colas.Ejercicio1.hilos;

import Colas.Ejercicio1.JuegoMemoriaColas;
import java.awt.Color;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

/**
 *
 * @author beren
 */
public class IniciarJuego extends Thread{
    private int tiempoespera;
    private int totalnumeros;
    private JuegoMemoriaColas juego;
    private Queue<Integer> secuenciaaleatoria;
    
    public IniciarJuego(int dificultad, JuegoMemoriaColas juego){
        this.juego = juego;
        switch(dificultad){
            case 2: this.tiempoespera = 400; this.totalnumeros = 7; break;
            case 3: this.tiempoespera = 300; this.totalnumeros = 9; break;
            case 4: this.tiempoespera = 200; this.totalnumeros = 11; break;
            case 5: this.tiempoespera = 100; this.totalnumeros = 13; break;
            case 6: this.tiempoespera = 500; this.totalnumeros = 5; break;
            default: this.tiempoespera = 500; this.totalnumeros = 5;
        }
    }
    
    @Override
    public void run(){
        generarSecuenciaAleatoria();
        mostrarNumeros();
        juego.iniciarPartida();
    }
    
    private void generarSecuenciaAleatoria() {
        secuenciaaleatoria = new LinkedList<>();
        Random random = new Random();
        for (int i = 0; i < totalnumeros; i++) {
            //devuelve un numero entre 0 y 8
            Integer numero = random.nextInt(8) + 1;
            secuenciaaleatoria.add(numero);
        }
    }
    
    private void mostrarNumeros(){
        while (!secuenciaaleatoria.isEmpty()){
            Integer numero = secuenciaaleatoria.remove();
            System.out.println("numero: "+numero);
            juego.actualizarBoton(juego.buscarBoton(numero), Color.green);
            espera(tiempoespera);
            juego.actualizarBoton(juego.buscarBoton(numero), Color.white);
            espera(tiempoespera);
            this.juego.agregarNumero(numero);
        }
    }
    
    private void espera(int milisegundos){
        try{
            Thread.sleep(milisegundos);
        }catch( InterruptedException ex){
            ex.printStackTrace();
        }
    }
    
}
