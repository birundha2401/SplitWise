import java.util.Scanner;
public class SplitWise {
    public static void main(String[] args) {
        System.out.println("===== Splitwise Console ====");
        System.out.println("Track shared expenses with friends.");
        System.out.println();
        System.out.println("Read. More features coming in the next lessons.");
        boolean running = true;
        Scanner input = new Scanner(System.in);
        while (running) {
            System.out.println("==== Menu ====");
            System.out.println("1.Record expense");
            System.out.println("0.Quit");
            System.out.print("Choice:");
            int choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1 -> {
                    System.out.println("Who paid?");
                    String payerName = input.nextLine();
                    System.out.println("Total amount (₹)?");
                    double totalAmount = input.nextDouble();
                    input.nextLine();
                    int numfriends = 3;
                    double perPersonShare = totalAmount / numfriends;
                    System.out.println();
                    System.out.println("Payer Name: " + payerName);
                    System.out.println("Total Amount: ₹" + totalAmount);
                    System.out.println("Number of Friends: " + numfriends);
                    System.out.println("Each Person Should Pay: ₹" + perPersonShare);
                    System.out.println();
                    break;
                }
                case 0 -> {

                    System.out.println("Thank you for using Splitwise Console!");
                    running = false;
                    break;
                }
                default -> {
                    System.out.println("Invalid choice! Please try again.");

                }
            }
        }

    }
}






