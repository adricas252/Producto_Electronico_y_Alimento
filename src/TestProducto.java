import java.time.LocalDate;

public class TestProducto {
    public static void main(String[] args) {
        Electronico portatil = new Electronico("Portátil", 672.45, 2, 45);
        Alimento aceite = new Alimento("Aceite de oliva", 9.50, 5, LocalDate.of(2026, 12, 31));

        portatil.mostrarInformacion();
        System.out.println();
        aceite.mostrarInformacion();
        System.out.println();

        try {
            Electronico invalido = new Electronico("Tablet", -150.0, 1, 26);
            invalido.mostrarInformacion();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
