package shopping;

import java.util.Random;
import java.util.Scanner;

public class OTPService {

	public static String generateOTP() {
		Random rand = new Random();
		int otp = 100000 + rand.nextInt(900000);
		return String.valueOf(otp);
	}
	
	
	public static void sendOTP(String mobileNumber, String otp) {
		System.out.println("Sending OTP to " + mobileNumber + ": " + otp);
	}
	
	public static boolean verifyOTP(String enteredOTP, String realOTP) {
		return enteredOTP.equals(realOTP);
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your mobile number:");
		String mobile = sc.nextLine();
		
		String otp = generateOTP();
		sendOTP(mobile, otp);
		
		System.out.println("Enter the OTP recieved: ");
		String entered = sc.nextLine();
		
		if (verifyOTP(entered, otp)) {
			System.out.println("OTP verified..! Login Successful..");
		}
		else {
			System.out.println("Invalid OTP..! Try again..");
		}
	}
}
