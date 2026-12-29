class Food
{
String name;
int price;
Food(String name, int price)
{
this.name=name;
this.price=price;
}
void display()
{
System.out.println(name + " - Rs. " + price);
}
}
class VegFood extends Food
{
VegFood(String name, int price)
{
super(name, price);
}
}
class User
{
public static void main(String args[])
{
Food f1=new Food("Chicken Pizza",200);
Food f2=new Food("Chicken Burger",100);
VegFood v1=new VegFood("Paneer Roll",80);
VegFood v2=new VegFood("Veg Momo",60);
Food f3=new Food("Chicken Momo",90);
VegFood v3=new VegFood("Veg Chowmin",50);
System.out.println("=== Sangita's Kitchen ===");
System.out.println("--- Menu ---");
System.out.println("Veg Items:");
v1.display();
v2.display();
v3.display();
System.out.println("Non Veg Items:");
f1.display();
f2.display();
f3.display();
System.out.println("--- Order ---");
System.out.println(f1.name + " x 1 = Rs. " + f1.price*1);
System.out.println(f2.name + " x 2 = Rs. " + f2.price*2);
System.out.println(v1.name + " x 4 = Rs. " + v1.price*4);
System.out.println(v2.name + " x 1 = Rs. " + v2.price*1);
System.out.println(f3.name + " x 1 = Rs. " + f3.price*1);
System.out.println(v3.name + " x 2 = Rs. " + v3.price*2);
int total=0;
total=total+f1.price*1;
total=total+f2.price*2;
total=total+v1.price*4;
total=total+v2.price*1;
total=total+f3.price*1;
total=total+v3.price*2;
System.out.println("Total Bill: Rs. " + total);
if(total>500)
{
int discount=total*10/100;
System.out.println("Discount: Rs. " + discount);
System.out.println("Pay: Rs. " + (total - discount));
}
if(total>900)
{
System.out.println("Free Cold Drink!");
System.out.println("Thank you, visit again!");
}
}
}