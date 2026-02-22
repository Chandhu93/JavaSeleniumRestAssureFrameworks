package JavaConcept;


class Demo{
	int x;
	
	void method1(int x) {
		this.x =x;			// using this re-assigning value to x to 100
		System.out.println("Using this x value is changed " +x);
		System.out.println("Method_1 is executed using this keyword");
	}
	void method2() {
		System.out.println("Gobal x value "+x);
		this.method1(100);		// using this accessing method1()
	}
}


public class ThisKeywordThisCall {
	
	private ThisKeywordThisCall(String msg) {
		System.out.println(msg);
	}
	
	ThisKeywordThisCall() {  // using this() for constructor chaining
		this("Private constructor Called");
	}

	public static void main(String[] args) {
		ThisKeywordThisCall t = new ThisKeywordThisCall();
	//	ThisKeywordThisCall t = new ThisKeywordThisCall("Direct execution of Private Constructor");
		Demo d = new Demo();
		d.method2();
		
	}
}
