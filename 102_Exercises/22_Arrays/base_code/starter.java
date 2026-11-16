/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		int [] array1=new int[1001];
		int x=0;
		while(x<array1.length)
		{
			array1[x]=(x+1)*3;
			x++;
		}
		x=0;
		while(x<array1.length)
		{
			System.out.print(array1[x] + ", ");
			x++;
		}
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
		int [] array2=new int[1001];
		x=0;
		while(x<array2.length)
		{
			array2[x]=1000-x;
			x++;
		}
		x=0;
		while(x<array2.length)
		{
			System.out.print(array2[x] + ", ");
			x++;
		}
		

		 
	}
}
