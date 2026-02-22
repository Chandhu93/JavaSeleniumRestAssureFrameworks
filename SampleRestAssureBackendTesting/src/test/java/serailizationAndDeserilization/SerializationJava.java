package serailizationAndDeserilization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class NFSGame implements Serializable {
	String name;
	int level;
	long score;
	int life;
	public NFSGame(String name, int level,	long score, int life) {
		super();
		this.name=name;
		this.level=level;
		this.score=score;
		this.life=life;
	}
	
}

public class SerializationJava  {
	public static void main(String[] args) throws IOException {
		NFSGame user1 = new NFSGame("HariHaran", 10, 9876, 3);
		
		FileOutputStream fos = new FileOutputStream("./serialAndDeserialJava.txt");
		
		ObjectOutputStream oOut= new ObjectOutputStream(fos);
		oOut.writeObject(user1);
		
		System.out.println("=== END ===");
	}
}

















