package JavaConcept;

class Parent {
	int x=10;
	
	Parent(String msg) {
		System.out.println(msg);
		System.out.println("Using super() Parent class constructor is called");
	}
	
	void parentMethod(String msg) {
		System.out.println(msg);
		
	}
}

class Child extends Parent {
	int x ;
	
	Child () {		// constructor chaining using super()
		super("Using super() calling Parent class constructor");
	}
	
	void show() {
		System.out.println("Child with deafult value x: "+ x);	
		System.out.println("Calling Parent x using super keyword : "+ super.x);	
		super.parentMethod("Calling Parent Method using super keyword");
	}
}

public class SuperKeywordSuperCall {

	public static void main(String[] args) {
		Child c = new Child();
		c.show();
		System.out.println("Main Method");
	}

}
