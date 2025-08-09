package main;
import java.security.NoSuchAlgorithmException;


public class SysMain  {

	public static void main(String[] args) throws NoSuchAlgorithmException {
		File file = new File();
		String filePath = file.path();
		Hasher hasher = new Hasher(filePath);
		hasher.printHash();
		}
}

