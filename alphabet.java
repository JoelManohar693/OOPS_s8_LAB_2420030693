package Lab1;
import java.util.Scanner;

public class alphabet {

	public static void main(String[] args) {
	
			     Scanner scanner = new Scanner(System.in);
			     
			     System.out.print("Enter a character:");
			     char character = scanner.next().charAt(0);

			     if((character >='A' && character<='Z')||(character>='a' && character<='z')) {
			       System.out.println(character + " is an alphabet");
			     }
			    else {
			     System.out.println(character + " is not an alphabets");
			   }
			     
			   }
			 
			 }


