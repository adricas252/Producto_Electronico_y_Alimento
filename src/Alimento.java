import java.time.LocalDate;

public class Alimento  extends Producto {

    private final LocalDate fechaCaducidad;

    public Alimento(String nombre, double precio, int cantidad, LocalDate fechaCaducidad) {
        super(nombre, precio, cantidad);
        if (fechaCaducidad == null) {
            throw new NullPointerException("La fecha de caducidad no puede ser nula");
        }
        this.fechaCaducidad = fechaCaducidad;
    }

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    @Override
    public void mostrarInformacion()
    {
        super.mostrarInformacion();
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
    }
}
