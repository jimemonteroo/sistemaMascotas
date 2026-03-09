import java.util.ArrayList;

public class Mascota {

    private int id;
    private String nombre;
    private String especie;
    private String estado;
    private Dispositivo dispositivo;

    public Mascota(int id, String nombre, String especie, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.estado = estado;
        this.dispositivo = null;
    }

    public int getId() {
        return id;
    }

    public Dispositivo getDispositivo() {
        return dispositivo;
    }

    public void setDispositivo(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }

    @Override
    public String toString() {
        return "Mascota ID: " + id +
                "\nNombre: " + nombre +
                "\nEspecie: " + especie +
                "\nEstado: " + estado;
    }
}
