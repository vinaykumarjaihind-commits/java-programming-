import java.util.Scanner;
public class Largest{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the first number");
int num1=sc.nextInt();
System.out.println("enter the second number");
int num2=sc.nextInt();
if(num1>num2)
{
System.out.println("the largest number is " + num1);
}
else if(num2>num1)
{
System.out.println("the largest number is " + num2);
}
else{
System.out.println("both the numbers are equal " + num1 );
}
sc.close();
}
}