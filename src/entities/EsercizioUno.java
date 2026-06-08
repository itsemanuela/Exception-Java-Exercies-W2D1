package entities;
import java.util.Arrays;
import java.util.Random;

public class EsercizioUno {
    private int[] array = new int[5];


    // costruttore esercizio 1
    public EsercizioUno() {
        //riempio array con valori random all'inizio
        Random random = new Random();
        for (int i = 0; i < 5; i++) {
            array[i] = random.nextInt(10) + 1;
        }

    }
public void AggiungiNumero(int numero, int posizione){
array[posizione] = numero;
}
public void Stampo(){

    System.out.println("Numeri inseriti nell'Array : ");
    for(int i = 0; i < 5; i++){
        System.out.println(array[i] + " ");}

}
}