import java.util.Scanner;
public class Palindrome {
   public static void main(String[]args){
      int num,reverse=0,temp;
      Scanner sc=new Scanner(System.in);
      System.out.println("enter a number");
      num=sc.nextInt();
      temp=num;
      while(temp>0){
         int digit=temp%10;
         reverse=reverse*10+digit;
         temp=temp/10;
      }
      if (num==reverse){
         System.out.println(num+ " is palindrome");
      }
      else{
         System.out.println(num+ " is not palindrome");
      }
      sc.close();
   }
}
