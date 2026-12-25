//Count the number of digits of a given number.
import java.util.Scanner;


class CountND7 {

    public static void main(String a[])
    {  
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the number: ");
      int number = sc.nextInt(); 
      int Dnumber =number ;
      int count = 0;
        while(Dnumber>0)
        {
           Dnumber = Dnumber/10;
           count++;
        }
        System.out.println("total no. of digits in the number "+number+ " are: " + count);
    }

}