package Lab1;
import java.util.Scanner;

public class perfect_numbers {
  

  public static void main(String[] args) {
    // TODO Auto-generated method stub
    Scanner scanner= new Scanner(System.in);
    System.out.print("Enter a number:");
    
    int number= scanner.nextInt();
  
  
    
    
    int sum=0;
    for(int i=1;i<number;i++) {
      if(number%i==0) {
        sum+=i;
      }
    }
        
    if( sum==number){
      System.out.print(number + " is a Perfect number");
      
    }
    else {
      System.out.print(number + " is not a Perfect number");
    }
  }

}