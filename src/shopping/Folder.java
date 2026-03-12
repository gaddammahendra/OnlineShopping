package shopping;

import java.io.File;

public class Folder {

	public static void main(String[] args) {
		File folder = new File("data");
		if (!folder.exists()) {
			boolean created = folder.mkdirs();
			if (created) {
				System.out.println("Folder created successfully..");
			}
			else {
				System.out.println("Failed to create folder.");
			}
		}
		else {
			System.out.println("Folder already exists.");
		}
	}
}
