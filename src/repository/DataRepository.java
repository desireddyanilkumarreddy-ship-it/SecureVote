package repository;

import java.util.List;
import model.Election;
import model.ElectionNetwork;
import model.Turnout;

import model.Candidate;
import model.Vote;
import model.Voter;

public class DataRepository {

    private List<Voter> voters;
    private List<Candidate> candidates;
    private List<Vote> votes;
    
    private List<Election> elections;
    private List<ElectionNetwork> network;
    private List<Turnout> turnout;
    
    public DataRepository() {

        CsvDataLoader loader = new CsvDataLoader();

        voters = loader.loadVoters("src/voters.csv");
        candidates = loader.loadCandidates("src/candidates.csv");
        votes = loader.loadVotes("src/votes.csv");
        
        elections =
        		loader.loadElections(
        		        "src/elections.csv");

        		network =
        		loader.loadElectionNetwork(
        		        "src/election_network.csv");

        		turnout =
        		loader.loadTurnout(
        		        "src/turnout.csv");
    }

    public List<Voter> getVoters() {
        return voters;
    }

    public List<Candidate> getCandidates() {
        return candidates;
    }

    public List<Vote> getVotes() {
        return votes;
    }
    
    public List<Election> getElections() {
        return elections;
    }

    public List<ElectionNetwork>
    getNetwork() {
        return network;
    }

    public List<Turnout> getTurnout() {
        return turnout;
    }
}