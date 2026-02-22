package serailizationAndDeserilization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeserializationJava {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		FileInputStream fis = new FileInputStream("./serialAndDeserialJava.txt");
		
		ObjectInputStream oIn = new ObjectInputStream(fis);
		NFSGame user2 = (NFSGame) oIn.readObject();
		
		System.out.println(user2.name);
		System.out.println(user2.level);
		System.out.println(user2.life);
		System.out.println(user2.score);
	}
}
