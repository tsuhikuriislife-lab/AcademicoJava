import java.time.LocalDate;

public class Reporte {
    private String id;
    private String titulo;
    private LocalDate fecha;

    public Reporte(String id, String titulo, LocalDate fecha) {
        this.id = id;
        this.titulo = titulo;
        this.fecha = fecha;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Reporte{" +
                "id='" + id + '\'' +
                ", titulo='" + titulo + '\'' +
                ", fecha=" + fecha +
                '}';
    }
}
