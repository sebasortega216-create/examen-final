import java.util.ArrayList;

public class GestorPedidos {
    private ArrayList<ItemMenu> pedidoActual;

    public GestorPedidos() {
        pedidoActual = new ArrayList();
    }

    public void agregarItem(ItemMenu item) {
        pedidoActual.add(item);
    }

    public void mostrarPedido() {
        System.out.println(" mostrar Pedido Actual");
        for (ItemMenu item : pedidoActual) {
            System.out.println(item.obtenerDetalles());
        }
    }
}

