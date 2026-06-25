package dsa;

import model.Candidate;

public class SortingAlgorithms {

    // Merge Sort based on vote count
    public void mergeSort(Candidate[] arr, int[] voteCount,
                          int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            mergeSort(arr, voteCount, left, mid);
            mergeSort(arr, voteCount, mid + 1, right);

            merge(arr, voteCount, left, mid, right);
        }
    }

    private void merge(Candidate[] arr,
                       int[] voteCount,
                       int left,
                       int mid,
                       int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        Candidate[] L = new Candidate[n1];
        Candidate[] R = new Candidate[n2];

        int[] LVotes = new int[n1];
        int[] RVotes = new int[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
            LVotes[i] = voteCount[left + i];
        }

        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
            RVotes[j] = voteCount[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {

            if (LVotes[i] >= RVotes[j]) {

                arr[k] = L[i];
                voteCount[k] = LVotes[i];
                i++;

            } else {

                arr[k] = R[j];
                voteCount[k] = RVotes[j];
                j++;
            }

            k++;
        }

        while (i < n1) {

            arr[k] = L[i];
            voteCount[k] = LVotes[i];
            i++;
            k++;
        }

        while (j < n2) {

            arr[k] = R[j];
            voteCount[k] = RVotes[j];
            j++;
            k++;
        }
    }

    // Quick Sort for integer analytics data
    public void quickSort(int[] arr, int low, int high) {

        if (low < high) {

            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int partition(int[] arr,
                          int low,
                          int high) {

        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] <= pivot) {

                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}