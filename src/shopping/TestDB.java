package shopping;

import java.sql.Connection;

public class TestDB {

	public static void main(String[] args) {
		 
		Connection cone = DBConnection.getConnection();
		if (cone !=null) {
			System.out.println("Connected Successfully..!");
		}
		else {
			System.out.println("Connection Failed..!");
		}
	}
	
}
