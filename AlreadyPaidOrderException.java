package Restaurant_POS_Exception_Handling_Assignment;

public class AlreadyPaidOrderException extends RuntimeException{
	public AlreadyPaidOrderException(String message) {
		super(message);
	}
}
