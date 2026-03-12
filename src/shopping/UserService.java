package shopping;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserService {

	public static User login(String username, String password) {
		try (Connection cone = DBConnection.getConnection()) {
			String sql = "SELECT * FROM users WHERE username=? AND password=?";
			PreparedStatement ps = cone.prepareStatement(sql);
			
			ps.setString(1, username);
			ps.setString(2, password);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				return new User(rs.getInt("id"), rs.getString("username"), rs.getString("password"), rs.getBoolean("is_admin"));
			}
		}
			catch (Exception e) {
				e.printStackTrace();		
		}
		return null;
	}
}
