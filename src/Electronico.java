public class Electronico  extends Producto {

    private final int garantia;

    public Electronico(String nombre, double precio, int cantidad, int garantia) {
        super(nombre, precio, cantidad);
        if (garantia < 0) {
            throw new IllegalArgumentException("La garantia no puede ser negativa");
        }
        this.garantia = garantia;
    }

    public int getGarantia() {
        return garantia;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Garantia: " + garantia);
    }
}
