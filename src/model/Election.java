package model;

public class Election {

    private String electionId;
    private String electionName;
    private int year;
    private String region;

    public Election(String electionId,
                    String electionName,
                    int year,
                    String region) {

        this.electionId = electionId;
        this.electionName = electionName;
        this.year = year;
        this.region = region;
    }

    public String getElectionId() {
        return electionId;
    }

    @Override
    public String toString() {

        return electionId + " | "
                + electionName + " | "
                + year + " | "
                + region;
    }
}