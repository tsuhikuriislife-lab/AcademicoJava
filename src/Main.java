import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ReporteService servicio = new ReporteService();

        servicio.agregarReporte(new Reporte("1", "Reporte Enero", LocalDate.of(2025, 1, 15)));
        servicio.agregarReporte(new Reporte("2", "Reporte Febrero", LocalDate.of(2025, 2, 20)));
        servicio.agregarReporte(new Reporte("3", "Reporte Marzo", LocalDate.of(2025, 3, 10)));
        servicio.agregarReporte(new Reporte("4", "Reporte Abril", LocalDate.of(2025, 4, 5)));

        LocalDate inicio = LocalDate.of(2025, 1, 1);
        LocalDate fin = LocalDate.of(2025, 3, 15);

        System.out.println("Filtrando reportes entre " + inicio + " y " + fin + ":");
        List<Reporte> filtrados = servicio.filtrarPorRangoFechas(inicio, fin);
        for (Reporte r : filtrados) {
            System.out.println(" - " + r);
        }

        // Validación: fecha final menor o igual a fecha inicial
        try {
            System.out.println("\nIntentando filtrar con fecha final menor o igual a la inicial:");
            servicio.filtrarPorRangoFechas(LocalDate.of(2025, 5, 1), LocalDate.of(2025, 4, 1));
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación esperado: " + e.getMessage());
        }
    }
}
