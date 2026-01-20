// my pack
package myinterface;

interface Interface1{
 public void message();
}
interface Interface2{
 public void display();
}
public class MyInterfacePackage implements Interface1,Interface2
{
 public void message(){
 System.out.println("unit-2 completed");
}
 public void display(){
 System.out.println("lab Programs completed");
}
}