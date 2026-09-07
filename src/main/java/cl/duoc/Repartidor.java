package cl.duoc;


import java.util.List;
import java.util.Random;

public class Repartidor implements Runnable {

    private String nombre;
    private List<Pedido> pedidos;

    public Repartidor(String nombre, List<Pedido> pedidos) {
        this.nombre = nombre;
        this.pedidos = pedidos;
    }

    @Override
    public void run() {

        Random random = new Random();

        for (Pedido pedido : pedidos) {

            System.out.println("\n[" + nombre + "] Procesando pedido N° "
                    + pedido.getIdPedido());

            pedido.mostrarResumen();

            try {

                int tiempoEspera = random.nextInt(3000) + 1000;

                System.out.println("[" + nombre + "] Entregando pedido...");
                Thread.sleep(tiempoEspera);

                pedido.despachar();

                System.out.println("[" + nombre + "] Pedido entregado.");

            } catch (InterruptedException e) {

                System.out.println("Error en hilo de " + nombre);

            }
        }

        System.out.println("\n" + nombre + " finalizó todas sus entregas.");
    }
}