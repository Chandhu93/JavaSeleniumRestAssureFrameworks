package JavaConcept;

class Polymorphsim_OverLoad {
	public static void main(String[] args) {
		OverLoad o = new OverLoad();
		System.out.println(o.add(1.0, 2.0));
		System.out.println(o.add(2, 2));
		System.out.println(OverLoad.show());  // calling with class name
	 	System.out.println(OverLoad.show("Overloaded method"));
	}
}

class OverLoad {		// we can overload both static and non-static methods
	int add(int a, int b) {		
		return a+b;
	}
	double add(double a, double b) {
		return a+b;
	}
	
	static String show() {
		return "Show method";
	}
	
	static String show(String s) {
		return s;
	}
}
