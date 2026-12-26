/*
Pattern=
  *
 ***
*****
 ***
  *
*/

class PrintingPattern16
{

public static void main(String a[])
{
for(int i=1;i<=5;i+=2)
 {
   
   for(int j = 1; j<=5-i;j+=2)
   {
    System.out.print(" ");
   }
   for(int k = 1; k<=i;k++)
   {
    System.out.print("*");
   }
   System.out.println("");
 }
 for(int i=3;i>=1;i-=2)
 {
   
   for(int j = 0; j<=3-i;j+=2)
   {
    System.out.print(" ");
   }
   for(int k = 1; k<=i;k++)
   {
    System.out.print("*");
   }
   System.out.println("");
 }

}

} 
