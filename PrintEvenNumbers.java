package day1;

public class PrintEvenNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 20;
		for(int i = 0; i<=num ; i++) {
			if (i%2==0)//or we can also give if(i%2!=1) or if(i%2==1) then its an odd number else even number like that we can add the condition
			
			{
				
			System.out.println("The number is even:"+i);
			}
			else
			
			{
				System.out.println("The number is odd:"+i);
			}
		}

	}

}
