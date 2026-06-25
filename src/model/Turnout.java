package model;

public class Turnout {

    private String region;
    private int year;
    private double turnoutPercentage;

    public Turnout(
            String region,
            int year,
            double turnoutPercentage) {

        this.region = region;
        this.year = year;
        this.turnoutPercentage =
                turnoutPercentage;
    }

    @Override
    public String toString() {

        return region + " | "
                + year + " | "
                + turnoutPercentage + "%";
    }
}