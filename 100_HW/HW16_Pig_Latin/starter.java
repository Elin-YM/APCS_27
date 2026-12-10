/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.*;
class starter {
   public static String PigLatin(String word)
   {
      
      for (int i=1; i<word.length(); i++)
      {
         if (word.substring(i-1,i).equalsIgnoreCase("a")||word.substring(i-1,i).equalsIgnoreCase("e")||word.substring(i-1,i).equalsIgnoreCase("i")||word.substring(i-1,i).equalsIgnoreCase("o")||word.substring(i-1,i).equalsIgnoreCase("u"))
         { System.out.println(word.substring(i));
            word=word.substring(i)+"-"+word.substring(0,i)+"ay";
            break;
         }
      }
      return word;
   }
	public static void main(String args[]) {
      System.out.println("Please enter a sentence: ");
      Scanner sc=new Scanner(System.in);
      String sentence=sc.nextLine();
      System.out.println("Here's your sentence in Pig Latin!");
      while(sentence.indexOf(" ")!=-1)
      {
         int space=sentence.indexOf(" ");
         System.out.print(PigLatin(sentence.substring(0,space)));
         sentence=sentence.substring(space);
      }
      System.out.println(PigLatin(sentence));
		
	}
}
