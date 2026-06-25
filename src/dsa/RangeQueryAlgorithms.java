package dsa;

public class RangeQueryAlgorithms {

    // =========================
    // Fenwick Tree
    // =========================

    private int[] fenwickTree;
    private int size;

    public RangeQueryAlgorithms(int size) {
        this.size = size;
        fenwickTree = new int[size + 1];
    }

    public void updateFenwick(int index, int value) {

        while (index <= size) {
            fenwickTree[index] += value;
            index += index & (-index);
        }
    }

    public int queryFenwick(int index) {

        int sum = 0;

        while (index > 0) {
            sum += fenwickTree[index];
            index -= index & (-index);
        }

        return sum;
    }

    public int rangeSumFenwick(int left, int right) {
        return queryFenwick(right)
                - queryFenwick(left - 1);
    }

    // =========================
    // Segment Tree
    // =========================

    private int[] segmentTree;

    public void buildSegmentTree(int[] arr) {

        segmentTree = new int[4 * arr.length];
        build(arr, 1, 0, arr.length - 1);
    }

    private void build(int[] arr,
                       int node,
                       int start,
                       int end) {

        if (start == end) {

            segmentTree[node] = arr[start];

        } else {

            int mid = (start + end) / 2;

            build(arr, 2 * node, start, mid);

            build(arr,
                    2 * node + 1,
                    mid + 1,
                    end);

            segmentTree[node] =
                    segmentTree[2 * node]
                    + segmentTree[2 * node + 1];
        }
    }

    public int querySegmentTree(int node,
                                int start,
                                int end,
                                int left,
                                int right) {

        if (right < start || left > end)
            return 0;

        if (left <= start && end <= right)
            return segmentTree[node];

        int mid = (start + end) / 2;

        return querySegmentTree(
                2 * node,
                start,
                mid,
                left,
                right)
                +
                querySegmentTree(
                        2 * node + 1,
                        mid + 1,
                        end,
                        left,
                        right);
    }
}