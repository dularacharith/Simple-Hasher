package main;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Hasher {
		private String path;
		private int readFile;
		private byte[] biteArray = new byte[1024];
		private String hashed;
		
		public Hasher(String path) {
			this.path = path;	
		}
		
		private String hash() throws NoSuchAlgorithmException {
			try {
			StringBuilder strbld = new StringBuilder();
			InputStream file = new FileInputStream(path);
			MessageDigest hashFunc = MessageDigest.getInstance("SHA-256");
			while ((readFile=file.read(biteArray)) !=-1 ) {
				hashFunc.update(biteArray, 0, readFile);
			}
			byte[] hashResult = hashFunc.digest();
			
			for (byte x: hashResult) {
				strbld.append(String.format("%02x", x & 0xFF));
			}
			hashed=strbld.toString();
			file.close();
			}
			catch (Exception e){
				e.getMessage();
			}
			return hashed;
			}
		
		void printHash() throws NoSuchAlgorithmException {
			hash();
			System.out.println("Hash: "+hashed);
		}
		
	}
