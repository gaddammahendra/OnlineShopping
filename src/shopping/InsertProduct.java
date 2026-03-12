package shopping;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertProduct {

	public static void main(String[] args) {
		
		try (Connection cone = DBConnection.getConnection()){
			String sql = "INSERT INTO products (id, name, price,category) VALUES (?, ?, ?, ?)";
			
			PreparedStatement ps = cone.prepareStatement(sql);
			ps.setInt(1, 10);
			ps.setString(2, "keyboard");
			ps.setDouble(3, 750);
			ps.setString(4, "Electronics");
			
			ps.executeUpdate();
			
			System.out.println("Product inserted..!");
		}
		catch (Exception e){
			e.printStackTrace();
		}
	}
}
