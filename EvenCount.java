import java.util.Scanner;
public class EvenCount{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the size of the array");
int n=sc.nextInt();
int arr[]=new int[n];
int count=0;
for(int i=0;i<n;i++)
{
arr[i]=sc.nextInt();
}
System.out.println("PRINTING THE ARRAY ELEMENTS");
for(int i=0;i<n;i++)
{
System.out.println(arr[i]);
}

System.out.println("PRINTING THE COUNT OF EVEN ELEMENTS");
for(int i=0;i<n;i++)
{
if(arr[i]%2==0)
{
count+=1;
}
}
System.out.println("the even elements count is " + count);
sc.close();
}
}
