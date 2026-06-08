package entities;

public class EsercizioDue {
   public double Calcolo (int km, int litri) throws ArithmeticException {
       if (litri == 0) {
           throw new ArithmeticException();}
           return (double) km/litri;


}}  // inserisco il metodo che mi deve ritornare la divisione di km diviso litro in base ai numeri che l'utente inserirà tramite scanner nel main.
