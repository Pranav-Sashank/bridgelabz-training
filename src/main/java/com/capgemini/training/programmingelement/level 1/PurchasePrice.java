import java.util.Scanner;

public class PurchasePrice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double unitPrice = input.nextDouble();
        int quantity = input.nextInt();

        double totalPrice = unitPrice * quantity;
        System.out.printf("The total purchase price is INR %s if the quantity is %s and unit price is INR %s%n",
                totalPrice, quantity, unitPrice);
    }
}
