import java.util.Scanner;
public class Amstrong {
   public static void main (String []args){
   int num,temp,original=0,len=0,sum=0;
   Scanner sc=new Scanner(System.in);
   num=sc.nextInt();
   temp=num;
   original=num;
   while(temp>0){
      int digit =temp%10;
      len++;
      temp=temp/10;
   }
   while(original>0){
      int digit=original%10;
      sum +=(int)Math.pow(digit,len);
      original=original/10;
   }
   if(num==sum){
      System.out.println(num + "is amstrong");
   }
   else{
      System.out.println(num + "is  not amstrong");
      
   }
   sc.close();
}
}