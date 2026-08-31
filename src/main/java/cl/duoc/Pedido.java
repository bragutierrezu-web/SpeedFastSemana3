package cl.duoc;

import cl.duoc.interfaces.Cancelable;
import cl.duoc.interfaces.Despachable;
import cl.duoc.interfaces.Rastreable;

public abstract class Pedido implements Despachable, Cancelable, Rastreable {

    private int idPedido;
    private String direccionEntrega;
    private int distanciaKm;

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    public int getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(int distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public Pedido(int idPedido, String direccionEntrega, int distanciaKm) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.distanciaKm = distanciaKm;



    }
    public abstract void despachar();
    public abstract void cancelar();
    public abstract void verHistorial();
    public abstract void asignarRepartidor();
        public abstract int calcularTiempoEntrega();
        public void mostrarResumen(){
            System.out.println("DETALLE DEL PEDIDO!!");
            System.out.println(this.toString());
            System.out.println("tiempo estimado de entrega: " + this.calcularTiempoEntrega() + " minutos.");
        }


public void asignarRepartidor(String nombre){


}




    public String toString() {
        return "Pedido: ------ " +
                "Id del Pedido:" + idPedido +
                ".   Direccion de la Entrega: " + direccionEntrega +
                ".   Distancia hasta su hogar: " + distanciaKm + (".") ;
    }
}
