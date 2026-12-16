package Java_basics;

public class StaticVariable {

	static int a;
	
	public static void main(String[] args) {
		
		StaticVariable s1 = new StaticVariable();
		StaticVariable s2 = new StaticVariable();
		
		s1.a = 12;
		s2.a= 30;
		
		System.out.println(s1.a);
		System.out.println(s2.a);
	}
	
}


// using the static keyword the Static variable share the value of instances