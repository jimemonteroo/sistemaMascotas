import java.time.LocalDateTime;

public class RegistroUbicacion {

    private int id;
    private LocalDateTime fechaHora;
    private String ubicacion;

    public RegistroUbicacion(int id, String ubicacion) {
        this.id = id;
        this.ubicacion = ubicacion;
        this.fechaHora = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "ID Ubicacion: " + id +
                "\nFecha: " + fechaHora +
                "\nUbicacion: " + ubicacion;
    }
}
