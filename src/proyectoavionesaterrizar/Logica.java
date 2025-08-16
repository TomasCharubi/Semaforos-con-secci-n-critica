package proyectoavionesaterrizar;

import java.util.concurrent.Semaphore;

public class Logica implements Runnable {

    private Semaphore pista;
    private Semaphore hangar;
    private Semaphore trayecto;
    private int id;

    public Logica(Semaphore pista, Semaphore hangar, Semaphore trayecto, int id) {
        this.pista = pista;
        this.hangar = hangar;
        this.trayecto = trayecto;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            System.out.println("Avion:" + id + " espera la pista...");
            pista.acquire();
            Thread.sleep(9000);
            System.out.println("Avion:" + id+ " aterrizo");
            System.out.println("");

            System.out.println("Avion:" + id + " esta esperando un hangar...");
            hangar.acquire();
            Thread.sleep(9000);
            System.out.println("");

            System.out.println("Avion:" + id + " espera el trayecto...");
            trayecto.acquire();
            Thread.sleep(9000);
            System.out.println("");
            System.out.println("Avion:" + id + " avanzo el trayecto...");

            //Devuelvo recursos.
            trayecto.release();
            pista.release();

            Thread.sleep(9000);
            System.out.println("");
            System.out.println("Avion:" + id + " ocupa el hangar");

        } catch (Exception e) {

        }
    }

}
