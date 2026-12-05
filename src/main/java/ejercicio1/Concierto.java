package ejercicio1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Concierto {
    private int aforoInicial;
    private List<Entrada> entradasVendidas;

    public Concierto(int aforoInicial, int entradasVendidas) {
        setAforoInicial(aforoInicial);
        setEntradasVendidas(new ArrayList<>());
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

    public List<Entrada> getEntradasVendidas() {
        return entradasVendidas;
    }

    private void setEntradasVendidas(List<Entrada> entradasVendidas) {
        Objects.requireNonNull(entradasVendidas,"Las entradas vendidas no pueden ser nulas.");
        this.entradasVendidas = entradasVendidas;
    }

    public synchronized List<Entrada> venderEntradas(Cliente cliente, String taquilla){
        Objects.requireNonNull(cliente,"No se puede vender entradas a un cliente nulo");
        Objects.requireNonNull(taquilla,"No se pueden vender entradaas en una taquilla nula");

        List<Entrada> venta = new ArrayList<>();

        int quedan = aforoInicial - entradasVendidas.size();

        if (cliente.getNumEntradasSolicita() < quedan){
            for (int i = 0; i < cliente.getNumEntradasSolicita(); i++) {
                int numero = entradasVendidas.size() + 1;
                Entrada entrada = new Entrada(numero, cliente.getNombreCliente(),taquilla);
                entradasVendidas.add(entrada);
                venta.add(entrada);
            }
        }
        return venta;
    }
}
