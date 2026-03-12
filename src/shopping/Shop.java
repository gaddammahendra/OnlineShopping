package shopping;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Shop {

	public static void main(String[] args) throws Exception {
		
		Scanner sc = new Scanner(System.in);
		
		ArrayList<User> users = new ArrayList<>();
		users.add(new User(1,"user", "201", false));
		users.add(new Admin(2,"admin", "admin201", true));
		
		ArrayList<Product> products = new ArrayList<>();
		products.add(new Electronics(1, "Laptop", 52500));
		products.add(new Electronics(2, "Mobile", 20000));
		products.add(new Grocery(3, "Rice 5Kg", 350));
		products.add(new Grocery(4, "Milk", 50));
		
		System.out.println("==== LOGIN ====");
		
		System.out.println("Username: ");
		String uname = sc.nextLine();
		System.out.println("Password: ");
		String pass = sc.nextLine();
		
		User loggedUser = AuthService.login(uname, pass, users);
		
		if (loggedUser == null) {
			System.out.println("Invalid login!");
			return;
			
		}
		
			System.out.println("Login successful ! Welcome " + loggedUser.getUsername());
			
			Scanner sc1 = new Scanner(System.in);
			System.out.println("Enter your mobile number to recieve OTP:");
			String mobile = sc.nextLine();
			
			String otp = OTPService.generateOTP();
			OTPService.sendOTP(mobile, otp);
			
			boolean otpVerified = false;
			for (int attepts = 0; attepts < 3; attepts++) {
				System.out.println("Enter the OTP recieved:");
				String enteredOTP = sc.nextLine();
				if (OTPService.verifyOTP(enteredOTP, otp)) {
					otpVerified = true;
					System.out.println("OTP verified! Access granted..");
					break;
				}
				else {
					System.out.println("Invalid OTP! Try again..");
				}
			}
			
			if (!otpVerified) {
				System.out.println("Failed to Verify OTP.. Exiting program..");
				return;
			}
			
		ShoppingCart cart1 = new ShoppingCart();
		
		
		int exitOption = loggedUser.isAdmin() ? 12 : 11;
		
		while (true) {
			System.out.println("\n---- MAIN MENU----");
			System.out.println("1. Search Product by Name");
			System.out.println("2. Filter by Category");
			System.out.println("3. Add to Cart");
			System.out.println("4. Remove from cart");
			System.out.println("5. View cart");
			System.out.println("6. Apply Discount");
			System.out.println("7. Save cart");
			System.out.println("8. Load cart");
			System.out.println("9. Buy and generate Receipt");
			System.out.println("10. View Order History");
			if(loggedUser.isAdmin()) System.out.println("11. Add Product (Admin)");
			System.out.println(exitOption + ". Exit");
			System.out.println("Enter Choice");
			
			
			int choice = sc1.nextInt();
			sc1.nextLine();
			
			if (choice == exitOption) {
				System.out.println("Exititing.. Goodbye..!");
				return;
			}
			
			switch (choice) {
			
			
				
			case 1:
				System.out.println("Enter Product name: ");
				String name = sc1.nextLine();
				Product found = ProductService.searchByName(products, name);
				if (found == null) System.out.println("Not found!");
				else System.out.println(found);
				break;
				
				
			case 2:
				System.out.println("Category (Electronics/Grocery): ");
				
				String cat = sc1.nextLine();
				ArrayList<Product> filtered = ProductService.filterByCategory(products, cat);
				if (filtered.isEmpty()) System.out.println("No products found");
				else filtered.forEach(System.out::println);
				break;
				
			case 3:
				System.out.println("Product ID: ");
				int id = sc1.nextInt();
				System.out.println("Quantity: ");
				int qty = sc1.nextInt();
				sc1.nextLine();
				
				Product selected = null;
				for (Product p : products)
					if (p.getId() == id) selected = p;
				if (selected !=null) {
					cart1.addItem(selected, qty);
					System.out.println("Added to cart!");
				}
				else {
					System.out.println("Invalid ID!");
				}
				break;
			case 4:
				System.out.println("Enter Product ID to remove: ");
				int rid = sc1.nextInt();
				sc1.nextLine();
				cart1.removeItem(rid);
				break;
				
			case 5:
				System.out.println("=== CART ===");
				cart1.viewCart();
				break;
				
			case 6:
				System.out.println("1. 10% Discount");
				System.out.println("2. Flat $100 Discount");
				int d = sc1.nextInt();
				sc1.nextLine();
				
				if (d == 1) cart1.applyDiscount(new PercentageDiscount(10));
				else cart1.applyDiscount(new FlatDiscounts(100));
				
				System.out.println("Discount applied!");
				break;
				
			case 7: 
				cart1.saveCart();
				System.out.println("Cart saved successfully!");
				break;
				
			case 8:
				cart1.loadCart();
				System.out.println("Cart loaded successfully!");
				break;
				
			case 9:
				
				if (cart1.getItems().isEmpty()) {
					System.out.println("Your cart is empty.. Add items first..");
					break;
				}
				
				double subtotal = cart1.getTotalBill();
				double tax = subtotal * 0.10;
				double deliveryCharge = 50;
				double finalAmount = subtotal + tax + deliveryCharge;
				
				String orderId = "ORD" + System.currentTimeMillis();
				
				System.out.println("\n------ BILL ------");
				System.out.println("Order ID: " + orderId);
				System.out.println("Subtotal: Rs. " + subtotal);
				System.out.println("Tax (10%): Rs. " + tax);
				System.out.println("Delivery Charge: Rs. " + deliveryCharge);
				System.out.println("Final Amount: Rs. " + finalAmount);
				
				
				System.out.println("Select Payment Method:");
				System.out.println("1. Cash on Delivery");
				System.out.println("2. Card Payment");
				System.out.println("3. UPI Payment");
			
				int p = sc1.nextInt();
				sc1.nextLine();
				
				PaymentMethod payment = null;
				
				switch (p) {
				case 1: payment = new CashOnDelivery();
				break;
				case 2: payment = new CardPayment();
				break;
				case 3: payment = new UPIPayment();
				break;
				}
				if (payment == null) {
					System.out.println("Invalid Payment Method..!");
					break;
				}
				
				
				System.out.println("Enter Delivery Details");
				System.out.println("Name: ");
				String cname = sc1.nextLine();
				
				System.out.println("Phone No: ");
				String phone = sc1.nextLine();
				
				System.out.println("Street: ");
				String street = sc1.nextLine();
				
				System.out.println("City: ");
				String city = sc1.nextLine();
				
				System.out.println("State: ");
				String state = sc1.nextLine();
				
				System.out.println("Pincode: ");
				String pincode = sc1.nextLine();
				
				Address address1 = new Address(cname, phone, street, city, state, pincode);
	double total1 = cart1.getTotalBill();
				
				if (payment.processPayment(finalAmount)) {
					System.out.println("Payment Successful using " + payment.getMethodName());
					
					OrderHistory.saveOrder(orderId, loggedUser, cart1.getItems(), subtotal, tax, deliveryCharge, finalAmount, payment, address1);
					
					ReceiptGenerator.generate(cart1, subtotal, tax, deliveryCharge, finalAmount);
					
				System.out.println("Order Completed.. Receipt Generated..");
				}
				else {
					System.out.println("Payment Failed..! Try again..");
				}
				
				break;
				
				
			case 10:
				try {
					Files.lines(Paths.get("data/order_history.txt")).forEach(System.out::println);
				}
				 catch (Exception e) {
					 System.out.println("No order history found..");
				 }
				
				
				
				
				
				
				
				
				
				
				System.out.println("Order Completed...");
				
			
				break;
				
			case 11: 
				if (loggedUser.isAdmin()) {
					System.out.println("ID: ");
					int pid = sc1.nextInt();
					sc1.nextLine();
					System.out.println("Name: ");
					String pn = sc1.nextLine();
					System.out.println("Price: ");
					double pp = sc1.nextDouble();
					sc1.nextLine();
					System.out.println("Category (Electronics/Grocery): ");
					String pc = sc1.nextLine();
					
					if (pc.equalsIgnoreCase("electronics")) {
						products.add(new Electronics(pid, pn, pp));
				} else { 
						products.add(new Grocery(pid, pn, pp));
				}
						System.out.println("Product added successfully!");
					}
				else {
					
						System.out.println("Unauthorized!");
					}
					break;
					default:
					System.out.println("Invalid Choice..!");
		}
	}
	}
}


