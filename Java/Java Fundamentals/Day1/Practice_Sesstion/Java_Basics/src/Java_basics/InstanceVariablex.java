package Java_basics;

public class InstanceVariablex {

	int age = 22;                        // instance variable
	String Name = "Jawaharr";
	
	
//constructor
//	public InstanceVariablex() {
//
//		this.age = 12;
//	}

	// main method
	public static void main(String[] args) {

		InstanceVariablex li = new InstanceVariablex();
		
		InstanceVariablex b1 = new InstanceVariablex();

		li.age = 33; 
		b1.age = 87; 
		
		li.Test();

		System.out.println(li.age);
		System.out.println(li.Name);
		System.out.println(b1.age);

		

	}

	void Test() {

		InstanceVariablex li2 = new InstanceVariablex();

		li2.age = 44; 
		
		System.out.println(li2.age);
		System.out.println(li2.Name);

	}
	
	staticvoid Ab(){
		
		System.out.println(age);
	}

}

// each every instance can assing ther value , each will not share the value