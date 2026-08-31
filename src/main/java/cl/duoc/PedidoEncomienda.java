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

    @Override
    public void cancelar() {
        System.out.println("Encomienda #" + getIdPedido() + " cancelada correctamente.");
    }

    @Override
    public void despachar() {
        System.out.println("Despachando Encomienda #" + getIdPedido() + " en camión de reparto.");
    }

    @Override
    public void verHistorial() {
        System.out.println("Historial Encomienda [" + getIdPedido() + "]: Cargado correctamente.");
    }
}
