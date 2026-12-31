package Restaurant_POS_Exception_Handling_Assignment;

public class InvalidFoodItemException extends RuntimeException{
	public InvalidFoodItemException(String message) {
		super(message);
	}
}
