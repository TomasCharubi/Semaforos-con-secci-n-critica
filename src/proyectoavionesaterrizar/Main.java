package proyectoavionesaterrizar;

import java.util.concurrent.Semaphore;

public class Main {

    public static void main(String[] args) {
        //Indico los valores de los semaforos contadores hay.
        Semaphore objeto_pista = new Semaphore(3);
        Semaphore objeto_trayecto = new Semaphore(1);
        Semaphore objeto_hangar = new Semaphore(10);

        //indico que se van a ejecutar 2 hilos(aviones).
        for (int i = 0; i < 4; i++) {
            Thread hilo = new Thread(new Logica(objeto_pista, objeto_hangar, objeto_trayecto, i));
            hilo.start();
        }
    }
}
