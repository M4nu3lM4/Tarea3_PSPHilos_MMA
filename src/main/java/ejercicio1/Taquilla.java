package ejercicio1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Taquilla {
    private String nombre;
    private List<Cliente> cola;
    private Concierto concierto;


    public Taquilla(String nombre, List<Cliente> cola, Concierto concierto) {
        this.nombre = nombre;
        this.cola = cola;
        this.concierto = concierto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        Objects.requireNonNull(nombre, "El nombre de la taquilla no puede ser nulo.");

        if (nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no tiene un formato correcto");
        }
        this.nombre = nombre;
    }

    public List<Cliente> getCola() {
        return cola;
    }

    public void setCola(List<Cliente> cola) {
        Objects.requireNonNull(cola, "La cola no pued ser nula");
        this.cola = cola;
    }

    public Concierto getConcierto() {
        return concierto;
    }

    public void setConcierto(Concierto concierto) {
        Objects.requireNonNull(concierto, "El concierto no puede ser nulo");
        this.concierto = concierto;
    }

    public void atenderCola() {
        for (Cliente cliente : cola) {
            System.out.println(Thread.currentThread().getName() + " - "
                    + cliente.getNombreCliente() + " solicita " +
                    cliente.getNumEntradasSolicita() + "entradas");


            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.err.println("ERROR: el hilo se ha interrumpido.");
            }

            List<Entrada> venta = concierto.venderEntradas(cliente, nombre);

            if (venta.isEmpty()) {
                System.out.println("Localidades insuficientes para: " + cliente.getNombreCliente());

            }else {
                System.out.print("Entradas entregadas a "+cliente.getNombreCliente() + " :");
                for (Entrada entrada : venta){
                    System.out.print(entrada.getNumEntrada() + " ");
                }
                System.out.println();
            }


        }
    }
}
