package Model;

// Importación de clases necesarias
import io.github.cdimascio.dotenv.Dotenv;

import java.sql.*;
import java.util.List;

// Creación de la clase ConexionBD
public class ConexionBD {
    // Cargar variables del archivo .env
    static Dotenv dotenv = Dotenv.load();
    private static final String URL = dotenv.get("URL"); // Url de BD
    private static final String USER = dotenv.get("USER"); // User
    private static final String PASSWORD = dotenv.get("PASSWORD"); // Password

    private Connection conn;

    // Constructor de la clase
    public ConexionBD() {
        // Cargar el driver de MySQL
        try {
            // Establecer la conexión a la base de datos
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return conn;
    }

    // Metodo para insertar un nuevo entrenador en la base de datos y validarlo
    public boolean existeEntrenador(String correo){
        // Verifica si el correo ya existe en la base de datos
        String query = "SELECT * FROM entrenador WHERE correo = ?";
        // Prepara la consulta SQL
        try(PreparedStatement stmt = conn.prepareStatement(query)){
            // Prepara la consulta SQL
            stmt.setString(1, correo);
            // Ejecuta la consulta
            ResultSet rs = stmt.executeQuery();
            return rs.next(); // Si hay resultados, el entrenador existe
        } catch (SQLException e) {
            // Manejo de excepciones
            e.printStackTrace();
            return false;
        }
    }

    // Método para registrar un nuevo entrenador y sus Pokémon
    public void registrarEntrenador(Entrenador entrenador, List<Pokemon> pokemons){
        // Insertar entrenador y Pokémon en la base de datos
        String insertEntrenador = "INSERT INTO entrenador (nombre, correo, telefono, edad, region, genero) VALUES (?, ?, ?, ?, ?, ?)";
        String insertPokemon = "INSERT INTO pokemon (nombre, tipo, entrenador_id) VALUES (?, ?, ?)";

        // Prepara las sentencias SQL
        try(PreparedStatement stmtEntrenador = conn.prepareStatement(insertEntrenador, Statement.RETURN_GENERATED_KEYS); // Obtén las claves generadas
            PreparedStatement stmtPokemon = conn.prepareStatement(insertPokemon)) {
            // Inserta el entrenador en la base de datos
            stmtEntrenador.setString(1, entrenador.getNombre());
            stmtEntrenador.setString(2, entrenador.getCorreo());
            stmtEntrenador.setString(3, entrenador.getTelefono());
            stmtEntrenador.setInt(4, entrenador.getEdad());
            stmtEntrenador.setString(5, entrenador.getRegion());
            stmtEntrenador.setString(6, entrenador.getGenero());

            // Ejecuta la actualización para insertar el entrenador
            stmtEntrenador.executeUpdate();  // Cambié executeQuery por executeUpdate()

            // Recuperar el ID del entrenador insertado
            ResultSet rs = stmtEntrenador.getGeneratedKeys();  // Aquí obtienes el ID generado

            // Verifica si se generó una clave
            if(rs.next()){
                // Obtiene el ID del entrenador insertado
                int entrenadorId = rs.getInt(1);

                // Inserta cada Pokémon asociado al entrenador
                for(Pokemon p : pokemons){
                    // Prepara la inserción del Pokémon
                    stmtPokemon.setString(1, p.getNombre());
                    stmtPokemon.setString(2, p.getTipo() == null ? "Desconocido" : p.getTipo());
                    stmtPokemon.setInt(3, entrenadorId);
                    stmtPokemon.executeUpdate(); // Ejecuta la inserción del Pokémon
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
