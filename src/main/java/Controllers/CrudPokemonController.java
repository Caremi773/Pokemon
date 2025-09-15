package Controllers;

// Importaciones necesarias
import Model.ConexionBD;
import Model.Entrenador;
import Model.Pokemon;
import Utils.MusicPlayer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Clase que controla la vista de CRUD de Pokémon
public class CrudPokemonController {
    // Variables de la vista

    @FXML
    private Button btnGuardar;

    @FXML
    private ComboBox<Integer> cbCantidad;

    @FXML
    private ComboBox<Integer> cbEdad;

    @FXML
    private ComboBox<String> cbRegion;

    @FXML
    private CheckBox ckBulbasur;

    @FXML
    private CheckBox ckCharmander;

    @FXML
    private CheckBox ckDarkrai;

    @FXML
    private CheckBox ckDialga;

    @FXML
    private CheckBox ckDratini;

    @FXML
    private CheckBox ckMew;

    @FXML
    private CheckBox ckPikachu;

    @FXML
    private CheckBox ckRiolu;

    @FXML
    private CheckBox ckSnorlax;

    @FXML
    private ToggleGroup pika;

    @FXML
    private RadioButton rbFemenino;

    @FXML
    private RadioButton rbMasculino;

    @FXML
    private TextField txtCorreo;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtTelefono;

    MusicPlayer musicPlayer;

    // Método para limpiar el formulario
    @FXML
    void limpiarPokemons(ActionEvent event) {
        limpiarFormulario();
    }

