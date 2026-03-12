package shopping;

public class FlatDiscounts implements Discount {

	private double flat;
	public FlatDiscounts(double flat) {
		this.flat = flat;
	}

	@Override
	public double apply(double amount) {
		
		return amount - flat;
	}

	@Override
	public String getName() {
		
		return "Flat $" + flat + " Discount";
	}
	
	
}
