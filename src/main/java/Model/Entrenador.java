package Model;

// Clase Entrenador
public class Entrenador {
    // Variables de instancia
    private String nombre;
    private String correo;
    private String telefono;
    private int edad;
    private String region;
    private String genero;

    // Constructor de la clase Entrenador
    public Entrenador(String nombre, String correo, String telefono, int edad, String region, String genero) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.edad = edad;
        this.region = region;
        this.genero = genero;
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
    public int getEdad() { return edad; }
    public String getRegion() { return region; }
    public String getGenero() { return genero; }

    // Metodo que devuelve los datos del entrenador
    @Override
    public String toString() {
        return "Entrenador{" +
                "nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono='" + telefono + '\'' +
                ", edad=" + edad +
                ", region='" + region + '\'' +
                ", genero='" + genero + '\'' +
                '}';
    }
}
