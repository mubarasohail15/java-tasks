import java.util.Scanner;
	public class Task5{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the weight of package");
	int weight=sc.nextInt();
	if(weight<=2 ){
	System.out.println("rate=$1.10");}
	else if((weight>2)&& (weight <= 6) ){
	System.out.println("rate=$2.20");}
	else if((weight>6)&& (weight <= 10) ){
	System.out.println("rate=$3.70");}
	else{
	System.out.println("rate=$3.80");}}}
	
