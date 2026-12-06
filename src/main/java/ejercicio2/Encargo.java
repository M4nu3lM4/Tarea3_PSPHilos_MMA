package ejercicio2;

import java.util.Objects;

public class Encargo {

    private int id;

    private int numFotos;

    private int precioFotos;

    private int duracion;

    public Encargo(int id, int numFotos, int precioFotos, int duracion) {
        setId(id);
        setNumFotos(numFotos);
        setPrecioFotos(precioFotos);
        setDuracion(duracion);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        Objects.requireNonNull(id,"El identificador no puede ser nulo.");

        if (id <= 0){
            throw new IllegalArgumentException("El identificador no puede ser menor o igual a 0");
        }
        this.id = id;
    }

    public int getNumFotos() {
        return numFotos;
    }

    public void setNumFotos(int numFotos) {
        Objects.requireNonNull(numFotos,"El número de fotos no puede ser nulo.");

        if (numFotos <= 0){
            throw new IllegalArgumentException("El numero de fotos no puede ser menor o igual a 0");
        }
        this.numFotos = numFotos;
    }

    public int getPrecioFotos() {
        return precioFotos;
    }

    public void setPrecioFotos(int precioFotos) {
        Objects.requireNonNull(precioFotos,"El precio de las fotos no puede ser nulo");

        if (precioFotos <= 0){
            throw new IllegalArgumentException("El precio de las fotos no puede ser menor o igual a 0");
        }
        this.precioFotos = precioFotos;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        Objects.requireNonNull(duracion,"La duración del trabajo no puede ser nula.");

        if (duracion <= 0){
            throw new IllegalArgumentException("La duración del trabajo no puede ser menor o igual a 0");
        }
        this.duracion = duracion;
    }
}
