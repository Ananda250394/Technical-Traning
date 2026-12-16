package Java_basics;

public class LocalVariable {
	
 public static void main(String[] args) {
	
	 int age = 12;
	 String Name = "Jawahar";
	
	 System.out.println(age);
	 System.out.println(Name); 
	 
}
 
  void Test() {
	  //Shows error because of local variable
	 // System.out.println(Name); 
	 //System.out.println(age);
	  
//	  LocalVariable lv = new LocalVariable();
//	  
//	  System.out.println(lv.age);
  }

}


//The Local variable only works inside the method
