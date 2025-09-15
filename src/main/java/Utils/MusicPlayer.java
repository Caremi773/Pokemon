package Utils;

// Importación de clases necesarias
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.net.URL;

public class MusicPlayer {
    private MediaPlayer mediaPlayer;

    // Constructor de la clase
    public MusicPlayer() {
        // Inicializar el reproductor de música
        try{
            // Usar la ruta del archivo de música
            String path = "file:/E:/CURSOS%20DE%20PROGRAMACION/Java/Pokemon/src/main/resources/audio/Atrapalos.mp3";

            // Crear el objeto Media usando la ruta completa
            Media media = new Media(path);
            mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); // Repetir indefinidamente
        } catch (Exception e) {
            // Manejo de excepciones en caso de error al cargar el archivo
            System.out.println("Error al cargar el archivo de música: " + e.getMessage());
        }
    }

    // Método para reproducir la música
    public void reproducir() {
        // Comprobar si el reproductor de música no es nulo
        if(mediaPlayer != null) {
            mediaPlayer.play();
        }
    }

    // Método para pausar la música
    public void detener() {
        // Comprobar si el reproductor de música no es nulo
        if(mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }
}
