package Controllers;

// Importaciones necesarias
import Model.ConexionBD;
import Model.Entrenador;
import Utils.Paths;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;
import java.sql.*;

// Clase que controla la vista de gestión de entrenadores
public class CrudGestionarController {

    // Variables de la vista
    @FXML private TableView<Entrenador> tablaEntrenadores;
    @FXML private TableColumn<Entrenador, String> colNombre;
    @FXML private TableColumn<Entrenador, String> colCorreo;
    @FXML private TableColumn<Entrenador, String> colRegion;
    @FXML private TableColumn<Entrenador, String> colGenero;

    // Conexión a la base de datos y lista observable para los entrenadores
    private ConexionBD conexionBD = new ConexionBD();
    private ObservableList<Entrenador> listaEntrenadores = FXCollections.observableArrayList();

    // Método de inicialización
    @FXML
    public void initialize() {
        // Configurar las columnas de la tabla
        colNombre.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNombre()));
        colCorreo.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCorreo()));
        colRegion.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getRegion()));
        colGenero.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getGenero()));
    }

    // Método para consultar entrenadores desde la base de datos
    public void consultarEntrenadores(ActionEvent event) {
        // Limpiar la lista antes de cargar nuevos datos
        listaEntrenadores.clear();
        // Conectar a la base de datos y ejecutar la consulta
        try {
            // Variable de conexión
            Connection conn = conexionBD.getConnection();
            // Consulta SQL
            String sql = "SELECT * FROM entrenador";
            // Ejecutar la consulta
            Statement stmt = conn.createStatement();
            // Obtener los resultados
            ResultSet rs = stmt.executeQuery(sql);

            // Recorrer los resultados y agregarlos a la lista observable
            while (rs.next()) {
                Entrenador e = new Entrenador(
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getInt("edad"),
                        rs.getString("region"),
                        rs.getString("genero")
                );
                listaEntrenadores.add(e);
            }

            // Actualizar la tabla con los datos obtenidos
            tablaEntrenadores.setItems(listaEntrenadores);
            // Cerrar la conexión
            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Método para eliminar un entrenador seleccionado
    public void eliminarEntrenador(ActionEvent event) {
        // Obtener el entrenador seleccionado
        Entrenador seleccionado = tablaEntrenadores.getSelectionModel().getSelectedItem();
        // Validar que se haya seleccionado un entrenador
        if (seleccionado != null) {
            try {
                // Conectar a la base de datos
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/pokemon_db", "root", "root");

                // Primero eliminar pokémon asociados
                PreparedStatement deletePokemons = conn.prepareStatement(
                        "DELETE FROM pokemon WHERE entrenador_id = (SELECT id FROM entrenador WHERE correo = ?)"
                );
                // Aquí usamos el correo para identificar al entrenador
                deletePokemons.setString(1, seleccionado.getCorreo());
                // Borrar los pokémon
                deletePokemons.executeUpdate();

                // Luego eliminar entrenador
                PreparedStatement deleteEntrenador = conn.prepareStatement(
                        "DELETE FROM entrenador WHERE correo = ?"
                );
                // Borrar el entrenador
                deleteEntrenador.setString(1, seleccionado.getCorreo());
                // Ejecutar la eliminación
                deleteEntrenador.executeUpdate();

                // Cerrar la conexión
                conn.close();

                listaEntrenadores.remove(seleccionado); // actualizar la tabla
                // Mostrar alerta de confirmación
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Entrenador eliminado.");
                alert.show();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Método para volver a la vista principal
    public void volver(ActionEvent actionEvent) {
        try {
            // Cargar la vista principal
            FXMLLoader loader = new FXMLLoader(getClass().getResource(Utils.Paths.GESTIONAR_POKEMON_VIEW));
            // Cargar el archivo FXML
            Parent root = loader.load();
            // Crear una nueva escena y mostrarla
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // Establecer un título para la ventana
            stage.setTitle("Formulario Pokémon");
            // Mostrar la ventana
            stage.show();

            ((Stage)((Node)actionEvent.getSource()).getScene().getWindow()).close(); // Cierra la ventana actual
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
