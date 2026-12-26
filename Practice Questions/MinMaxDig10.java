//Find the smallest and largest digit in a given number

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
   int max = 0 ;
   int min = 9 ;

   while(Dnumber>0)
   {
    digit = Dnumber%10;
    Dnumber= Dnumber/10;
    if (digit>max)
    {
        max = digit;

    }
    if(digit<min)
    {
        min = digit;
    }
   
   }
   System.out.println("The largest Digit in the given number is: "+max);
   System.out.println("The smallest Digit in the given number is: "+min);


  }

}