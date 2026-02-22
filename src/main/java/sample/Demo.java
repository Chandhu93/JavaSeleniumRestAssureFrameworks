package sample;

import org.testng.annotations.BeforeTest;

public class Demo {
	// empty class to keep the folder alive without delete
@BeforeTest
public void beforeTest() {
	System.out.println("Hi");
}
}
