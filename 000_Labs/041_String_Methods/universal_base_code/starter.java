/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a first name and a last name with a space in the middle");
		String name=sc.nextLine();
		int index=name.indexOf(" ");
		String lastName=name.substring(index+1, name.length());
		System.out.println("The last name is: " + lastName);


		
	}
}
