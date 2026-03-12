package shopping;

import java.io.Serializable;

public interface Discount extends Serializable {

	double apply(double amount);
	String getName();
}
