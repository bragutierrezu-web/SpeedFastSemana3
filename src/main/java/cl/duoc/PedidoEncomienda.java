package cl.duoc;

public class PedidoEncomienda extends Pedido {

    public PedidoEncomienda(int idPedido, String direccionEntrega, int distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("Pedido de Encomienda: Requiere validación de peso y embalaje");

    }
    public void asignarRepartidor(String nombre){

        System.out.println("El repartidor " + nombre + " esta validando el peso y el embalaje de la encomienda");
    }
@Override
    public void mostrarResumen(){
        super.mostrarResumen();
    System.out.println("PEDIDO DE ENCOMIENDA");

}

    @Override
    public int calcularTiempoEntrega() {
return 20 + (int)(1.5* getDistanciaKm());
    }
}
