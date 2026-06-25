package main;

import java.util.Scanner;

import service.SecureVoteService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SecureVoteService service = new SecureVoteService();

        int choice;

        do {

            System.out.println("\n======================");
            System.out.println("      SECUREVOTE");
            System.out.println("======================");
            System.out.println("1. Display Voters");
            System.out.println("2. Display Candidates");
            System.out.println("3. Display Votes");
            System.out.println("4. Search Voter");
            System.out.println("5. Search Candidate");
            System.out.println("6. Region Wise Results");
            System.out.println("7. Count Votes & Declare Winner");
            System.out.println("8. Voter Turnout");
            System.out.println("9. Candidate Ranking");
            System.out.println("10. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    service.displayVoters();
                    break;

                case 2:
                    service.displayCandidates();
                    break;

                case 3:
                    service.displayVotes();
                    break;

                case 4:
                    System.out.print("Enter Voter ID: ");
                    int voterId = sc.nextInt();
                    service.searchVoter(voterId);
                    break;
                    
                case 5:

                    System.out.print("Enter Candidate ID : ");

                    int candidateId = sc.nextInt();

                    service.searchCandidate(candidateId);

                    break;

                case 6:
                    service.displayRegionWiseResults();
                    break;

                case 7:
                    service.countVotes();
                    break;

                case 8:

                    service.displayTurnoutStatistics();

                    break;

                case 9:

                    service.displayCandidateRanking();

                    break;

                case 10:

                    System.out.println("Thank You...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 10);

        sc.close();
    }
}