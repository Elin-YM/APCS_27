/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int [] random=new int[1000];
		for (int x=0;x<random.length;x++)
		{
			random[x]=(int)(Math.random()*101);
			System.out.println(random[x]);
		}


		
	}
}
