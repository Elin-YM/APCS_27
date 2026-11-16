/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int [] random=new int[(int)(Math.random()*150+51)];
		System.out.println("Length: " + random.length);
		int max=0;
		int min=1000;
		double average=0.0;
		for (int x=0; x<random.length; x++)
		{
			random[x]=(int)(Math.random()*100+1);
		}
		for (int x=0; x<random.length; x++)
		{
			if (random[x]>max)
			{
				max=random[x];
			}
			else if (random[x]<min)
			{
				min=random[x];
			}
			average+=random[x];
		}
		System.out.println("Max: " +max);
		System.out.println("Min: " +min);
		average=average/random.length;
		System.out.println("Average: " + average);  



		
	}
}
