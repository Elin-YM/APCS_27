/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {

	public static void main(String args[]) {
		String[] tvChars = {
			"Walter White", "Jesse Pinkman", "Saul Goodman", "Rick Grimes",
			"Eleven", "Michael Scott", "Dwight Schrute", "Jim Halpert",
			"Leslie Knope", "Ron Swanson", "Ted Lasso", "BoJack Horseman",
			"Homer Simpson", "Bart Simpson", "Peter Griffin", "Stewie Griffin",
			"Sheldon Cooper", "Geralt (Netflix)", "Wednesday Addams", "Joe Goldberg"
		};

		System.out.println("---------------------------------------------");
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars);
		printArray(tvChars);
		System.out.println("---------------------------------------------");

		
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars, 5);
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		
	}

	public static void printArray(String[] arr){
		for (int x=0; x<arr.length; x++)
		{
			System.out.print(arr[x]+ ", ");
		}
		System.out.println();

	}

	public static void leftShift(String [] tvChars){
		String first=tvChars[0];
		for (int x=0; x<tvChars.length-1; x++)
		{
			tvChars[x]=tvChars[x+1];
		}
		tvChars[tvChars.length-1]=first;
	}

	public static void leftShift(String [] tvChars, int num){
		for (int y=0; y<num; y++)
		{
			leftShift(arr);
		}
		
	}
}
