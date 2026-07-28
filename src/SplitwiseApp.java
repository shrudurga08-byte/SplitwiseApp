public class SplitwiseApp {
    public static void main(String[] args) {
        // Welcome message
        System.out.println("=== Splitwise Console ===");
        System.out.println("Track shared expenses with friends.");
        System.out.println();
        System.out.println("Ready. More features coming in the next lessons.");
        // Variables
        String payerName = "Riya";
        double totalAmount = 500.0;
        int numFriends = 3;
        // Calculate share
        double sharePerPerson = totalAmount / numFriends;
        // Print variables
        System.out.println(payerName);
        System.out.println(totalAmount);
        System.out.println(numFriends);
        System.out.println(sharePerPerson);
    }
}