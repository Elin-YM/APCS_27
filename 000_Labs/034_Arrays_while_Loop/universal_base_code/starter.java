/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int [] random= new int[1000];
		int x=0;
		while(x<random.length)
		{
			random[x]=(int)(Math.random()*1001);
			System.out.println(random[x]);
			x++;
		}


		
	}
}
