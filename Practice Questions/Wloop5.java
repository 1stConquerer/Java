//Calculate the sum of first N natural numbers.
import java.util.Scanner;


class Wloop1 {

    public static void main(String a[])
    {  
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter a positive integer (N) to calculate the sum of natural numbers from 1 to N: ");
      int n = sc.nextInt(); 
      int i = 1;
      int sum = 0;
        while(i<=n)
        {
            sum += i ;
            i++;
        }
        System.out.println("Sum of first "+ n +" natural numbers is =" + sum);
    }

}