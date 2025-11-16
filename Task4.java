import java.util.Scanner;
	public class Task4{
	public static void main(String[] args){
	Scanner sc= new Scanner(System.in);
	System.out.println("enter years of service");
	int years=sc.nextInt();
	if (years<3){
	System.out.println("not eligible for a bonus");}
	else {
	System.out.println("enter the performance rating (1,2,3)");}
	int rating=sc.nextInt();
	if(rating==3){
	System.out.println("bonus:$10000");}
	else if(rating==2){
	System.out.println("bonus:$5000");}
	else if(rating==1){
	System.out.println("bonus:$2000");}
	else {
	System.out.println("invalid rating please enter 1 2 3");}}}
	