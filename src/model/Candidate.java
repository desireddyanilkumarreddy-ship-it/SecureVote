package model;

public class Candidate {

    private int candidateId;
    private String name;
    private String party;
    private String region;

    public Candidate(int candidateId, String name, String party, String region) {
        this.candidateId = candidateId;
        this.name = name;
        this.party = party;
        this.region = region;
    }

    public int getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    @Override
    public String toString() {
        return "Candidate{" +
                "candidateId=" + candidateId +
                ", name='" + name + '\'' +
                ", party='" + party + '\'' +
                ", region='" + region + '\'' +
                '}';
    }
}