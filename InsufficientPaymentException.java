package Restaurant_POS_Exception_Handling_Assignment;

public class InsufficientPaymentException extends RuntimeException{
	public InsufficientPaymentException(String message) {
		super(message);
	}
}
