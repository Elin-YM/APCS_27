/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		int [] array = new int[20];
		System.out.println("----------------------------");
		System.out.println("These are the 20 numbers");
		for(int x=0; x<array.length; x++)
		{
			array[x]=(int)(Math.random()*10+1);
			System.out.print(array[x] + " ");
		}
		System.out.println();
		System.out.println("----------------------------");

		int num=(int)(Math.random()*10+1);
		System.out.println("The random number to look for is " + num);
		int dupes=0;
		for (int y=0; y<array.length; y++)
		{
			if (array[y]==num)
			{
				System.out.println("Duplicate found at index " + y);
				dupes++;
			}
		}
		System.out.println("Total number of duplicates for " + num + " is " + dupes);
		System.out.println("----------------------------");
		int prev=array[0];
		System.out.println("Looking for two in a row: ");
		for (int i=1; i<array.length; i++)
		{
			if(array[i]==prev)
			{
				System.out.println("Two in a row found at indexes " + (i-1) + " and " + i + ". The number is " + array[i]);
			}
			prev=array[i];
		}
	}
}
