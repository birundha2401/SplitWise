import java.util.Scanner;
import java.util.ArrayList;
public class SplitWise {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String>friends=new ArrayList<>();
        System.out.println("===== Splitwise Console ====");
        System.out.println("Track shared expenses with friends.");
        System.out.println();
        System.out.println("Read. More features coming in the next lessons.");
        boolean running = true;

        while (running) {
            System.out.println("==== Menu ====");
            System.out.println("1.Record expense");
            System.out.println("2.Add friend");
            System.out.println("3.List friends");
            System.out.println("0.Quit");
            System.out.print("Choice:");
            int choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1 -> {
                    if (friends.isEmpty()) {
                        System.out.println("No friends yet. Add friends first (option 2).");
                    } else {
                        System.out.println("Who paid?");
                        String payerName = input.nextLine();
                        System.out.println("Total amount (₹)?");
                        double totalAmount = input.nextDouble();
                        input.nextLine();
                        int numfriends = friends.size();
                        double perPersonShare = totalAmount / numfriends;
                        System.out.println();
                        System.out.println("%s paid ₹%.2f".formatted(payerName, totalAmount));
                        System.out.println("Each person pays ₹%.2f".formatted(perPersonShare));
                    }
                }
                case 2 ->{
                    System.out.println("Enter friend name:");
                    String friendName=input.nextLine();
                    friends.add(friendName);
                    System.out.println(friendName+ "added successfully.");
                }
                case 3 ->{
                    if(friends.isEmpty()){
                        System.out.println("No friends yet.");
                    }
                    else{
                        System.out.println("Friends:");
                        for(String friend:friends){
                            System.out.println("-"+friend);
                        }
                    }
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
    public static void addFriend(Scanner input,ArrayList<String>friends){
        System.out.println("Enter frienf name:");
        String friendName = input.nextLine();
        friends.add(friendName);
        System.out.println(friendName + " added successfully.");
    }
}






