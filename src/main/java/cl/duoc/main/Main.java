package cl.duoc.main;

import cl.duoc.*;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import cl.duoc.Repartidor;

public class Main {
    public static void main(String[] args) {
        Pedido[] misPedidos = {
                new PedidoEncomienda(154514, "La jardinera 14567", 5),
                new PedidoExpress(758144, "Guayacan 11894", 8),
                new PedidoComida(145684, "Rourke 27584", 10)
        };
        ControladorDeEnvios gestor = new ControladorDeEnvios();
        System.out.println("CONTROLADOR DE ENVIOS Y PROCESAMIENTO DE PEDIDOS");
        for (Pedido miPedido : misPedidos) {
            miPedido.asignarRepartidor();
            if (miPedido instanceof PedidoEncomienda) {
                miPedido.asignarRepartidor("Carlos");
            } else if (miPedido instanceof PedidoExpress) {
                miPedido.asignarRepartidor("Diego");
            } else if (miPedido instanceof PedidoComida) {
                miPedido.asignarRepartidor("Martin");
            }
            miPedido.mostrarResumen();

            System.out.println("--- Flujo de Operación: ");


            if (miPedido instanceof PedidoExpress) {
                gestor.procesarCancelacion(miPedido);
            } else {
                gestor.procesarDespacho(miPedido);
            }
            System.out.println("=========================================\n");
        }

        gestor.mostrarHistorial();


        List<Pedido> pedidosCarlos = Arrays.asList(
                new PedidoEncomienda(154514, "La Jardinera 14567", 5),
                new PedidoEncomienda(145684, "Rourke 27584", 10)
        );

        List<Pedido> pedidosDiego = Arrays.asList(
                new PedidoExpress(758144, "Guayacan 11894", 8),
                new PedidoExpress(785214, "Los Olmos 456", 3)
        );

        List<Pedido> pedidosMartin = Arrays.asList(
                new PedidoComida(456789, "Las Rosas 123", 4),
                new PedidoComida(456790, "Los Aromos 789", 6)
        );

        Repartidor r1 = new Repartidor("Carlos", pedidosCarlos);
        Repartidor r2 = new Repartidor("Diego", pedidosDiego);
        Repartidor r3 = new Repartidor("Martin", pedidosMartin);

        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.execute(r1);
        executor.execute(r2);
        executor.execute(r3);

        executor.shutdown();
    }
}





