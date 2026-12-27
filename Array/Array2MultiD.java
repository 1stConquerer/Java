import java.util.Scanner;
class Array2MultiD
{
    public static void main(String a[])
    {
        Scanner sc = new Scanner(System.in);
        int arr[][] = new int[3][5];
        for(int i =0;i<arr.length;i++)
        {System.out.print("Enter 5 elements in row: "+(i+1)+" - ");
            for(int j = 0;j<arr[i].length;j++)
            {
                arr[i][j]=sc.nextInt();
            }
            System.out.println("");
        }
        System.out.println("Here is your wonderful 3 by 5 matirx or should I say array ,hehe - ");
          for(int i =0;i<arr.length;i++)
        {
            for(int j = 0;j<arr[i].length;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println("");
        }
    }
}