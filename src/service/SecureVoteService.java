package service;

import java.util.List;

import dsa.TreeAlgorithms;
import model.Candidate;
import model.Vote;
import model.Voter;
import repository.DataRepository;

public class SecureVoteService {

    private DataRepository repository;
    private TreeAlgorithms avlTree;

    public SecureVoteService() {

        repository = new DataRepository();

        avlTree = new TreeAlgorithms();

        buildAVLTree();
    }

    // ==========================
    // Build AVL Tree
    // ==========================

    private void buildAVLTree() {

        List<Voter> voters =
                repository.getVoters();

        for (Voter voter : voters) {

            avlTree.insert(voter);
        }
    }

    // ==========================
    // Search Voter
    // ==========================

    public void searchVoter(int voterId) {

        Voter voter =
                avlTree.search(voterId);

        if (voter != null) {

            System.out.println(
                    "\nVoter Found:");
            System.out.println(voter);

        } else {

            System.out.println(
                    "\nVoter Not Found");
        }
    }
    
    
 // ==========================
 // Search Candidate
 // ==========================

 public void searchCandidate(int candidateId) {

     List<Candidate> candidates =
             repository.getCandidates();

     boolean found = false;

     for (Candidate candidate : candidates) {

         if (candidate.getCandidateId() == candidateId) {

             System.out.println("\nCandidate Found");
             System.out.println(candidate);

             found = true;
             break;
         }
     }

     if (!found) {

         System.out.println("\nCandidate Not Found");
     }
 }

    // ==========================
    // Display Candidates
    // ==========================

    public void displayCandidates() {

        List<Candidate> candidates =
                repository.getCandidates();

        System.out.println(
                "\n===== Candidates =====");

        for (Candidate candidate :
                candidates) {

            System.out.println(candidate);
        }
    }

    // ==========================
    // Display Votes
    // ==========================

    public void displayVotes() {

        List<Vote> votes =
                repository.getVotes();

        System.out.println(
                "\n===== Votes =====");

        for (Vote vote : votes) {

            System.out.println(vote);
        }
    }

    // ==========================
    // Count Votes
    // ==========================

    public void countVotes() {

        List<Candidate> candidates = repository.getCandidates();
        List<Vote> votes = repository.getVotes();

        Candidate winner = null;
        int maxVotes = 0;

        System.out.println("\n========== COUNTING VOTES ==========");

        for (Candidate candidate : candidates) {

            int count = 0;

            for (Vote vote : votes) {

                if (vote.getCandidateId() == candidate.getCandidateId()) {
                    count++;
                }
            }

            System.out.printf("%-25s : %d Votes%n",
                    candidate.getName(), count);

            if (count > maxVotes) {
                maxVotes = count;
                winner = candidate;
            }
        }

        System.out.println("\n====================================");

        if (winner != null) {

            System.out.println("OVERALL WINNER");
            System.out.println("------------------------------------");
            System.out.println("Candidate : " + winner.getName());
            System.out.println("Party      : " + winner.getParty());
            System.out.println("Region     : " + winner.getRegion());
            System.out.println("Total Votes: " + maxVotes);
        }
    }
    
    
 // ==========================
 // Voter Turnout Statistics
 // ==========================

 public void displayTurnoutStatistics() {

     List<Voter> voters = repository.getVoters();
     List<Vote> votes = repository.getVotes();

     int totalRegistered = voters.size();

     int totalVotesCast = votes.size();

     int notVoted = totalRegistered - totalVotesCast;

     double turnoutPercentage =
             ((double) totalVotesCast / totalRegistered) * 100;

     System.out.println("\n========== VOTER TURNOUT ==========");

     System.out.println("Registered Voters : " + totalRegistered);

     System.out.println("Votes Cast        : " + totalVotesCast);

     System.out.println("Did Not Vote      : " + notVoted);

     System.out.printf("Turnout Percentage: %.2f%%\n",
             turnoutPercentage);

     System.out.println("===================================");
 }
 
 
//==========================
//Candidate Ranking
//==========================

public void displayCandidateRanking() {

  List<Candidate> candidates = repository.getCandidates();
  List<Vote> votes = repository.getVotes();

  int n = candidates.size();

  Candidate[] candidateArray = new Candidate[n];
  int[] voteCount = new int[n];

  // Store candidates and count votes
  for (int i = 0; i < n; i++) {

      candidateArray[i] = candidates.get(i);

      int count = 0;

      for (Vote vote : votes) {

          if (vote.getCandidateId() ==
                  candidateArray[i].getCandidateId()) {

              count++;
          }
      }

      voteCount[i] = count;
  }

  // Bubble Sort (Descending Order)
  for (int i = 0; i < n - 1; i++) {

      for (int j = 0; j < n - i - 1; j++) {

          if (voteCount[j] < voteCount[j + 1]) {

              int tempVotes = voteCount[j];
              voteCount[j] = voteCount[j + 1];
              voteCount[j + 1] = tempVotes;

              Candidate tempCandidate = candidateArray[j];
              candidateArray[j] = candidateArray[j + 1];
              candidateArray[j + 1] = tempCandidate;
          }
      }
  }

  System.out.println("\n========== CANDIDATE RANKING ==========");

  System.out.printf("%-6s %-25s %-10s %-20s%n",
          "Rank", "Candidate", "Votes", "Party");

  System.out.println("---------------------------------------------------------------");

  for (int i = 0; i < n; i++) {

      System.out.printf("%-6d %-25s %-10d %-20s%n",
              (i + 1),
              candidateArray[i].getName(),
              voteCount[i],
              candidateArray[i].getParty());
  }

  System.out.println("===============================================================");
}
    
    
    public void displayRegionWiseResults() {

        List<Candidate> candidates = repository.getCandidates();
        List<Vote> votes = repository.getVotes();

        String[] regions = {"North", "South", "East", "West"};

        System.out.println("\n========== REGION WISE RESULTS ==========");

        for (String region : regions) {

            System.out.println("\nRegion : " + region);
            System.out.println("----------------------------------------");

            Candidate regionWinner = null;
            int maxVotes = 0;

            for (Candidate candidate : candidates) {

                if (candidate.getRegion().equalsIgnoreCase(region)) {

                    int count = 0;

                    for (Vote vote : votes) {

                        if (vote.getCandidateId() == candidate.getCandidateId()) {
                            count++;
                        }
                    }

                    System.out.printf("%-25s : %d Votes%n",
                            candidate.getName(), count);

                    if (count > maxVotes) {
                        maxVotes = count;
                        regionWinner = candidate;
                    }
                }
            }

            if (regionWinner != null) {

                System.out.println("----------------------------------------");
                System.out.println("Region Winner : "
                        + regionWinner.getName()
                        + " ("
                        + maxVotes
                        + " Votes)");
            }
        }
    }
    
    // ==========================
    // Display Voters
    // ==========================

    public void displayVoters() {

        List<Voter> voters =
                repository.getVoters();

        System.out.println(
                "\n===== Voters =====");

        for (Voter voter : voters) {

            System.out.println(voter);
        }
    }
}