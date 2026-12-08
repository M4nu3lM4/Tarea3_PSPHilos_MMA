package ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Principal {

    public static void main(String[] args) {
        Concierto concierto = new Concierto(10);

        //Colas de clientes una por taquilla

        List<Cliente> cola1 = new ArrayList<>();
        cola1.add(new Cliente("Manuel",3));
        cola1.add(new Cliente("Andres",2));
        cola1.add(new Cliente("Samuel",4));

        List<Cliente> cola2 = new ArrayList<>();

        cola2.add(new Cliente("Ana",6));
        cola2.add(new Cliente("Alba",5));
        cola2.add(new Cliente("Lucas",1));

        List<Cliente> cola3 = new ArrayList<>();
        cola3.add(new Cliente("Adrian",7));
        cola3.add(new Cliente("Sergio",8));
        cola3.add(new Cliente("Nacho",9));

        Taquilla taquilla1 = new Taquilla("Taquilla 1",concierto,cola1);
        Taquilla taquilla2 = new Taquilla("Taquilla 2",concierto,cola2);
        Taquilla taquilla3 = new Taquilla("Taquilla 3", concierto,cola3);

        TaquillaThread hilo1 = new TaquillaThread(taquilla1);
        hilo1.setName("hilo-1");

        Thread hilo2 = new Thread(new TaquillaRunnable(taquilla2),"hilo-2");

        Runnable tarea3 = () -> taquilla3.atenderCola();
        Thread hilo3 = new Thread(tarea3, "Hilo-3");

        hilo1.start();
        hilo2.start();
        hilo3.start();

        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();
        } catch (InterruptedException e) {
            System.err.println("ERROR: El hiloo se ha interrumpido.");
        }

        System.out.println();
        System.out.println("===========INFORME FINAL==========");
        System.out.println("Entradas vendidas:");
        for (Entrada entrada: concierto.getEntradasVendidas()){
            System.out.println(" Entrada "+ entrada.getNumEntrada()
            +" - "+entrada.getNombreComprador()
            +" - "+entrada.getNombreTaquilla());
        }
        int vendidas = concierto.getEntradasVendidas().size();
        System.out.println("Total vendido: "+ vendidas);
        System.out.println("Localidades restantes: "+ (concierto.getAforoInicial() - vendidas));
    }
}
