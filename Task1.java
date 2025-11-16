import java.util.Scanner;
	public class Task1{
	public static void main (String[]args){
	Scanner sc=new Scanner(System.in);
	System.out.println("enter your choice (0 for scissor,1for rock,2for paper)");
	int userchoice=sc.nextInt();
	int computerchoice=(int)(Math.random()*3);
	System.out.println("Computer chose:"+ computerchoice);
	System.out.println("You chose:"+userchoice);
	if(userchoice==computerchoice){
	System.out.println("it's a draw");}
	else if ((userchoice==0 &&computerchoice==2)||(userchoice==1 &&computerchoice==0)||(userchoice==2 &&computerchoice==1)){
	System.out.println("you win");}
	else{
	System.out.println("computer wins");}}}
	

	