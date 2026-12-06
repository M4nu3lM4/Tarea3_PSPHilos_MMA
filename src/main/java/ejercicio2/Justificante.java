package ejercicio2;

import java.util.Objects;

public class Justificante {
    private int idEncargo;
    private int importeTotal;
    private String nombreHilo;


    public Justificante(int idEncargo, int importeTotal, String nombreHilo) {
        this.idEncargo = idEncargo;
        this.importeTotal = importeTotal;
        this.nombreHilo = nombreHilo;
    }

    public int getIdEncargo() {
        return idEncargo;
    }

    public void setIdEncargo(int idEncargo) {
        Objects.requireNonNull(idEncargo,"El id del encargo no puede ser nulo.");

        if (idEncargo <= 0){
            throw new IllegalArgumentException("El id del encargo no puede ser menor o igual a 0");
        }
    }

    public int getImporteTotal() {
        return importeTotal;
    }

    public void setImporteTotal(int importeTotal) {
        Objects.requireNonNull(importeTotal,"El importe total no puede ser nulo.");

        if (importeTotal <= 0){
            throw new IllegalArgumentException("El importe total no puede ser menor o igual a 0");
        }
    }

    public String getNombreHilo() {
        return nombreHilo;
    }

    public void setNombreHilo(String nombreHilo) {
        Objects.requireNonNull(nombreHilo,"El nombre del hilo no puede ser nulo.");

        if (nombreHilo.isBlank()){
            throw new IllegalArgumentException("El nombre del hilo tiene un formato incorrecto");
        }
    }
}
