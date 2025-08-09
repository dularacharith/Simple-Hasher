package main;
import java.util.Scanner;

public class File {
	
			String path() {
				Scanner s = new Scanner(System.in);
				System.out.print("Enter path: ");
				String filePath = s.nextLine();
				s.close();
				filePath.replace("//","////");
				return filePath;
			}
						
}
