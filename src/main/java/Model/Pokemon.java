package Model;

// Importaciones necesarias
import java.util.List;

// Clase Pokemon
    public class Pokemon {
        // Atributos
        private String nombre;
        private String tipo;
        private List<String> poderes;

        // Constructor con solo nombre (por compatibilidad)
        public Pokemon(String nombre) {
            this.nombre = nombre;
        }

        // Constructor completo (opcional, útil si quieres definir todo desde el inicio)
        public Pokemon(String nombre, String tipo, List<String> poderes) {
            this.nombre = nombre;
            this.tipo = tipo;
            this.poderes = poderes;
        }

        // Método para obtener la ruta de la imagen
        public String getRutaImagen() {
            // Asegúrate de que las imágenes estén en resources/img/ con estos nombres
            return "/img/" + nombre + ".png";
        }

        // Getters y setters
        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getTipo() {
            return tipo;
        }

        public void setTipo(String tipo) {
            this.tipo = tipo;
        }


        public List<String> getPoderes() {
            return poderes;
        }

        public void setPoderes(List<String> poderes) {
            this.poderes = poderes;
        }

        @Override
        public String toString() {
            return nombre;
        }
}
