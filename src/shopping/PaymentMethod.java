package shopping;

public interface PaymentMethod {

	boolean processPayment(double amount);
	String getMethodName();
}
