package shopping;

public class CashOnDelivery implements PaymentMethod {

	@Override
	public boolean processPayment(double amount) {
		System.out.println("Payment will be collected at delivery..");
		return true;
	}

	@Override
	public String getMethodName() {
		
		return "Cash on Delivery";
	}

	
}
