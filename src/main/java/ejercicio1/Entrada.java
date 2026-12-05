package ejercicio1;

import java.util.Objects;

public class Entrada {
    private int numEntrada;
    private String nombreComprador;
    private String nombreTaquilla;

    public Entrada(int numEntrada, String nombreComprador, String nombreTaquilla) {
        setNumEntrada(numEntrada);
        setNombreComprador(nombreComprador);
        setNombreTaquilla(nombreTaquilla);
    }

    public int getNumEntrada() {
        return numEntrada;
    }

    private void setNumEntrada(int numEntrada) {
        Objects.requireNonNull(numEntrada,"El número de la entrada no puede ser nula.");
        if (numEntrada <= 0){
            throw new IllegalArgumentException("El número de la entrada debe ser mayor que 0");
        }
        this.numEntrada = numEntrada;
    }

    public String getNombreTaquilla() {
        return nombreTaquilla;
    }

    private void setNombreTaquilla(String nombreTaquilla) {
        Objects.requireNonNull(nombreTaquilla,"El nombre de la taquilla no puede ser nulo.");
        if (nombreTaquilla.isEmpty() || nombreTaquilla.isBlank()){
            throw new IllegalArgumentException("El nombre de la taquilla tiene un formato incorrecto.");
        }
        this.nombreTaquilla = nombreTaquilla;
    }

    public String getNombreComprador() {
        return nombreComprador;
    }

    private void setNombreComprador(String nombreComprador) {
        Objects.requireNonNull(nombreComprador,"El nombre de la taquilla no puede ser nulo.");
        if (nombreComprador.isEmpty() || nombreComprador.isBlank()){
            throw new IllegalArgumentException("El nombre de la taquilla tiene un formato incorrecto.");
        }
        this.nombreComprador = nombreComprador;
    }
}