    // Método para guardar los datos del formulario
    @FXML
    void guardarPokemons(ActionEvent event) {
        // Obtener datos del formulario
        String nombre = txtNombre.getText();
        String correo = txtCorreo.getText();
        String telefono = txtTelefono.getText();
        Integer edad = cbEdad.getValue();
        String region = cbRegion.getValue();
        Integer cantidad = cbCantidad.getValue();
        String genero = rbMasculino.isSelected() ? "Masculino" : rbFemenino.isSelected() ? "Femenino" : "No definido";

        // Validar campos
        if (nombre.isEmpty() || correo.isEmpty() || telefono.isEmpty() ||
                edad == null || region == null || cantidad == null ||
                genero.equals("No definido")) {
            System.out.println("Por favor completa todos los campos antes de guardar.");
            return;
        }

        // Validación del correo
        if (!correo.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$")) {
            System.out.println("Correo electrónico no es válido. Asegúrate de que tenga una terminación correcta.");
            return;
        }

        // Validación del teléfono (exactamente 10 dígitos numéricos)
        if (!telefono.matches("\\d{10}")) {
            System.out.println("El número de teléfono debe tener exactamente 10 dígitos.");
            return;
        }

        // Objeto Entrenador para almacenar los datos
        Entrenador entrenador = new Entrenador(nombre, correo, telefono, edad, region, genero);

        // Obtener Pokémon seleccionados
        List<CheckBox> checkBoxes = List.of(ckMew, ckRiolu, ckPikachu, ckCharmander, ckBulbasur, ckDratini, ckDarkrai, ckDialga, ckSnorlax);
        List<Pokemon> pokemones = new ArrayList<>();

        // Filtrar Pokémon seleccionados
        for (CheckBox cb : checkBoxes) {
            if (cb.isSelected()) {
                String nombrePokemon = cb.getText();
                String tipo = obtenerTipo(nombrePokemon);
                pokemones.add(new Pokemon(nombrePokemon, tipo, new ArrayList<>()));
            }
        }

        // Validar Pokémon seleccionados
        if (pokemones.isEmpty()) {
            System.out.println("Debes seleccionar al menos un Pokémon.");
            return;
        }

        // Validar cantidad de Pokémon seleccionados
        if (pokemones.size() > cantidad) {
            System.out.println("Has seleccionado más Pokémon de los permitidos (" + cantidad + ").");
            return;
        }

        // Validar que el correo no exista en la base de datos
        ConexionBD conexionBD = new ConexionBD();
        if (conexionBD.existeEntrenador(entrenador.getCorreo())) {
            // Si el correo ya existe, mostrar alerta
            mostrarAlerta("Ya existe un entrenador registrado con ese correo. Modifica los datos.");
            return;
        } else {
            // Si el correo no existe, registrar el nuevo entrenador
            conexionBD.registrarEntrenador(entrenador, pokemones);
        }

        // cargar la vista de resultados
        try {
            // Cargar la vista de resultados
            FXMLLoader loader = new FXMLLoader(getClass().getResource(Utils.Paths.GESTIONAR_VIEW_RESULTADOS));
            // Cargar el archivo FXML
            Parent root = loader.load();

            // Obtener el controlador de la vista
            CrudVistaController controller = loader.getController();
            // Mostrar los datos del entrenador y Pokémon
            controller.mostrarDatos(entrenador, pokemones);

            // Crear una nueva escena y mostrarla
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // Establecer un titulo para la ventana
            stage.setTitle("Vista de Datos del Entrenador");
            // Impedir la redimensión de la ventana
            stage.setResizable(false);
            // Mostrar la ventana
            stage.show();

            ((Stage) btnGuardar.getScene().getWindow()).close(); // Cierra la ventana actual si lo deseas

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Método para inicializar algunos valores
    @FXML
    public void initialize() {
        // Inicializar ComboBoxes
        cbEdad.getItems().addAll(10, 12, 15, 18, 21, 25, 30);
        cbRegion.getItems().addAll("Kanto", "Johto", "Hoenn", "Sinnoh", "Unova", "Kalos", "Alola", "Galar");
        cbCantidad.getItems().addAll(1, 2, 3, 4);

        // Metodos para reproducir musica
        try {
            musicPlayer = new MusicPlayer();
            musicPlayer.reproducir();
        } catch (Exception e) {
            System.out.println("Error en el reproductor: " + e.getMessage());
        }

        // Limitar checkboxes a 4 seleccionados
        agregarLimiteCheckBox();
    }

    // Método para agregar limite a los checkboxes
    private void agregarLimiteCheckBox() {
        // Le pasamos al array los pokemones
        CheckBox[] checkboxes = {
                ckMew, ckRiolu, ckPikachu, ckCharmander,
                ckBulbasur, ckDratini, ckDarkrai, ckDialga, ckSnorlax
        };

        // Agregamos el evento de acción a cada checkbox
        for (CheckBox cb : checkboxes) {
            cb.setOnAction(e -> actualizarEstadoCheckBoxes());
        }
    }

    // Método para actualizar el estado de los checkboxes
    private void actualizarEstadoCheckBoxes() {
        // Array de checkboxes
        CheckBox[] checkboxes = {
                ckMew, ckRiolu, ckPikachu, ckCharmander,
                ckBulbasur, ckDratini, ckDarkrai, ckDialga, ckSnorlax
        };

        // Obtener la cantidad permitida seleccionada
        Integer cantidadPermitida = cbCantidad.getValue();

        // Si no hay cantidad permitida seleccionada, habilitar todos los checkboxes
        if (cantidadPermitida == null) {
            // Si no se ha seleccionado cantidad, no hacer nada
            for (CheckBox cb : checkboxes) {
                cb.setDisable(false);
            }
            return;
        }

        // Contar cuántos checkboxes están seleccionados
        long seleccionados = java.util.Arrays.stream(checkboxes)
                .filter(CheckBox::isSelected)
                .count();

        // Deshabilitar los checkboxes si se ha alcanzado el límite
        for (CheckBox cb : checkboxes) {
            cb.setDisable(!cb.isSelected() && seleccionados >= cantidadPermitida);
        }
    }

    // Método para limpiar el formulario
    private void limpiarFormulario() {
        // Limpia los campos de texto
        txtNombre.clear();
        txtCorreo.clear();
        txtTelefono.clear();

        cbEdad.getSelectionModel().clearSelection();
        cbCantidad.getSelectionModel().clearSelection();
        cbRegion.getSelectionModel().clearSelection();

        pika.selectToggle(null); // Limpia selección de RadioButtons

        // Desmarca y habilita todos los CheckBox
        CheckBox[] checkboxes = {
                ckMew, ckRiolu, ckPikachu, ckCharmander,
                ckBulbasur, ckDratini, ckDarkrai, ckDialga, ckSnorlax
        };
        // Recorremos el array de checkboxes y los desmarcamos
        for (CheckBox c : checkboxes) {
            c.setSelected(false);
            c.setDisable(false);
        }
    }

    // Método para mostrar una alerta
    private void mostrarAlerta(String mensaje) {
        // Crea una alerta de tipo WARNING
        Alert alert = new Alert(Alert.AlertType.WARNING);
        // Establece el título y el contenido de la alerta
        alert.setTitle("Alerta");
        // Establece el icono de la alerta
        alert.setHeaderText(null);
        // Establece el mensaje de la alerta
        alert.setContentText(mensaje);
        // La alerta se mostrará como un diálogo modal
        alert.showAndWait();
    }

    // Método para obtener el tipo de Pokemon
    private String obtenerTipo(String nombre) {
        // Devuelve el tipo del Pokémon según su nombre
        return switch (nombre.toLowerCase()) {
            case "mew" -> "Psíquico";
            case "riolu" -> "Lucha";
            case "pikachu" -> "Eléctrico";
            case "charmander" -> "Fuego";
            case "bulbasur" -> "Planta/Veneno";
            case "dratini" -> "Dragón";
            case "darkrai" -> "Siniestro";
            case "dialga" -> "Acero/Dragón";
            case "snorlax" -> "Normal";
            default -> "Desconocido";
        };
    }
}
