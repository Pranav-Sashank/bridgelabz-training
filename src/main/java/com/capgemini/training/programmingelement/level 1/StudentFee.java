import java.util.Scanner;

public class StudentFee {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double fee = input.nextDouble();
        double discountPercent = input.nextDouble();

        double discount = fee * discountPercent / 100;
        double finalFee = fee - discount;
        System.out.printf("The discount amount is INR %s and final discounted fee is INR %s%n",
                discount, finalFee);
    }
}
