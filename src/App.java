import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Introduce el nombre del fichero: ");
            String nomFichero = sc.nextLine();

            try {
                BufferedWriter bw = new BufferedWriter(new FileWriter(nomFichero));
                String linea = "";
                for (int i = 1; i <= 500; i++) {
                    if (esPrimo(i)) {
                        bw.write(String.valueOf(i) + "\n");

                    }
                }
                bw.close();

                BufferedReader br = new BufferedReader(new FileReader(nomFichero));
                while ((linea = br.readLine()) != null) {
                    System.out.println(linea + " ");
                }

                br.close();
            } catch (Exception e) {
                System.out.println("Error al escribir");
            }
        }
    }

    public static boolean esPrimo(int x) {
        for (int i = 2; i <= 500; i++) {
            if (x % 2 == 0) {
                return false;
            }
        }
        return true;
    }
}
