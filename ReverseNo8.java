//Reverse the given number.
import java.util.Scanner;


class ReverseNo8 {

    public static void main(String a[])
    {  
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the number: ");
      int number = sc.nextInt(); 
      int Dnumber =number ;
      int reverse = 0;
      int digit = 0;
      while(Dnumber>0)
        {  
           digit = Dnumber % 10 ; 
           reverse = reverse * 10 + digit;
           Dnumber = Dnumber/10;
        }
        System.out.print("The reversed number of "+number+ " is: "+reverse );
        
    }

}