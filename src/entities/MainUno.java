package entities;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MainUno {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        EsercizioUno e = new EsercizioUno();
        System.out.println("Array statico generato casualmente");
        e.Stampo();

        // avvio while affinchè l'utente scriva numero finchè digita 0

        while (true)
        { try{
            System.out.println("Inserisci un numero, premi 0 per uscire.");
            int num = input.nextInt();

            if (num == 0) {
                System.out.println("Ok, hai premuto 0, terminato.");
                break; }



                System.out.println("Digita un numero da 0 a 4 per impostare la posizione");
            int posizione = input.nextInt();


                           e.AggiungiNumero(num, posizione);
                           System.out.println("Ben fatto, hai aggiuno" + " " + num  + " " + "con posizione " + posizione);

                       }
                       catch (ArrayIndexOutOfBoundsException err){
                           System.out.println("No! La posizione deve essere tra 0 e 4!");
                       }
                       catch (InputMismatchException erroreStringa) {
                           System.out.println("Attenzione, accetto solo numeri!");
                           input.nextLine();
                       } //ok ho inserito il breakpoint per il debugger alla riga 27 per l'exception delle stringhe!
        }


    }


}

