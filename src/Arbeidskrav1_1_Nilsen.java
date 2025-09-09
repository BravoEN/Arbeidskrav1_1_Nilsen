import java.util.Random;
import java.util.ArrayList;
import java.util.Scanner;

public class Arbeidskrav1_1_Nilsen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> liste = new ArrayList<>(8);
        Random tilfeldig = new Random();
        System.out.println("Legg inn 8 ord for diktet ditt: ");
        String ord;
        for (int i = 1; i < 9; i++) {
            System.out.println("ord " + i + ": ");
            ord = scanner.nextLine();
            liste.add(ord);
        }
        System.out.println(liste); // Kontroll print
        int tilfeldig1;
        for (int i = 0; i < 4; i++) {
            System.out.println();
            for (int j = 0; j < 4; j++) {
                tilfeldig1 = tilfeldig.nextInt(liste.size());
                System.out.print(liste.get(tilfeldig1) + " ");

            }
        }
    }
}