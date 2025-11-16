import java.util.Scanner;
public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	int Price = 99;
 System.out.println("Enter the number of packages purchased: ");
        int packages = sc.nextInt();
        double discountRate;
        if( (packages<= 10)&&(packages>=19))
            discountRate = 0.20;
        else if ((packages<= 20)&&(packages>=49))
            discountRate = 0.30;
        else if ((packages<= 50)&&(packages>=99))
            discountRate = 0.40;
        else if (packages<= 100)
            discountRate = 0.50;
        else
            discountRate = 0.0;
	 double subtotal = packages * Price;
        double discount = subtotal * discountRate;
        double total = subtotal - discount;
	 System.out.println("Discount="+ discount);
        System.out.println("Total ="+total);

        
    }
}






