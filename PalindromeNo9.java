// check whether the given number is palindrome 
import java.util.Scanner;

class PalindromeNo9 
{
  
  public static void main(String a[])
  {
   Scanner sc = new Scanner(System.in);
   System.out.print("Enter your number : ") ; 
   int number = sc.nextInt();
   int Dnumber = number;
   int digit = 0;
   int reverse = 0;

   while(Dnumber>0)
   {
    digit = Dnumber%10;
    Dnumber= Dnumber/10;
    reverse= (reverse*10) + digit;
   }
   if (number == reverse)
   {
    System.out.println("The given number is a palindrome number");
   }
   
   else
   {
     System.out.println("The given number is not a palindrome number");
   }

  }

}