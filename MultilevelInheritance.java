// 6.write a java program to implement multiple inheritance
import java.util.*;

class Sub
{
public void submsg(){
  System.out.println("this is child class ");
}
}
class Inter extends Sub
{
 public void intermsg()
{
  System.out.println("this is inter  class");
}
}
class Super extends Inter
{
 public void supermsg()
{
 System.out.println("this is parent class");

}
}
class MultilevelInheritance
{
public static void main(String[]args)
{
  System.out.println("Multilevel inherited");
 Super obj=new Super();
 obj.supermsg();
 obj.submsg();
 obj.intermsg();
}
}