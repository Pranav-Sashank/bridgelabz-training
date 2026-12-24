import java.util.Scanner;

public class FriendComparison {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int amarAge = input.nextInt();
        int akbarAge = input.nextInt();
        int anthonyAge = input.nextInt();
        double amarHeight = input.nextDouble();
        double akbarHeight = input.nextDouble();
        double anthonyHeight = input.nextDouble();

        int youngest = Math.min(amarAge, Math.min(akbarAge, anthonyAge));
        double tallest = Math.max(amarHeight, Math.max(akbarHeight, anthonyHeight));
        if (amarAge == youngest) {
            System.out.println("Youngest: Amar");
        }
        if (akbarAge == youngest) {
            System.out.println("Youngest: Akbar");
        }
        if (anthonyAge == youngest) {
            System.out.println("Youngest: Anthony");
        }
        if (amarHeight == tallest) {
            System.out.println("Tallest: Amar");
        }
        if (akbarHeight == tallest) {
            System.out.println("Tallest: Akbar");
        }
        if (anthonyHeight == tallest) {
            System.out.println("Tallest: Anthony");
        }
    }
}
