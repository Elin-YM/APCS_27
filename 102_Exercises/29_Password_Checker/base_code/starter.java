import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */

        int Strength1=0;
        int Strength2=0;
        int Strength3=0;
        int Strength0=0;
		for (String pass: passwords)
        {
            if (pass.length()>=8&&(pass.contains("!")||pass.contains("@")||pass.contains("#")||pass.contains("$")||pass.contains("%")||pass.contains("^")||pass.contains("*")))
            {
                Strength3++;
            }
            else if (pass.contains("!")||pass.contains("@")||pass.contains("#")||pass.contains("$")||pass.contains("%")||pass.contains("^")||pass.contains("*"))
            {
                Strength2++;
            }
            else if (pass.length()>=8)
            {
                Strength1++;
            }
            else
            {
                Strength0++;
            }
        }
        System.out.println("Strength 1 (8 or more characters): " + Strength1);
        System.out.println("Strength 2 (special symbols): " + Strength2);
        System.out.println("Strength 3 (over 8 characters & special symbols): " + Strength3);
        System.out.println("No Strength: " + Strength0);


		
	}
}
