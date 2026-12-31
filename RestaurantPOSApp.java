package Restaurant_POS_Exception_Handling_Assignment;

import java.util.Scanner;

public class RestaurantPOSApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RestaurantService service = new RestaurantService();

        int choice = 0;

        try {
        do {
        	try {
        		try {
        			
	            System.out.println("\n====== RESTAURANT POS ======");
	            System.out.println("1. View Menu");
	            System.out.println("2. Add Food Item");
	            System.out.println("3. Apply Coupon");
	            System.out.println("4. Generate Bill");
	            System.out.println("5. Make Payment");
	            System.out.println("6. Exit");
	
	            System.out.print("Enter your choice: ");
	            choice = Integer.parseInt(sc.nextLine());
	            
        		}catch(NumberFormatException nfe) {
            		System.out.println("Invalid number.");
            	}
	
	            switch (choice) {
	            
	                case 1:
	                    service.displayMenu();
	                    break;
	                    
	                case 2:
	                	
	                	String exit = null;
	                	
	                	boolean flag = true;
	                	while(flag) {
		                	try {
			                    System.out.print("Enter Food ID: ");
			                    int foodId = Integer.parseInt(sc.nextLine());
			
			                    System.out.print("Enter Quantity: ");
			                    int quantity = Integer.parseInt(sc.nextLine());
			                    
			                    System.out.print("If you want to exit enter 'y' : ");
			                    exit = sc.nextLine();
			                    if (exit.equals("y")) {
			                    	System.out.println("Exiting....");
			                    	flag = false;
			                    	break;
			                    }
			                    
			                    boolean item = service.addItem(foodId, quantity);
			                    if (item==true) {
			                    	System.out.println("Item added successfully");
			                    	flag = false;
			                    }else {
			                    	System.out.println("Item doesn't added. Please try again.");
			                    }
			                    
			                    break;
		            		}
		                	catch(InvalidFoodItemException ifie) {
		                		System.out.println(ifie.getMessage());
		            		}
		                	catch(InvalidQuantityException iqe) {
		            			System.out.println(iqe.getMessage());
		            		}catch(NumberFormatException nfe) {
		            			System.out.println("Please enter a valid number.");
		                	
		                	}
	                	}
	                	
	                	break;
	                case 3:
	                	boolean input = true;
	                	while(input) {
	                		try {
			                    System.out.print("Enter Coupon Code: ");
			                    String coupon = sc.nextLine();
			                    System.out.print("If you want to exit enter y: ");
			                    String exit1 = sc.nextLine();
			                    if (exit1.equals("y")) {
			                    	System.out.println("Exiting....");
			                    	input = false;
			                    	break;
			                    }
			
			                    boolean code= service.applyCoupon(coupon);
			                    if (code==true) {
			                    	System.out.println("Coupon applied successfully...");
			                    	input = false;
			                    }else {
			                    	System.out.println("Coupon doesn't applied. Please try again.");
			                    }
	                		}catch(InvalidCouponException ice) {
	                			System.out.println(ice.getMessage());
	                		}
	                	}
	                    break;
	
	                case 4:
	                	try {
		                    boolean bill = service.generateBill();
		                    if(bill==true) {
		                    	System.out.println("Bill generated successfully...");
		                    }else {
		                    	System.out.println("Bill doesn't generated. Please try again.");
		                    }
	                	}catch(InvalidBillGeneratorException ibge){
	                		System.out.println(ibge.getMessage());
	                	}
	                    break;
	
	                case 5:
	                	
	                	String exit2 = null;
	                	boolean flag1 = false;
	                	while(!flag1){
	                		try {
	                			System.out.print("Enter Payment Amount: ");
	    	                    double amount = Double.parseDouble(sc.nextLine());
	    	                    System.out.print("If you want to exit enter y: ");
			                    exit2 = sc.nextLine();
			                    if(exit2.equals("y") ){
		            				System.out.println("Exiting....");
		            				flag1 = true;
		            				break;
		            			}
	    	                    boolean payment = service.makePayment(amount);
	    	                    
	    	                    if(payment==true) {
	    	                    	System.out.println("Payment successful");
	    	                    	flag1 = true;
	    	                    }else{
	    	                    	System.out.println("Payment does not successful. Please try again.");
	    	                    }
	    	                    
	                		}catch(AlreadyPaidOrderException oape) {
	                			System.out.println(oape.getMessage());
	                		}catch(InsufficientPaymentException ipe){               			
	                			System.out.println(ipe.getMessage());
	                		}catch(InvalidBillGeneratorException ibge) {
	                			System.out.println(ibge.getMessage());
	                			flag1 = true;
	                		}
	                	}
	                
	                    break;
	
	                case 6:
	                    System.out.println("Thank you for visiting!");
	                    break;
	
	                default:
	                    System.out.println("Invalid menu choice! Please try again.");
	            }
	            
        	}catch(NumberFormatException nfe) {
        		System.out.println("Please enter a valid number.");
        	}
        } while (choice != 6);
        
        }finally {
        	sc.close();
        }
    }
}
