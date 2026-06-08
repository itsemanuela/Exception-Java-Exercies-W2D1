package entities;


//personalizzo la mia eccezione

public class BancaException extends Exception {
    public BancaException(String message) {
        super(message);
    }
}
