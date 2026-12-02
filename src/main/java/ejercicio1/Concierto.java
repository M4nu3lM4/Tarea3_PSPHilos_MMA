package ejercicio1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Concierto {
    private int aforoInicial;
    private int entradasVendidas;

    public Concierto(int aforoInicial, int entradasVendidas) {
        setAforoInicial(aforoInicial);
        setEntradasVendidas(entradasVendidas);
    }

    public int getAforoInicial() {
        return aforoInicial;
    }

    private void setAforoInicial(int aforoInicial) {
        Objects.requireNonNull(aforoInicial,"El aforo inicial no puede ser nulo");

        if (aforoInicial < 0){
            throw new IllegalArgumentException("El aforo inicial no puede ser menor que 0");
        }
        this.aforoInicial = aforoInicial;
    }

    public int getEntradasVendidas() {
        return entradasVendidas;
    }

    private void setEntradasVendidas(int entradasVendidas) {
        Objects.requireNonNull(entradasVendidas,"Las entradas vendidas no pueden ser nulas.");

        if (entradasVendidas < 0){
            throw new IllegalArgumentException("Las entradas vendidas no pueden ser menor que 0");
        }
    }

    private List<Entrada> venderEntradas(Cliente cliente, String taquilla){
        List<Entrada> localidad = new ArrayList<>();

        if (cliente.getNumEntradasSolicita() < entradasVendidas){
            localidad.add(1,new Entrada(1,"Raul","cinesa"));
        }
        return localidad;
    }
}
