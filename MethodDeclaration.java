package day1;

public class MethodDeclaration {
	
	public void PrintSysOut() {
		
		System.out.println("Since no returntype print the statement given in sysout");
		
	}
	
	public int AddTwoNumbers(int a, int b) {
		
		return a+b;
		
	}

	public static void main(String[] args) {
		
		MethodDeclaration obj1 = new MethodDeclaration();
		obj1.PrintSysOut();
		int obj2 = obj1.AddTwoNumbers(10, 20);//to get the output you have to assign it to a variable for an object that is called
		System.out.println("The addition of two numbers is:" +obj2);			
		
		// TODO Auto-generated method stub

	}

}
