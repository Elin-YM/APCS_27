/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void toStringArray(int [] array)
	{
		for (int i = 0; i<array.length; i++)
		{
			System.out.println(array[i]);
		}
	}
	public static int getArrayAverage( int [] array)
	{
		int total=0;
		for (int i=0; i<array.length; i++)
		{
			total+=array[i];
		}
		return total/array.length;
	}
	public static int getArrayMax(int [] array)
	{
		int max=0;
		for (int i=0; i<array.length; i++)
		{
			if (array[i]>max)
			{
				max=array[i];
			}
		}
		return max;
	} 
	public static int getArrayMin(int [] array)
	{
		int min=array[0];
		for (int i=0; i<array.length; i++)
		{
			if (array[i]<min)
			{
				min=array[i];
			}
		}
		return min;
	} 
	public static void main(String args[]) {
		int [] array=new int [1000];
		for (int i=0; i<array.length; i++)
		{
			array[i]=(int)(Math.random()*100+1);
		}
		toStringArray(array);
		System.out.println("The maximum of 1000 random numbers is: " + getArrayMax(array));
		System.out.println("The minimum of 1000 random numbers is: " + getArrayMin(array));
		System.out.println("The average of 1000 numbers is: " + getArrayAverage(array));


		
	}
}
