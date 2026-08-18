package cl.duoc.main;

import cl.duoc.PedidoComida;
import cl.duoc.PedidoEncomienda;
import cl.duoc.PedidoExpress;

public class Main {
    public static void main(String[] args){

        PedidoEncomienda miEncomienda = new PedidoEncomienda(154514, "La jardinera 14567", "Hamburguesa cuarto de libra");
        PedidoExpress miExpress = new PedidoExpress(758144, "Guayacan 11894", "Cafe expresso");
        PedidoComida miComida = new PedidoComida(145684, "Rourke 27584", "Comida casera");

        miEncomienda.asignarRepartidor();
        miEncomienda.asignarRepartidor("Carlos");

        miExpress.asignarRepartidor();
        miExpress.asignarRepartidor("Pedro");

        miComida.asignarRepartidor();
        miComida.asignarRepartidor("Bastian");
    }


}
