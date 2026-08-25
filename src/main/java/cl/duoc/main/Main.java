package cl.duoc.main;

import cl.duoc.Pedido;
import cl.duoc.PedidoComida;
import cl.duoc.PedidoEncomienda;
import cl.duoc.PedidoExpress;

public class Main {
    public static void main(String[] args) {
        Pedido[] misPedidos = {
                new PedidoEncomienda(154514, "La jardinera 14567", 5),
                new PedidoExpress(758144, "Guayacan 11894", 8),
                new PedidoComida(145684, "Rourke 27584", 10)
        };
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
        }


    }
}