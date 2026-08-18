package cl.duoc;

public class PedidoComida extends Pedido {
    public PedidoComida(int idPedido, String direccionEntrega, String tipoPedido) {
        super(idPedido, direccionEntrega, tipoPedido);

    }
    @Override
    public void asignarRepartidor(){
        System.out.println("Pedido de comida requiere repartidor con mochila termica");

    }
    public void asignarRepartidor(String nombre){

        System.out.println("El repartidor " + nombre + " llevara la comida en su mochila termica");
    }
}
