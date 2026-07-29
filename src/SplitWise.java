import java.util.Scanner;
public class SplitWise {
    public static void main(String[] args){
        System.out.println("===== Splitwise Console ====");
        System.out.println("Track shared expenses with friends.");
        System.out.println();
        System.out.println("Read. More features coming in the next lessons.");
        Scanner input = new Scanner(System.in);
        System.out.println("Who paid?");
        String payerName=input.nextLine();
        System.out.println("Total amount (₹)?");
        double totalAmount=input.nextDouble();
        int numfriends=3;
        double perPersonShare=totalAmount/numfriends;
        String expenseLine="%s paid ₹%.2f".formatted(payerName,totalAmount);
        String shareLine="Each person pays:%.2f".formatted(perPersonShare);
        System.out.println(expenseLine);
        System.out.println(shareLine);



    }
}
