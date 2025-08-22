package basics;

public class VariableExample {

	
	int age=5; //instance variable object level------------->each obj has its own copy
	static int staticvar=6; // there is no need for object for static----->belongs to class all the obj have same;
	
	public void MyMethod() {
		int localvar=4;
		System.out.println(localvar);
	}
	public static void main(String[] args) {
		
		VariableExample obj1=new VariableExample();
		VariableExample obj2=new VariableExample();
		
		VariableExample.staticvar=4444;
		obj1.MyMethod();
     	System.out.println(VariableExample.staticvar);
     	System.out.println(obj2.age);
     	int year=2025;
     	System.out.println(year);
     	
     	obj2.age=77;
     	System.out.println(obj2.age);
     	
     	VariableExample obj=new VariableExample();
     	System.out.println(obj.age);
     	
     	
     	
     
     	
 
     	
		
	}
	
}

