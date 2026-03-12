package shopping;

import java.util.ArrayList;

public class ProductService {

	public static Product searchByName(ArrayList<Product> list, String name) {
		for (Product p : list)
			if (p.getName().equalsIgnoreCase(name)) return p;
		return null;
	}
	
	public static ArrayList<Product> filterByCategory(ArrayList<Product> list,String category){
		ArrayList<Product> result = new ArrayList<>();
		for (Product p : list)
			if (p.getCategory().equalsIgnoreCase(category)) result.add(p);
		return result;
	}
}
