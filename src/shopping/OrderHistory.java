package shopping;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class OrderHistory  {

	private static final String ORDER_FILE = "data/order_history.txt";
	public static void saveOrder( String orderId, User user,ArrayList<CartItem> items, double subtotal, double tax, double deliveryCharge, double finalAmount, PaymentMethod payment, Address address1) {
		try (PrintWriter out = new PrintWriter(new FileWriter(ORDER_FILE, true))){
			System.out.println("Order ID: " + orderId);
			System.out.println("User: " + user.getUsername());
			System.out.println("Products:");
			
			for(CartItem c : items) {
				System.out.println(" - " + c.getProduct().getName() + " X" + c.getQuantity() + " Rs." + c.getTotalPrice());
			}
			
			System.out.println("Subtotal: Rs." + subtotal);
			System.out.println("Tax: Rs." + tax);
			System.out.println("Delivery Charge: Rs." + deliveryCharge);
			System.out.println("Final Amount: Rs." + finalAmount);
			System.out.println("Payment Method:" + payment.getMethodName());
			System.out.println("Delivery Address:" + address1);
			System.out.println("----------------------------");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
