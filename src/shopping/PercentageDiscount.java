package shopping;

public class PercentageDiscount implements Discount {

	private double percent;
	
	public PercentageDiscount(double percent) {
		this.percent = percent;
	}
	@Override
	public double apply(double amount) {
		
		return amount - (amount* percent / 100);
	}
	
	public String getName() {
		return percent + "% Discount";
	}

}
