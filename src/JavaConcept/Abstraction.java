package JavaConcept;

public class Abstraction {

	public static void main(String[] args) {
		Abstract1 d= new Abstract2();	// up-casting
		System.out.println(d.add(1,2));
		System.out.println(d.add(1.0,29, 2.3));  //pass double input
	}
}

interface Abstract1 { 			
	 int add(int a, int b);  	// abstract method must be overridden
	 double add(double a, double b, double c); // we Overload abstract method
}

class Abstract2 implements Abstract1 {    // OverRidden the abstract method from super class
	@Override
	public int add(int a, int b) {	// overridden method should be public to use out side package 
		return a+b;
	}
	@Override
	public double add(double a, double b, double c) {
		return a+b+c;
	}    

}
