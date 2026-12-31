package Restaurant_POS_Exception_Handling_Assignment;

public class InvalidCouponException extends RuntimeException{
	public InvalidCouponException(String message) {
		super(message);
	}
}
