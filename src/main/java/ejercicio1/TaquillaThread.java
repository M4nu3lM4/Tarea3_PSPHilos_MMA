package ejercicio1;

import java.util.Objects;

public class TaquillaThread extends Thread{
    private Taquilla taquilla;

    public TaquillaThread(Taquilla taquilla){
        setTaquilla(taquilla);
    }

    public Taquilla getTaquilla() {
        return taquilla;
    }

    public void setTaquilla(Taquilla taquilla) {
        Objects.requireNonNull(taquilla,"La taquilla no puede ser nula.");
        this.taquilla = taquilla;
    }

    @Override
    public void run() {
        taquilla.atenderCola();
    }
}
