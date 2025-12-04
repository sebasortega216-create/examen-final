public class PlatoComida extends ItemMenu {
    private boolean esVegetariano;

    public PlatoComida(int id, String nombre, double precio, boolean esVegetariano) {
        super(nombre, nombre, precio);
        this.esVegetariano = esVegetariano;
    }

    @Override
    public String obtenerDetalles() {
    String detallesBase = super.obtenerDetalles();

    if (esVegetariano) {
        return detallesBase + ", Vegetariano: Sí";

    } else {

        return detallesBase + ", Vegetariano: No";
    }

  }

    

    public boolean getEsVegetariano() {
        return esVegetariano;
    }

    public void setEsVegetariano(boolean esVegetariano) {
        this.esVegetariano = esVegetariano;
    }
}



    

    
    
    

