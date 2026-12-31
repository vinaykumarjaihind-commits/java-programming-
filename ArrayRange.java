import java.util.Scanner;
public class ArrayRange{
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
int min=arr[0];
int max=arr[0];
System.out.println("PRINTING THE MAX AND MIN ELEMET VALUE");
for(int i=0;i<n;i++)
{
if(arr[i]<min)
{
min=arr[i];
}
if(arr[i]>max)
{
max=arr[i];
}
}
System.out.println("THE MINIMUM ELEMENT IS " + min);
System.out.println("THE MINIMUM ELEMENT IS " + max);
sc.close();
}
}
