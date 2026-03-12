package shopping;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteProduct {

	public static void main(String[] args) {
		
		try (Connection cone = DBConnection.getConnection()) {
			
			String sql = "DELETE FROM products WHERE id=?";
			PreparedStatement ps = cone.prepareStatement(sql);
			ps.setInt(1, 10);
			
			ps.executeUpdate();
			System.out.println("Product deleted..!");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
