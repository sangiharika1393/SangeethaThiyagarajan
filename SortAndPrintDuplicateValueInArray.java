package day1;

import java.util.Arrays;

public class SortAndPrintDuplicateValueInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num[] = {45, 50,33,45,18,50,24};
int length = num.length;

Arrays.sort(num);
for(int i=0; i<num.length;i++)
{
	for (int j=i+1;j<num.length;j++) {
		if(num[i]==num[j])
		{
			System.out.println("The unique values in the list of Array is:"+num[j]);
		
		}
			}
}
	}

}
