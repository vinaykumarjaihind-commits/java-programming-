import java.util.Scanner;
public class Threeandfivediv{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the number to check if it is divisible by 3 and 5 ");
int x=sc.nextInt();
if(x%3==0 && x%5==0)
{
System.out.println("the number is divisible by both 3 and 5 that is " + x);
}
else{
System.out.println("the number is not divisible by either 3 or 5");
}
sc.close();
}
}