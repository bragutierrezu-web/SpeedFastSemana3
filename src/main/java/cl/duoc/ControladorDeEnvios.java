package cl.duoc;
import cl.duoc.interfaces.*;
import java.util.ArrayList;

public class ControladorDeEnvios {
    private ArrayList<Pedido> historialEntregas;

    public ControladorDeEnvios() {
        this.historialEntregas = new ArrayList<>();
    }

    public void procesarDespacho(Pedido miPedido) {
        miPedido.despachar();
        historialEntregas.add(miPedido); // Se guarda automáticamente en el historial
    }

    public void procesarCancelacion(Pedido miPedido) {
        miPedido.cancelar();
    }

    public void mostrarHistorial() {
        System.out.println("---- VISUALIZACIÓN HISTORIAL DE ENTREGAS REALIZADAS ----");
        if (historialEntregas.isEmpty()) {
            System.out.println("No hay entregas registradas.");
            return;
        }
        for (Pedido p : historialEntregas) {
            p.verHistorial();
            System.out.println("ID Pedido: " + p.getIdPedido() + " | Destino: " + p.getDireccionEntrega());
            System.out.println("--------------------------------------------------");
        }
    }
}

