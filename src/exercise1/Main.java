package exercise1;

import exercise1.entities.NumberArray;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NumberArray mioArray = new NumberArray();

        System.out.println("--- ESERCIZIO 1: GESTIONE ARRAY ---");

        while (true) {
            try {
                System.out.println(mioArray.toString());

                System.out.println("Inserisci un numero (0 per uscire):");
                int valore = Integer.parseInt(scanner.nextLine());

                if (valore == 0) break;

                System.out.println("In quale posizione vuoi inserirlo? (0-4):");
                int posizione = Integer.parseInt(scanner.nextLine());

                mioArray.sostituisciValore(posizione, valore);

            } catch (NumberFormatException ex) {
                System.out.println("ERRORE: Inserimento non valido! Inserisci numeri interi.");
            } catch (ArrayIndexOutOfBoundsException ex) {
                System.out.println("ERRORE: Posizione non valida! L'indice deve essere tra 0 e 4.");
            } catch (Exception ex) {
                System.out.println("Errore imprevisto.");
                ex.printStackTrace();
            } finally {
                System.out.println("-------------------------------------------------");
            }
        }

        System.out.println("Programma terminato.");
        scanner.close();
    }
}