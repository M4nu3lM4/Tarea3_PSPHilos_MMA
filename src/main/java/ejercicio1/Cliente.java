package ejercicio1;

import java.util.Objects;

public class Cliente {
    private String nombreCliente;
    private int numEntradasSolicita;

    public Cliente(String nombreCliente, int numEntradasSolicita) {
        setNombreCliente(nombreCliente);
        setNumEntradasSolicita(numEntradasSolicita);
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    private void setNombreCliente(String nombreCliente) {
        Objects.requireNonNull(nombreCliente,"El nombre del cliente no puede ser nulo.");
        if (nombreCliente.isBlank()){
            throw new IllegalArgumentException("El formato del nombre no es correcto.");
        }
        this.nombreCliente = nombreCliente;
    }

    public int getNumEntradasSolicita() {
        return numEntradasSolicita;
    }

    private void setNumEntradasSolicita(int numEntradasSolicita) {
        Objects.requireNonNull(numEntradasSolicita,"El número de entradas no puede ser nulo.");
        if (numEntradasSolicita <= 0){
            throw new IllegalArgumentException("El número de entradas solicitadas no puede ser menor que 0.");
        }
        this.numEntradasSolicita = numEntradasSolicita;
    }
}
