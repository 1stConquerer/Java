//print table of first 10 no. using while loop  


class Wloop4 {

    public static void main(String a[])
    {  int i = 1;
       
        while(i<11)
        { System.out.println("Table of " + i +"=" );
             int j = 1;
            while(j<11)
            {   
                System.out.println(i + "*" + j +" = " +i*j);
                j++;
            }
            i++;
            System.out.println("\n");
        }
    }
}