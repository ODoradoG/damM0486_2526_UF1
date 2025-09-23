
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Exercici_22_OriolDorado {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fitxerCrear = "usertext.txt";
        File f = new File(fitxerCrear);

        String input;
        boolean inici = true;

        try {
            FileOutputStream fos = new FileOutputStream(f);
            do {
                System.out.print("Introdueix una cadena (quit per sortir): ");
                input = sc.nextLine();
                if (!input.equals("quit")) {
                    if (inici) {
                        fos.write(input.getBytes());
                        inici = false;
                    } else {
                        fos.write(("\n" + input).getBytes());
                    }
                }
            } while (!input.equals("quit"));
            fos.close();

            System.out.println();
            System.out.println("Contingut del fitxer:");

            FileInputStream fis = new FileInputStream(f);
            int b;
            while ((b = fis.read()) != -1) {
                System.out.print((char) b);
            }
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
