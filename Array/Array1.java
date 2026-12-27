import java.util.Scanner;
class Array1
{
  public static void main(String a[])
 {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter elements in array: ");
    int b[] = new int[5];
    for(int i=0;i<b.length ;i++)
       {
         b[i] = sc.nextInt();
       }
    for(int i=0;i<b.length ;i++)
       {
         System.out.print(b[i]+" ");
       }   
 }
}