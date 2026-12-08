package ejercicio2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

public class Principal {
    public static void main(String[] args) {

        AtomicInteger contador = new AtomicInteger(0);
        List<Encargo> encargos = new ArrayList<>();
        List<Future<Justificante>> futuros = new ArrayList<>();   // futuros.get(i) es el Future de encargos.get(i)
        List<Encargo> pendientes = new ArrayList<>();
        List<Integer> informados = new ArrayList<>();

        //Creo los ejecutadores
        ExecutorService pool = Executors.newFixedThreadPool(3);
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        //seis encargos (el 4 es erróneo a propósito: 0 fotos)
        encargos.add(new Encargo(1, 10, 15, 500));
        encargos.add(new Encargo(2, 20, 10, 500));
        encargos.add(new Encargo(3, 5, 25, 500));
        encargos.add(new Encargo(4, 0, 20, 500));
        encargos.add(new Encargo(5, 12, 20, 500));
        encargos.add(new Encargo(6, 8, 30, 500));

        //envio cada encargo al pool y guardar su Future en la misma posición
        for (Encargo encargo : encargos) {
            Future<Justificante> futuro = pool.submit(new TareaImpresion(encargo, contador));
            futuros.add(futuro);
        }

        //tarea periódica: se ejecuta cada 250 ms
        Runnable informe = () -> {
            System.out.println("[Informe] Impresiones terminadas correctamente: " + contador.get());

            for (int i = 0; i < encargos.size(); i++) {
                Encargo encargo = encargos.get(i);
                Future<Justificante> futuro = futuros.get(i);

                // Si ya lo hemos mostrado, lo saltamos
                if (informados.contains(encargo.getId())) {
                    continue;
                }

                try {
                    Justificante justificante = futuro.get(500, TimeUnit.MILLISECONDS);
                    System.out.println("  Encargo " + justificante.getIdEncargo()
                            + " - " + justificante.getImporteTotal() + " céntimos - "
                            + justificante.getNombreHilo());
                    informados.add(encargo.getId());
                    pendientes.remove(encargo);
                } catch (TimeoutException e) {
                    if (!pendientes.contains(encargo)) {
                        pendientes.add(encargo);
                    }
                } catch (ExecutionException e) {
                    System.out.println("  Encargo " + encargo.getId()
                            + " FALLÓ: " + e.getCause().getMessage());
                    informados.add(encargo.getId());
                    pendientes.remove(encargo);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("ERROR: la tarea periódica fue interrumpida.");
                }
            }
        };
        scheduler.scheduleAtFixedRate(informe, 0, 250, TimeUnit.MILLISECONDS);

        // 6. Espero a que terminen las impresiones y paro los ejecutores
        try {
            pool.shutdown();
            pool.awaitTermination(30, TimeUnit.SECONDS);
            scheduler.shutdown();
            scheduler.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("ERROR: el hilo principal fue interrumpido.");
        }

        // 7. Informe final: cada encargo aparece una sola vez
        System.out.println();
        System.out.println("===== INFORME FINAL =====");
        int totalCentimos = 0;
        for (int i = 0; i < encargos.size(); i++) {
            Encargo encargo = encargos.get(i);
            try {
                Justificante justificante = futuros.get(i).get();
                System.out.println("COMPLETADO - Encargo " + justificante.getIdEncargo()
                        + " - " + justificante.getImporteTotal() + " céntimos - "
                        + justificante.getNombreHilo());
                totalCentimos = totalCentimos + justificante.getImporteTotal();
            } catch (ExecutionException e) {
                System.out.println("FALLIDO    - Encargo " + encargo.getId()
                        + " - " + e.getCause().getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("ERROR: el hilo principal fue interrumpido.");
            }
        }
        System.out.println("Impresiones completadas: " + contador.get());
        System.out.println("Importe total: " + totalCentimos + " céntimos");
        System.out.println("Encargos pendientes: " + pendientes.size());
    }
}
