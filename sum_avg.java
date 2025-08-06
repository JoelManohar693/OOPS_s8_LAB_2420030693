package Lab1;

public class sum_avg {

 public static void main(String[] args) {
  // TODO Auto-generated method stub
  int[] num = {10,20,30,40,50};
  
  int sum =0;
  double average;
  
  for(int i=0;i<num.length;i++) {
   sum = sum + num[i];
  }
  average = sum/(double)num.length;
  
  System.out.println("Sum =" +sum);
  System.out.println("Average = " + average);
 }

}