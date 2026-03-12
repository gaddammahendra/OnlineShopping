package shopping;

import java.util.Random;
import java.util.Scanner;

public class CardPayment implements PaymentMethod {

	@Override
	public boolean processPayment(double amount) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Card Number: ");
		String card = sc.nextLine();
		System.out.println("Enter Expiry (MM/YY): ");
		String expiry = sc.nextLine();
		
		System.out.println("Enter CVV: ");
		String cvv = sc.nextLine();
		
		if (card.length() != 16 && cvv.length() != 3) {
			System.out.println("Invalid card details!");
			return false;
		}
	
	int otp = new Random().nextInt(9000) + 1000;
	System.out.println("OTP sent to your registered mobile: " + otp);
	System.out.println("Enter OTP: ");
	int enteredOtp = sc.nextInt();
	
	if (enteredOtp == otp) {
		System.out.println("Card Payment of Rs." + amount + " successful..!");
		return true;
	}
	
		System.out.println("Incorrect OTP! Payment Failed..");
		return false;
	
	
	}
	@Override
	public String getMethodName() {
		return "Card Payment";
	}

}
