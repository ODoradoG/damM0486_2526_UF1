
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class Exercici_21_OriolDorado {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introdueix el nom del fitxer: ");
        String fitxer = sc.nextLine();

        File f = new File(fitxer);
        int comptador = 0;
        int b;

        try {
            FileInputStream fis = new FileInputStream(f);
            while ((b = fis.read()) != -1) {
                char c = (char) b;
                if (c == 'a' || c == 'A') {
                    comptador++;
                }
            }
            fis.close();
            System.out.println("El fitxer conté " + comptador + " lletres 'a'.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
