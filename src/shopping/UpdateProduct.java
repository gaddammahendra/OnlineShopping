package shopping;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProduct {

	public static void main(String[] args) {
		
		try (Connection cone = DBConnection.getConnection()){
			
			String sql = "Update products SET price=? WHERE id=?";
			PreparedStatement ps = cone.prepareStatement(sql);
			ps.setDouble(1, 50000);
			ps.setInt(2, 1);
			
			ps.executeUpdate();
			System.out.println("Product updated..!");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
