package app;

import model.ExpenseLine;
import model.Friend;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Splitwise console application.
 */
public class SplitwiseApp {

    /**
     * Adds a friend to the friends list.
     *
     * @param input Scanner object
     * @param friends list of friends
     */
    public static void addFriend(Scanner input, ArrayList<Friend> friends) {
        System.out.print("Friend name: ");
        String friendName = input.nextLine();

        Friend friend = new Friend(friendName);
        friends.add(friend);

        System.out.println(FriendDisplay.addedMessage(friend));
    }

    /**
     * Starts the Splitwise application.
     *
     * @param args command-line arguments
     */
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

                case 1 -> {

                    if (friends.isEmpty()) {
                        System.out.println("No friends yet. Add friends first (option 2).");
                        break;
                    }

                    System.out.print("Who paid? ");
                    String payerName = input.nextLine();

                    System.out.print("Total amount (₹)? ");
                    double totalAmount = input.nextDouble();
                    input.nextLine();

                    ExpenseLine line = new ExpenseLine(payerName, totalAmount);

                    int numFriends = friends.size();
                    double perPersonShare = line.amount() / numFriends;

                    String expenseLine = "%s paid ₹%.2f".formatted(
                            line.payerName(),
                            line.amount());

                    String shareLine = "Each person pays: %.2f".formatted(
                            perPersonShare);

                    System.out.println(expenseLine);
                    System.out.println(shareLine);
                }

                case 2 -> addFriend(input, friends);

                case 3 -> {

                    if (friends.isEmpty()) {
                        System.out.println("No friends yet.");
                    } else {
                        System.out.println("Friends:");
                        for (Friend friend : friends) {
                            System.out.println(FriendDisplay.listLine(friend));
                        }
                    }
                }

                case 0 -> {
                    System.out.println("Goodbye!");
                    input.close();
                    return;
                }

                default -> System.out.println("Invalid choice.");
            }
        }
    }

    /**
     * Helper class to format friend messages.
     */
    private static class FriendDisplay {

        /**
         * Returns a formatted friend list entry.
         *
         * @param friend Friend object
         * @return formatted friend list line
         */
        static String listLine(Friend friend) {
            return "- %d: %s".formatted(friend.getId(), friend.getName());
        }

        /**
         * Returns a formatted add-friend message.
         *
         * @param friend Friend object
         * @return formatted add message
         */
        static String addedMessage(Friend friend) {
            return "Added %s (id %d).".formatted(friend.getName(), friend.getId());
        }
    }
}