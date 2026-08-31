package cl.duoc;

public class PedidoExpress extends Pedido {
    public PedidoExpress(int idPedido, String direccionEntrega, int distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("Compra Express: Debe asignarse al repartidor más cercano con disponibilidad inmediata.");
    }

    public void asignarRepartidor(String nombre) {

        System.out.println("El repartidor " + nombre + " es el mas cercano para dirigirse al servicio express");
    }

    @Override
    public void mostrarResumen() {
        super.mostrarResumen();
        System.out.println("PEDIDO EXPRESS!!");
    }

    @Override
    public int calcularTiempoEntrega() {
        int tiempo = 10;
        if (getDistanciaKm() > 5) {
            tiempo += 5;
        }
        return tiempo;
    }

    @Override
    public void cancelar() {
        System.out.println(" Pedido Express #" + getIdPedido() + " cancelado correctamente.");
    }

    @Override
    public void despachar(){
        System.out.println("Despachando Pedido Express #" + getIdPedido() + " a Domicilio!");
    }

    @Override
    public void verHistorial() {
        System.out.println("Historial Express [" + getIdPedido() + "]: Cargado correctamente.");

    }
}
