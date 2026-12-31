import java.util.Scanner;
public class TargetFrequency{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the size of the array");
int n=sc.nextInt();
int arr[]=new int[n];
int count=0;for(int i=0;i<n;i++)
{
arr[i]=sc.nextInt();
}
System.out.println("PRINTING THE ARRAY ELEMENTS");
for(int i=0;i<n;i++)
{
System.out.println(arr[i]);
}
System.out.println("ENTER THE ELEMENT WHOSE FREQUENCY YOU WANT TO FIND ");
int target=sc.nextInt();
for(int i=0;i<n;i++)
{
if(arr[i]==target)
{
count+=1;
}
}
System.out.println("the frequency of the element " + target + " is " + count);
sc.close();
}
}
