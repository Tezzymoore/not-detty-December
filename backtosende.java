
import java.util.Scanner;

public class BackToSender {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int basicPay = 5000;
        int amount = 0;

        System.out.print("Enter number of deliveries: ");
        int delivery = input.nextInt();

        if (delivery < 0 || delivery > 100) {
            System.out.println("Invalid number of deliveries");
        }
        else if (delivery < 50) {
            amount = 160;
        }
        else if (delivery < 60) {
            amount = 200;
        }
        else if (delivery < 70) {
            amount = 250;
        }
        else {
            amount = 500;
        }

        if (delivery >= 0 && delivery <= 100) {
            int total = (delivery * amount) + basicPay;

            System.out.println("Your total salary is: " + total);
        }

        input.close();
    }
}
