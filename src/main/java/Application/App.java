package Application;

// importaciones necesarias
import Utils.Paths;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.AnchorPane;

// Clase principal que extiende de Application
public class App extends Application {
    //  Variables globales
    public static App app;
    private Stage stageWindow;

    // Metodo de inicio de la aplicacion
    @Override
    public void start(Stage stage){
        // Inicializa la aplicacion y la ventana centrada
        app = this;
        // Carga la vista inicial
        stageWindow = stage;
        // Establece la escena inicial
        setScene(Paths.GESTIONAR_POKEMON_VIEW);
        // Hace que no se pueda redimensionar la ventana
        stage.setResizable(false);
    }

    // Metodo para cambiar la escena de la aplicacion
    public void setScene(String path) {
        // Carga la vista desde el archivo FXML
        FXMLLoader loader = new FXMLLoader( getClass().getResource(path));
        // Carga la vista y establece la escena
        try {
            // Carga el archivo FXML y establece la escena
            AnchorPane pane = loader.load();
            // crea una nueva escena con el pane cargado
            Scene scene = new Scene(pane);
            // Establece la escena en la ventana
            stageWindow.setScene(scene);
            // Hace que no se pueda redimensionar la ventana
            stageWindow.setResizable(false);
            // Establece un titulo para la ventana
            stageWindow.setTitle("Vista de Pokémon");
//            stageWindow.getIcons().add(new Image(getClass().getResource("/icon/comando.png").toString()));
            // Muestra la ventana
            stageWindow.show();
        } catch (Exception e) {
            // Maneja la excepcion si no se puede cargar el archivo FXML
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Llama al metodo de inicio de la aplicacion
        launch();
    }
}
