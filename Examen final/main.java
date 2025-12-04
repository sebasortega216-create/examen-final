
public class main {
    public static void main(String[] args) {

        GestorPedidos gestor = new GestorPedidos();

        
        PlatoComida plato1 = new PlatoComida(1, "Hamburguesa", 18.500, false);
        PlatoComida plato2 = new PlatoComida(2, "Ensalada César", 15.000, true);

        
        Bebida bebida1 = new Bebida("6", "Coca Cola", 6.000, 400);
        Bebida bebida2 = new Bebida("7", "Agua Mineral", 4.000, 350);

        
        gestor.agregarItem(plato1);
        gestor.agregarItem(plato2);
        gestor.agregarItem(bebida1);
        gestor.agregarItem(bebida2);

        
        System.out.println("\n=== PEDIDO FINAL ===");
        gestor.mostrarPedido();

        
    }

    
}



    




    
        

      

       
        
    
