import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Files {
    private final String BASE_PATH = "C:\\archivos\\"; // Carpeta base para archivos

    // Leer archivo y devolver arreglo de Strings
    public String[] fileToStringArray(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(BASE_PATH + filename))) {
            return reader.lines().toArray(String[]::new);
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + filename);
            return new String[0]; // Devuelve arreglo vacío si falla
        }
    }

    // Guardar un arreglo de Strings en un archivo
    public void writeStringArrayToFile(String filename, String[] array) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BASE_PATH + filename))) {
            for (String s : array) {
                writer.write(s + "\n");
            }
            System.out.println("Archivo guardado: " + BASE_PATH + filename);
        } catch (IOException e) {
            System.out.println("Error al escribir archivo: " + filename);
        }
    }
}
