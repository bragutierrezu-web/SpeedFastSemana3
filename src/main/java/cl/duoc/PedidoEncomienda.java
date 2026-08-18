package cl.duoc;

public class PedidoEncomienda extends Pedido {

    public PedidoEncomienda(int idPedido, String direccionEntrega, String tipoPedido) {
        super(idPedido, direccionEntrega, tipoPedido);
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("Pedido de Encomienda: Requiere validación de peso y embalaje");

    }
    public void asignarRepartidor(String nombre){

        System.out.println("El repartidor " + nombre + " esta validando el peso y el embalaje de la encomienda");
    }
}
