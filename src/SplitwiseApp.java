import java.util.ArrayList;
import java.util.Scanner;

public class SplitwiseApp {

    // Add Friend Method
    public static void addFriend(Scanner input, ArrayList<Friend> friends) {
        System.out.print("Friend name: ");
        String friendName = input.nextLine();
        friends.add(new Friend(friendName));
        System.out.println("Added " + friendName + ".");
    }

    public static void main(String[] args) {

        System.out.println("=== Splitwise Console ===");
        System.out.println("Track shared expenses with friends.");
        System.out.println();
        System.out.println("Ready. More features coming in the next lessons.");

        Scanner input = new Scanner(System.in);
        ArrayList<Friend> friends = new ArrayList<>();

        while (true) {

            System.out.println("\n=== Menu ===");
            System.out.println("1. Record expense");
            System.out.println("2. Add friend");
            System.out.println("3. List friends");
            System.out.println("0. Quit");
            System.out.print("Choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1-> {

                    if (friends.isEmpty()) {
                        System.out.println("No friends yet. Add friends first (option 2).");
                        break;
                    } else {
                        System.out.print("Who paid? ");
                        String payerName = input.nextLine();

                        System.out.print("Total amount (₹)? ");
                        double totalAmount = input.nextDouble();
                        input.nextLine();

                        int numFriends = friends.size();

                        Expense expense = new Expense(payerName,totalAmount);
                        double perPersonShare = expense.getAmount() / numFriends;

                        System.out.printf("%s paid ₹%.2f%n",
                              expense.getPayerName(),
                              expense.getAmount());
                        System.out.printf("Each person pays: %.2f%n",
                                perPersonShare);
                    }
                }

                case 2 ->
                    addFriend(input, friends);

                case 3 -> {

                    if (friends.isEmpty()) {
                        System.out.println("No friends yet.");
                    } else {
                        System.out.println("Friends:");
                        for (Friend friend: friends) {
                            System.out.println("- " + friend.getName());
                        }
                    }
                }

                case 0->{
                    System.out.println("Goodbye!");
                    input.close();
                }


                default->
                    System.out.println("Invalid choice.");
            }
        }
    }
}