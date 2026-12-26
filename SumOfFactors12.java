// Print all factors and their sum of a given number 
import java.util.Scanner;

class SumOfFactors12
{
  
  public static void main(String a[])
  {
   Scanner sc = new Scanner(System.in);
   System.out.print("Enter your number : ") ; 
   int number = sc.nextInt();
   int i = 1;
   int sum = 0;
  System.out.println("The factors of given number are :");
  while(i<=number/2)
   {
      if (number%i == 0 )
      {
        System.out.print(i +",");
        sum+=i;
      }
      i++;
   }
  System.out.println(number);
  System.out.println("The sum of the factors of the given number is: "+(sum+number));
  }

}