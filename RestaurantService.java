package Restaurant_POS_Exception_Handling_Assignment;

public class RestaurantService {

    private String[] foodItems = {
        "Burger", "Pizza", "Pasta", "Sandwich", "Coffee"
    };

    private double[] prices = {
        150, 250, 180, 120, 80
    };

    private double totalAmount = 0;
    private boolean paymentCompleted = false;
    
    private boolean generatedBill = false;

    public void displayMenu() {
        System.out.println("\n------ RESTAURANT MENU ------");

        for (int i = 0; i < foodItems.length; i++) {
            System.out.println(
                (101 + i) + ". " + foodItems[i] +
                " - Rs." + prices[i]
            );
        }
        
    }

    public boolean addItem(int foodId, int quantity) throws InvalidFoodItemException {
        int index = foodId - 101;
        
        if(index<0 || index >= foodItems.length) {
        	throw new InvalidFoodItemException("Invalid food ID. Please Enter 101 to 105.");
        }
        if (quantity<=0) {
        	throw new InvalidQuantityException("Invalid Quantity. Please try again.");
        }

        double itemTotal = prices[index] * quantity;
        totalAmount += itemTotal;

        System.out.println(foodItems[index] + " added successfully!");
        
        return true;
    }

    public boolean applyCoupon(String couponCode) {
    	if (totalAmount!=0) {
	        if (couponCode.equals("SAVE10")) {
	            totalAmount = totalAmount - (totalAmount * 0.10);
//	            System.out.println("Coupon applied successfully!");
	        }else {
	        	throw new InvalidCouponException("Invalid Coupon code. Please try again.");
	        }
    	}else {
        	throw new InvalidCouponException("Please Order First.");
        }
    	return true;
    }

    public boolean generateBill() {
    	if (totalAmount==0) {
    		throw new InvalidBillGeneratorException("Please order first and try again.");
    	}else {
    		generatedBill = true;
	        System.out.println("\n------ CUSTOMER BILL ------");
	        System.out.println("Total Amount: Rs." + totalAmount);
    	}
    	return true;
    }

    public boolean makePayment(double amount)throws AlreadyPaidOrderException, InsufficientPaymentException,InvalidBillGeneratorException{
        if (paymentCompleted) {
        	throw new AlreadyPaidOrderException("Payment aldready paid for this order.");
        }
        if(generatedBill) {
        	if (totalAmount!=0) {
                if(amount >= totalAmount ) {
                	paymentCompleted = true;
//                    System.out.println("Payment successful!");
                    System.out.println("Change: Rs." + (amount - totalAmount));
                }else {
                	throw new InsufficientPaymentException("Insufficient Payment Exception. Please try again.");
                }
        	}
        	
        }else {
        	throw new InvalidBillGeneratorException("Please first generate the bill...");
        }
        return true;
    }
}
