package model;

public class ElectionNetwork {

    private String source;
    private String target;
    private int weight;

    public ElectionNetwork(
            String source,
            String target,
            int weight) {

        this.source = source;
        this.target = target;
        this.weight = weight;
    }

    @Override
    public String toString() {

        return source + " -> "
                + target
                + " (" + weight + ")";
    }
}