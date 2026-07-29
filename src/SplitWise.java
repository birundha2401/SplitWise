public class SplitWise {
    public static void main(String[] args){
        System.out.println("===== Splitwise Console ====");
        System.out.println("Track shared expenses with friends.");
        System.out.println();
        System.out.println("Read. More features coming in the next lessons.");
        String payerName="Riya";
        double totalAmount=500.0;
        int numfriends=3;
        double perPersonShare=totalAmount/numfriends;
        String expenseLine=payerName + " paid₹" + totalAmount;
        String shareLine="Each person pays:" +perPersonShare;
        System.out.println(expenseLine);
        System.out.println(shareLine);



    }
}
