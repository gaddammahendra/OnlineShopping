package shopping;

import java.io.Serializable;

public class Electronics extends Product implements Serializable {
	
	public Electronics(int id, String name, double price) {
		super(id, name, price, "Electronics");
	}
	
	public void showDetails() {
		System.out.println(getName() + "-Electronic product");
	}

}
