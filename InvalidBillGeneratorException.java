package Restaurant_POS_Exception_Handling_Assignment;

public class InvalidBillGeneratorException extends RuntimeException{
	public InvalidBillGeneratorException(String message) {
		super(message);
	}
}
