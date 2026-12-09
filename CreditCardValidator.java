import java.util.Scanner;
  public class CreditCardValidator {
	public static void main(String[] args){
Scanner input = new Scanner(System.in);
		 System.out.print("Enter credit card number: ");
		    String cardNumber=input.nextLine();

		       System.out.println("Card number" + cardNumber);
		if (cardNumber.length() >= 13 && cardNumber.length() <= 16) {
			   System.out.println("Card number has the correct length");
		} else {
			  System.out.println("Invalid card number length");
		}
     
     if (cardNumber.startsWith("4")) {
     	 System.out.println("Visa card");
     
      } else if (cardNumber.startsWith("5")) {
     	    System.out.println("Master card");
     	 
     	 } else if (cardNumber.startsWith("37")) {
     		  System.out.println("American Express");
     	
     	        } else if (cardNumber.startsWith("6")) {
     		System.out.println("Discover Card");

     	          } else {
     		System.out.println("Unknown Card Type");
     	}

     	       int sum = 0;
     	boolean doubleDigit = false;

     	for (int a = cardNumber.length() -1; a >= 0; a--) {

     		int digit = Character.getNumericValue(cardNumber.charAt(a));
     		     
     		     if (doubleDigit == true) {
     		     	 digit = digit * 2;

     		     	 if (digit > 9) {
     		     	 	digit = digit *2;
     		     	 	if (digit > 9) {
     		     	 		digit = digit - 9;
     		     	 	}
     		     	 }
     		     	 sum = sum + digit;
     		     	 if (doubleDigit == true) {
     		     	 	doubleDigit = false;
     		     	 } else {
     		     	 	doubleDigit = true;
     		     	 }
     	}
     	if (sum % 10 == 0) {
     		System.out.println("Valid Card Number");
     	} else {
     		System.out.println("Invalid Card Number");
     	}
 input.close();




     }
 }
  }






