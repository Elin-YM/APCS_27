/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a sentence");
		String s=sc.nextLine();
		System.out.println("Original: " + s);
		int words=0;
		for (int i=0; i<s.length(); i++)
		{
			if (s.indexOf(" ")==i)
			{
				words++;
			}
		}
		int prevWord=0;
		for (int i=0; i<words; i++)
		{
			
		}


		
	}
}
