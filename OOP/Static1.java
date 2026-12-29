class Mobile
{
 static String type ;
 String brand;
 int price;
 public static void show(Mobile obj, String objname)
 {
    System.out.println("\nObject "+objname);
    System.out.println("type: "+type);
    System.out.println("brand: "+obj.brand);
    System.out.println("price: "+obj.price+"\n");
 }

}

public class Static1
{
    public static void main(String a[])
    {
        Mobile.type = "Smart Phone";
        Mobile m1 = new Mobile();
        m1.brand = "apple";
        m1.price = 100000;

        Mobile m2 = new Mobile();
        m2.brand = "Samsung";
        m2.price = 800000;

        Mobile.show(m1,"m1");
        Mobile.show(m2,"m2");
    }
}