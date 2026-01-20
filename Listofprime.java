// 2.Write a Java Program that prompts the user for an integer and then prints out all the prime numbers up to that Integer 

import java.util.Scanner;
class Listofprime
{
public static void main(String args[])
{
int n,count,i,j;
Scanner sc=new Scanner(System.in);
System.out.println("enter n value");
n=sc.nextInt();
for(i=2;i<=n;i++)
{
count=0;
for(j=1;j<=i;j++)
{
if(i%j==0)
count++;
}
if(count==2)
System.out.println(i);
}
}
}