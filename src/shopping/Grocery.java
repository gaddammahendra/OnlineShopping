package shopping;

import java.io.Serializable;

public class Grocery extends Product implements Serializable {

	public Grocery(int id, String name, double price) {
		super(id, name, price, "Grocery");
	}
	
	public void showDetails() {
		System.out.println(getName() + "- Grocery product");
	}
}
