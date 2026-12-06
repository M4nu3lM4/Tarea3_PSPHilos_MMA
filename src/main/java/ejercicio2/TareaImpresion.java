package ejercicio2;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public class TareaImpresion implements Callable<Justificante> {
    private Encargo encargo;
    private AtomicInteger contador;

    public TareaImpresion(Encargo encargo, AtomicInteger contador) {
        Objects.requireNonNull(encargo,"El encargo no puede ser nulo.");
        Objects.requireNonNull(contador,"El contador no puede ser nulo.");
        this.encargo = encargo;
        this.contador = contador;
    }

    @Override
    public Justificante call() throws Exception {

        //Primero valido el encargo
        if (encargo.getNumFotos() <= 0){
            throw new IllegalArgumentException("El encargo: "+encargo.getId()+ " no tiene fotos");
        }

        if (encargo.getPrecioFotos() <= 0){
            throw new IllegalArgumentException("El encargo: "+ encargo.getId() + " tiene un precio no válido");
        }

        //Segundo simulo la impresion
        Thread.sleep(500);

        //Tercero calculo el importe
        int importe = encargo.getNumFotos() * encargo.getPrecioFotos();

        //Cuarto incremento el contador
        contador.incrementAndGet();

        //Quinto devuelvo el justificante
        return new Justificante(encargo.getId(), importe,Thread.currentThread().getName());
    }
}
