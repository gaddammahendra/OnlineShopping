package shopping;

import java.util.ArrayList;

public class AuthService {

	public static User login(String username, String password, ArrayList<User> users) {
		for (User u : users) {
		   if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
			   return u;
		   }
	}
		
		User newUser = new User(users.size() + 1, username, password, false);
		users.add(newUser);
	return newUser;
}
}
