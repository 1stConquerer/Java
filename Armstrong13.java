// check whether the given number is palindrome 
import java.util.Scanner;

class PalindromeNo9 
{
  
  public static void main(String a[])
  {
   Scanner sc = new Scanner(System.in);
   System.out.print("Enter total number of digits in your number : ") ; 
   int n = sc.nextInt();
   System.out.print("Enter your number : ") ; 
   int number = sc.nextInt();
   int Dnumber = number;
   int digit = 0;
   int sum = 0;

   while(Dnumber>0)
   {
    digit = Dnumber%10;
    sum+= Math.pow(digit,n);
    Dnumber= Dnumber/10;
    
   }
   if (number == sum )
   {
    System.out.println("The given number is an Armstrong number");
   }
   
   else
   {
     System.out.println("The given number is not an Armstrong number");
   }

  }

}