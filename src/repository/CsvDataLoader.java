package repository;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Election;
import model.ElectionNetwork;
import model.Turnout;
import model.Candidate;
import model.Vote;
import model.Voter;

public class CsvDataLoader {

    public List<Voter> loadVoters(String filePath) {
        List<Voter> voters = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int voterId = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String region = data[3];

                voters.add(new Voter(voterId, name, age, region));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return voters;
    }

    public List<Candidate> loadCandidates(String filePath) {

        List<Candidate> candidates = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int candidateId = Integer.parseInt(data[0]);
                String name = data[1];
                String party = data[2];
                String region = data[3];

                candidates.add(
                        new Candidate(candidateId, name, party, region));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return candidates;
    }

    public List<Vote> loadVotes(String filePath) {

        List<Vote> votes = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int voteId = Integer.parseInt(data[0]);
                int voterId = Integer.parseInt(data[1]);
                int candidateId = Integer.parseInt(data[2]);
                int electionId = Integer.parseInt(data[3]);

                votes.add(new Vote(
                        voteId,
                        voterId,
                        candidateId,
                        electionId));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return votes;
    }
    
    public List<Election> loadElections(
            String filePath) {

        List<Election> elections =
                new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(filePath))) {

            String line;
            br.readLine();

            while ((line = br.readLine())
                    != null) {

                String[] data =
                        line.split(",");

                elections.add(
                        new Election(
                                data[0],
                                data[1],
                                Integer.parseInt(
                                        data[2]),
                                data[3]
                        ));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return elections;
    }
    
    public List<ElectionNetwork>
    loadElectionNetwork(
            String filePath) {

        List<ElectionNetwork> network =
                new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(filePath))) {

            String line;
            br.readLine();

            while ((line = br.readLine())
                    != null) {

                String[] data =
                        line.split(",");

                network.add(
                        new ElectionNetwork(
                                data[0],
                                data[1],
                                Integer.parseInt(
                                        data[2])
                        ));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return network;
    }
    
    public List<Turnout> loadTurnout(
            String filePath) {

        List<Turnout> turnout =
                new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(filePath))) {

            String line;
            br.readLine();

            while ((line = br.readLine())
                    != null) {

                String[] data =
                        line.split(",");

                turnout.add(
                        new Turnout(
                                data[0],
                                Integer.parseInt(
                                        data[1]),
                                Double.parseDouble(
                                        data[2])
                        ));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return turnout;
    }
    
}