package exercise2;

import exercise1.entities.Car;
import exercise2.exceptions.ValidationException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Inserisci i km percorsi:");
            double kmInput = Double.parseDouble(scanner.nextLine());

            System.out.println("Inserisci i litri consumati:");
            double litriInput = Double.parseDouble(scanner.nextLine());

            Car auto = new Car(kmInput, litriInput);

            System.out.println("Risultato: " + auto.calcolaKmALitro() + " km/l");

        } catch (NumberFormatException ex) {
            System.out.println("ERRORE: Inserimento non valido. Devi usare dei numeri.");
        } catch (ValidationException ex) {
            System.out.println(ex.getMessage());
        } catch (Exception ex) {
            System.out.println("Si è verificato un errore imprevisto.");
            ex.printStackTrace();
        } finally {
            System.out.println("Chiusura delle risorse in corso...");
            scanner.close();
        }
    }
}