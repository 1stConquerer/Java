// check whether the given number is palindrome 
import java.util.Scanner;

class Prime11 
{
  
  public static void main(String a[])
  {
   Scanner sc = new Scanner(System.in);
   System.out.print("Enter your number : ") ; 
   int number = sc.nextInt();
   int count = 0 ;
   int i = 2;
  
  while(i<number/2)
   {
      if (number%i == 0 )
      count++;
      i++;
   }
   if (count == 0)
    {
    System.out.println("The given number is prime ");
    }
   else 
   {
    System.out.println("The given number is not prime ");
   }
  }

}