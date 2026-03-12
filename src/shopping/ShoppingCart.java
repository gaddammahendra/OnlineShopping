package shopping;



import java.io.*;
import java.util.ArrayList;


public class ShoppingCart  {

	private ArrayList<CartItem> items = new ArrayList<>();
	
	public ArrayList<CartItem> getItems(){
		return items;
	}
	private Discount discount;
	
	public void addItem(Product product, int qty) {
		items.add(new CartItem(product, qty));
	}
	
	public void removeItem(int productId) {
		items.removeIf(item -> item.getProduct().getId() == productId);
	}
	
	public void applyDiscount(Discount discount) {
		this.discount = discount;
	}
	
	public void viewCart() {
		if (items.isEmpty()) {
			System.out.println("Cart is empty!");
			return;
		}
		
			System.out.println("CART ITEMS");
			
			double originalTotal = 0;
			
			for(CartItem item : items) {
			System.out.println(item.getProduct().getName() + " X " + item.getQuantity() + " = $" + item.getTotalPrice());
			originalTotal += item.getTotalPrice();
			}
			System.out.println("---------------------");
			System.out.println("Final Amount: $" + getTotalBill());
			
			if (discount !=null) {
				double discountedTotal = discount.apply(originalTotal);
				double discountAmount = originalTotal - discountedTotal;
				
				System.out.println("Discount Applied: " + discount.getName());
				System.out.println("Discount Amount: $" + discountAmount);
				System.out.println("Final Total: $" + discountedTotal);
			}
			else {
				System.out.println("No discount applied..");
				System.out.println("Final Total: $" + originalTotal);
			}
	}

	public double  getTotalBill() {
		double sum = 0;
		for(CartItem c : items) sum += c.getTotalPrice();
		
		return discount != null ? discount.apply(sum) : sum;
		
	}
	
	
	
	public void saveCart()  {
		try {
			File folder = new File("data");
			if (!folder.exists()) folder.mkdirs();
		
		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("data/cart.dat"));
		out.writeObject(items);
		out.close();
		
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void loadCart() throws Exception {
		File file = new File("data/cart.dat");
		if (!file.exists()) {
			System.out.println("No saved cart found.. Starting with an empty cart..");
			return;
		}
		
		try (ObjectInputStream oin = new ObjectInputStream(new FileInputStream(file))) {
		items = (ArrayList<CartItem>) oin.readObject();
		
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public ArrayList<CartItem> getItems1(){
		return items;
		
	}
}
