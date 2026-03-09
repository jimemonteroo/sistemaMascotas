import java.util.ArrayList;

public class Dispositivo {

    private String codigo;
    private String estado;
    private Mascota mascota;
    private ArrayList<RegistroUbicacion> ubicaciones;

    public Dispositivo(String codigo, String estado, Mascota mascota) {
        this.codigo = codigo;
        this.estado = estado;
        this.mascota = mascota;
        this.ubicaciones = new ArrayList<>();
    }

    public void agregarUbicacion(RegistroUbicacion ubicacion) {
        ubicaciones.add(ubicacion);
    }

    public ArrayList<RegistroUbicacion> getUbicaciones() {
        return ubicaciones;
    }

    @Override
    public String toString() {
        return "Codigo: " + codigo +
                "\nEstado: " + estado;
    }
}
