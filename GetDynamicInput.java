package day1;

import java.util.Scanner;

public class GetDynamicInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the age");
        int age = sc.nextInt();
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the name");
        String name = s.nextLine();
        System.out.println("The name of the person is "+name+" And her age is "+age);
     

	}

}

/*import java.util.Scanner;

public class GetDynamicInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.println("Hello " + name + ", you are " + age + " years old.");
    }
}*/
