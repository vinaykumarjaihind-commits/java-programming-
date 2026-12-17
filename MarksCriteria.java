import java.util.Scanner;
public class MarksCriteria{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the marks of first subject");
double sub1=sc.nextDouble();
System.out.println("enter the marks of second subject");
double sub2=sc.nextDouble();
System.out.println("enter the marks of third subject");
double sub3=sc.nextDouble();
System.out.println("enter the marks of fourth subject");
double sub4=sc.nextDouble();
System.out.println("enter the marks of fifth subject");
double sub5=sc.nextDouble();
double total=sub1+sub2+sub3+sub4+sub5;
System.out.println("the total of all the five subjects is = "+ total);
double avg=(double)(total/5);
System.out.println("the percentage of the student is = " + avg);
if(avg>=90 && avg<=100)
{
System.out.println("the grade is O");
}
else if(avg>=80 && avg<=89)
{
System.out.println("the grade is A+");
}
else if(avg>=70 && avg<=79)
{
System.out.println("the grade is A");
}
else if(avg>=60 && avg<=69)
{
System.out.println("the grade is B+");
}
else if(avg>=50 && avg<=59)
{
System.out.println("the grade is B");
}
else if(avg>=40 && avg<=49)
{
System.out.println("the grade is C");
}
else{
System.out.println("the student needs improvement");
}
}
}

