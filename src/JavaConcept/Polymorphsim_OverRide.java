package JavaConcept;

class Polymorphsim_OverRide {
	public static void main(String[] args) {
		Parent1 p= new Child1();	// Up-casting
		
		System.out.println(p.add(1,3, 10)); 
		p.disp();
//		p.show();  // this not possiable show() is complete child class member 
		
		Child1 c=  (Child1) p; 	// Down-casting no we can access the parent members
		System.out.println(c.add(1,3, 10)); // child class method
		c.show();		
		c.disp();
	}
}	

class Parent1 {
	int add(int a, int b, int c) {
		return 0;
	} 
	
	void disp() {
		System.out.println("Parent class method");
	}
	
}

class Child1  extends Parent1 {
	@Override
	int add(int a, int b, int c) {
		return a+b+c;
	}
	
	void show() {
		System.out.println("Child class method overridden the parent method");
	}
	
	
	
}

