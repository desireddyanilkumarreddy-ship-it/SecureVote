package model;

public class Voter {

    private int voterId;
    private String name;
    private int age;
    private String region;

    public Voter(int voterId, String name, int age, String region) {
        this.voterId = voterId;
        this.name = name;
        this.age = age;
        this.region = region;
    }

    public int getVoterId() {
        return voterId;
    }

    public void setVoterId(int voterId) {
        this.voterId = voterId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    @Override
    public String toString() {
        return "Voter{" +
                "voterId=" + voterId +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", region='" + region + '\'' +
                '}';
    }
}