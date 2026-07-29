public class SplitWise {
    public static void main(String[] args){
        System.out.println("===== Splitwise Console ====");
        System.out.println("Track shared expenses with friends.");
        System.out.println();
        System.out.println("Read. More features coming in the next lessons.");
        String payerName="Riya";
        double totalAmount=500.0;
        int numfriends=3;
        System.out.println(payerName);
        System.out.println(totalAmount);
        System.out.println(numfriends);
        Double perPersonShare=totalAmount/numfriends;
        System.out.println(perPersonShare);
    }
}
