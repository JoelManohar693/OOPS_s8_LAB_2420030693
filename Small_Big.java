package Lab1;

public class Small_Big {

 public static void main(String[] args) {
  // TODO Auto-generated method stub
      int[] num= {1,5,3,6,2,4,9,7,8,0};
      int small=num[0];
      int big=num[0];
      for(int i=1;i<num.length;i++) {
        if(num[i]<small) {
          small=num[i];
        }
        if(num[i]>big) {
          big=num[i];
        }
      }
      System.out.println("Smallest value:"+small);
      System.out.println("Biggest value:"+big);
 }

}