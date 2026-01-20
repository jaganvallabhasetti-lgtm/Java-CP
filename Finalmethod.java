class Parent
{
 final void student()
{
 System.out.println("this is parent");
}
}
class Child extends Parent
{
void student()
{
 System.out.println("this is child");
}
}
class Finalmethod
{
 public static void main(String args[])
{
  Child obj=new Child();
  obj.student();
}
}