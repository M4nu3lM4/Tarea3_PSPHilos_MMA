package ejercicio1;

import java.util.Objects;

public class TaquillaRunnable implements Runnable {

    private Taquilla taquilla;

    public TaquillaRunnable(Taquilla taquilla) {
        setTaquilla(taquilla);
    }

    public Taquilla getTaquilla() {
        return taquilla;
    }

    public void setTaquilla(Taquilla taquilla) {
        Objects.requireNonNull(taquilla,"La taquilla no puede ser nula");
        this.taquilla = taquilla;
    }

    @Override
    public void run() {
        taquilla.atenderCola();
    }
}
