public class Bebida extends ItemMenu {
    private int VolumenML;

    public Bebida(String id, String nombre, double precio, int VolumenML){
        super(id, nombre, precio);
        this.VolumenML=VolumenML;
    }

   @Override
    public String obtenerDetalles() {
        String detallesBase = super.obtenerDetalles();
        return detallesBase + ", Volumen: " + VolumenML + "ml";

    }



    public int getVolumenML() {
        return VolumenML;
    }

    public void setVolumenML(int volumenML) {
        VolumenML = volumenML;
    }

}



