import java.util.Scanner;
	public class Task3{
	public static void main (String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("enter a number");
	int number=sc.nextInt();
	if(number>0){
	System.out.println("the number is positive");
	 if (number%2==0)
	System.out.println("the number is even");
	 else (number%2!=0)
	System.out.println("the number is odd");}
	else if (number<0){
	System.out.println("the number is negative");}
	else {
	System.out.println("the number is zero");}
	}}
	
	