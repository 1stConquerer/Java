/*
A
BCD
EFGHI
JKLMNOP
*/

class PrintingPattern18
{
public static void main(String a[])
{
  int count = 0;
for(int i=1; i<=7 ; i+=2)
{
 for(int j =65+count;j<65+i+count;j++)  
 {
   System.out.print((char)(j)); 
 }
 count+=i;      
 System.out.println("");
}
}
}