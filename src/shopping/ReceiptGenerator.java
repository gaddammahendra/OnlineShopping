package shopping;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptGenerator {

	public static void generate(ShoppingCart cart, double subtotal, double tax, double deliveryCharge, double finalAmount) throws Exception{
		
		
		File dir = new File("data");
		if (!dir.exists()) {
			dir.mkdirs();
		}
		
		FileWriter fw = new FileWriter("data/receipt.txt");
		
		fw.write("=== SHOP RECEIPT ===\n");
		fw.write("Date: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) + "/n/n");
		
		fw.write("Items Purchased:\n");
		fw.write("-----------");
		
		for (CartItem c: cart.getItems()) {
			fw.write(c.getProduct().getName() + " X" + c.getQuantity() + " =Rs. " + c.getTotalPrice() + "\n");
		}
		fw.write("\n------------------\n");
		fw.write("Subtotal: Rs. " + subtotal + "\n");
		fw.write("Tax (10%): Rs. " + tax + "\n");
		fw.write("Delivery Charge: Rs. " + deliveryCharge + "\n");
		fw.write("------------------\n");
		fw.write("Final Amount: Rs. " + finalAmount + "\n");
		fw.write("\n==============\n");
		
		fw.close();
		System.out.println("Receipt generated: receipt.txt");
	}
}
