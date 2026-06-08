package entities;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MainDue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        EsercizioDue es2 = new EsercizioDue();
        System.out.println("Calcolo processo");

        try {
            System.out.println("Inserisci il numero di km percorsi dalla tua auto");
            int km = scanner.nextInt();

            System.out.println("Inserisci il numero di litri di carburante consumati");
            int litri = scanner.nextInt();

            System.out.println("Il risultato ottenuto è :" + " " + es2.Calcolo(km, litri));

        } catch (InputMismatchException e) {
            System.out.println("Non puoi inserire valori diversi da numeri interi o decimali!");
        } catch (ArithmeticException e) {
            System.out.println("Non puoi dividere per 0!");
        }
    }
}