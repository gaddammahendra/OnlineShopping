package shopping;

import java.util.Random;
import java.util.Scanner;

public class UPIPayment implements PaymentMethod {

	@Override
	public boolean processPayment(double amount) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter UPI ID: ");
		String upi = sc.nextLine();
		
		if (!upi.contains("@")) {
			System.out.println(" Invalid UPI ID..!");
		return false;
		}
		
		int otp = new Random().nextInt(9000) + 1000;
		System.out.println("OTP sent to your registered mobile: " + otp);
		System.out.println("Enter OTP: ");
		int enteredOtp = sc.nextInt();
		
		if(enteredOtp == otp) {
			System.out.println("UPI Payment of Rs." + amount + "Successful..");
			return true;
		}
		System.out.println("Incorrect OTP.! Payment Failed..");
		return false;
	}

	@Override
	public String getMethodName() {
		return "UPI Payment";
	}
	

}
