import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class BubbleSort {

    public static void ordenar(int[] arreglo) {
        int n = arreglo.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }
    }

    public static void mostrar(int[] arreglo) {
        for (int num : arreglo) {
            System.out.println(num);
        }
    }

    public static int[] aInt(String[] arreglo) {
        int[] resultado = new int[arreglo.length];
        for (int i = 0; i < arreglo.length; i++) {
            resultado[i] = Integer.parseInt(arreglo[i]);
        }
        return resultado;
    }

    public static String[] aString(int[] arreglo) {
        String[] resultado = new String[arreglo.length];
        for (int i = 0; i < arreglo.length; i++) {
            resultado[i] = String.valueOf(arreglo[i]);
        }
        return resultado;
    }

    public static void main(String[] args) throws IOException {
        Files files = new Files();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Entrada: ");
        String entrada = br.readLine();
        int[] nums = aInt(files.fileToStringArray(entrada));

        System.out.println("Original:");
        mostrar(nums);

        ordenar(nums);

        System.out.println("Ordenado:");
        mostrar(nums);

        System.out.print("Salida: ");
        files.writeStringArrayToFile(br.readLine(), aString(nums));
        
        br.close();
    }
}