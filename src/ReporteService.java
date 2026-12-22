import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ReporteService {
    private final List<Reporte> reportes;

    public ReporteService() {
        this.reportes = new ArrayList<>();
    }

    public ReporteService(List<Reporte> reportes) {
        this.reportes = new ArrayList<>(reportes != null ? reportes : List.of());
    }

    public void agregarReporte(Reporte reporte) {
        if (reporte != null) {
            this.reportes.add(reporte);
        }
    }

    public List<Reporte> getReportes() {
        return new ArrayList<>(reportes);
    }

    /**
     * Filtra los reportes almacenados en el servicio por un rango de fechas.
     * Valida que la fecha final sea estrictamente mayor a la inicial.
     *
     * @param fechaInicio Fecha inicial del rango
     * @param fechaFin    Fecha final del rango
     * @return Lista de reportes en el rango [fechaInicio, fechaFin]
     * @throws IllegalArgumentException si alguna fecha es nula o si fechaFin no es mayor a fechaInicio
     */
    public List<Reporte> filtrarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        return filtrarPorRangoFechas(this.reportes, fechaInicio, fechaFin);
    }

    /**
     * Filtra una lista dada de reportes por un rango de fechas.
     * Valida que la fecha final sea estrictamente mayor a la inicial.
     *
     * @param listaReportes Lista de reportes a filtrar
     * @param fechaInicio   Fecha inicial del rango
     * @param fechaFin      Fecha final del rango
     * @return Lista de reportes en el rango [fechaInicio, fechaFin]
     * @throws IllegalArgumentException si alguna fecha es nula o si fechaFin no es mayor a fechaInicio
     */
    public static List<Reporte> filtrarPorRangoFechas(List<Reporte> listaReportes, LocalDate fechaInicio, LocalDate fechaFin) {
        if (fechaInicio == null || fechaFin == null) {
            throw new IllegalArgumentException("Las fechas de inicio y fin no pueden ser nulas.");
        }
        if (!fechaFin.isAfter(fechaInicio)) {
            throw new IllegalArgumentException("La fecha final debe ser mayor a la inicial.");
        }
        if (listaReportes == null) {
            return new ArrayList<>();
        }

        return listaReportes.stream()
                .filter(r -> r != null && r.getFecha() != null)
                .filter(r -> !r.getFecha().isBefore(fechaInicio) && !r.getFecha().isAfter(fechaFin))
                .collect(Collectors.toList());
    }
}
