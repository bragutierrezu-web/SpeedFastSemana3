package cl.duoc;

public class PedidoComida extends Pedido {
    public PedidoComida(int idPedido, String direccionEntrega, int distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);

    }
    @Override
    public void asignarRepartidor(){
        System.out.println("Pedido de comida: Requiere repartidor con mochila termica. ");

    }
    public void asignarRepartidor(String nombre){

        System.out.println("El repartidor " + nombre + " llevara la comida en su mochila termica. ");
    }
    @Override
    public void mostrarResumen(){
      super.mostrarResumen();
        System.out.println("PEDIDO DE COMIDA");
    }

    @Override
    public int calcularTiempoEntrega() {

return 15 + (2* getDistanciaKm());
    }
}
