package shopping;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReadProducts {

	public static void main(String[] args) {
		
		try (Connection cone = DBConnection.getConnection()) {
			String sql = "SELECT * FROM products";
		    PreparedStatement ps = cone.prepareStatement(sql);
		    
		    ResultSet rs = ps.executeQuery();
		    
		    while (rs.next()) {
		    	System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getDouble("price") + " | " + rs.getString("category") );
		    }
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
