package paymentfile;

public class InvalidAmountException extends Exception {
    public InvalidAmountException(String message,Throwable cause){
        super(message,cause);
    }
}

