import java.util.Scanner;
public class Strong{
   public static void main (String []args){
      int num;
   Scanner sc = new Scanner(System.in);
   System.out.println("enter a num:");
   num = sc.nextInt();
   int temp = num;
   int sum = 0;
   while(num>0){
      int digit =num % 10;
      int fact = 1;
      for (int i=1;i<=digit;i++){
         fact=fact*i;
      }
      sum=sum+fact;
      num=num/10;
   }
   if(sum==temp){
      System.out.println(temp + " is Strong");
   }
   else{
      System.out.println(temp + " is  not strong");
      
   }
   sc.close();
}
   }
