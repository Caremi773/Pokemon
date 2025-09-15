package Controllers;

// importaciones necesarias
import Model.Entrenador;
import Model.Pokemon;
import Utils.Paths;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// clase de controlador para la vista de CRUD
public class CrudVistaController {

    // elementos de la interfaz gráfica
    @FXML
    private ImageView imgPokemon1;

    @FXML
    private ImageView imgPokemon2;

    @FXML
    private ImageView imgPokemon3;

    @FXML
    private ImageView imgPokemon4;

    @FXML
    private TextArea txtaEntrenador;

    @FXML
    private TextArea txtaPokemon1;

    @FXML
    private TextArea txtaPokemon2;

    @FXML
    private TextArea txtaPokemon3;

    @FXML
    private TextArea txtaPokemon4;

    // mapa para almacenar los poderes de los pokemones
    private final Map<String, String[]> poderesPokemon = new HashMap<>();

    // arreglos para manejar las imágenes y los textos de los pokemones
    private ImageView[] imageViews;
    private TextArea[] textAreas;

    // inicialización de los elementos de la interfaz gráfica
    @FXML
    private void initialize() {
        imageViews = new ImageView[]{imgPokemon1, imgPokemon2, imgPokemon3, imgPokemon4};
        textAreas = new TextArea[]{txtaPokemon1, txtaPokemon2, txtaPokemon3, txtaPokemon4};
    }

    // constructor de la clase
    public CrudVistaController() {
        // inicialización de los poderes de los pokemones
        poderesPokemon.put("Bulbasur", new String[]{"Planta", "Absorber", "Corte", "Latigazo"});
        poderesPokemon.put("Charmander", new String[]{"Fuego", "Llamarada", "Arañazo", "Ascuas"});
        poderesPokemon.put("Darkrai", new String[]{"Siniestro", "Pesadilla", "Hipnosis", "Pulso Umbrío"});
        poderesPokemon.put("Dialga", new String[]{"Acero/Dragón", "Rayo", "Fuerza", "Distorsión"});
        poderesPokemon.put("Dratini", new String[]{"Dragón", "Placaje", "Enrosque", "Dragonaura"});
        poderesPokemon.put("Mew", new String[]{"Psíquico", "Transformación", "Psíquico", "Amnesia"});
        poderesPokemon.put("Pikachu", new String[]{"Eléctrico", "Impactrueno", "Rayo", "Agilidad"});
        poderesPokemon.put("Riolu", new String[]{"Lucha", "Puño incremento", "Golpe rápido", "Doble equipo"});
        poderesPokemon.put("Snorlax", new String[]{"Normal", "Descanso", "Golpe cuerpo", "Placaje"});
    }

    // método para mostrar los datos del entrenador y los pokemones
    public void mostrarDatos(Entrenador entrenador, List<Pokemon> pokemones) {
        // Datos del entrenador
        txtaEntrenador.setText(
                "Nombre: " + entrenador.getNombre() + "\n" +
                        "Correo: " + entrenador.getCorreo() + "\n" +
                        "Teléfono: " + entrenador.getTelefono() + "\n" +
                        "Edad: " + entrenador.getEdad() + "\n" +
                        "Región: " + entrenador.getRegion() + "\n" +
                        "Género: " + entrenador.getGenero()
        );

        // Bucle para mostrar los datos de los pokemones
        for (int i = 0; i < pokemones.size() && i < 4; i++) {
            // Obtener el pokemon de la lista
            Pokemon p = pokemones.get(i);

            // Obtener tipo y poderes desde el mapa
            String[] info = poderesPokemon.get(p.getNombre());
            if (info != null) {
                // Asignar valores al pokemon
                p.setTipo(info[0]);
                // Asignar poderes al pokemon
                p.setPoderes(List.of(info[1], info[2], info[3]));
            }

            // Mostrar información del pokemon
            textAreas[i].setText(infoPokemon(p));

            // Cargar imagen desde recursos
            InputStream is = getClass().getResourceAsStream(p.getRutaImagen());
            if (is != null) {
                // Asignar imagen al ImageView
                imageViews[i].setImage(new Image(is));
            } else {
                System.out.println("No se encontró la imagen: " + p.getRutaImagen());
            }
        }
    }

    // método para mostrar la información del pokemon
    private String infoPokemon(Pokemon p) {
        return "Nombre: " + p.getNombre() + "\n"
                + "Tipo: " + p.getTipo() + "\n"
                + "Poderes: " + p.getPoderes();
    }

    // método para manejar el evento de volver a la vista principal
    public void VolverPrincipal(ActionEvent actionEvent) {
        // Cargar la vista principal
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(Paths.GESTIONAR_POKEMON_VIEW));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Formulario de Entrenador y Pokemones");
            stage.setResizable(false);
            stage.show();

            // Cierra la ventana actual
            ((Stage) ((Node) actionEvent.getSource()).getScene().getWindow()).close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // método para manejar el evento de visualizar los datos guardados
    public void visualizarDatos(ActionEvent actionEvent){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(Paths.GESTIONAR_DATOS_VIEW));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Gestionar Datos Guardados");
            stage.show();

            ((Stage)((Node)actionEvent.getSource()).getScene().getWindow()).close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
