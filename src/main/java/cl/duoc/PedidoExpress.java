package cl.duoc;

public class PedidoExpress extends Pedido{
    public PedidoExpress(int idPedido, String direccionEntrega, String tipoPedido) {
        super(idPedido, direccionEntrega, tipoPedido);
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("Compra Express: Debe asignarse al repartidor más cercano con disponibilidad inmediata.");
    }
public void asignarRepartidor(String nombre){

    System.out.println("El repartidor " + nombre + " es el mas cercano para dirigirse al servicio express");
}
}
