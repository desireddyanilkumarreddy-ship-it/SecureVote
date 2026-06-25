package util;

public class MenuUtil {

    public static void displayMenu() {

        System.out.println("\n======================");
        System.out.println("      SECUREVOTE");
        System.out.println("======================");
        System.out.println("1. Display Voters");
        System.out.println("2. Display Candidates");
        System.out.println("3. Display Votes");
        System.out.println("4. Search Voter");
        System.out.println("5. Count Votes");
        System.out.println("6. Exit");
        System.out.println("======================");
    }

    public static void displayExitMessage() {

        System.out.println("\nThank You For Using SecureVote!");
    }

    public static void displayInvalidChoice() {

        System.out.println("\nInvalid Choice! Please Try Again.");
    }
}