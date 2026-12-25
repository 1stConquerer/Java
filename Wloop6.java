//Find the sum of digits of a given number.
import java.util.Scanner;


class Wloop1 {

    public static void main(String a[])
    {  
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the number: ");
      int number = sc.nextInt(); 
      int Dnumber =number ; 
      int i = 1;
      int sum = 0;
      int digit = 0;
      
        while(i>0)
        {
            digit = Dnumber%10;
            sum += digit ;
            Dnumber = Dnumber/10;
            
            i++;
        }
        System.out.println("Sum of digits of  "+ number +" is = " + sum);
    }

}