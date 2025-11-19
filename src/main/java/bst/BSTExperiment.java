package bst;

import java.util.Random;

public class BSTExperiment {

    private static final int[] N_VALUES = {100, 1000, 10000};
    private static final int NUM_TRIALS = 10;
    private static final int K = 10000;

    public static void main(String[] args) {
        Random rand = new Random();

        for (int n : N_VALUES) {
            double totalHeight = 0.0;
            double totalAvgNodesPerFind = 0.0;

            for (int trial = 0; trial < NUM_TRIALS; trial++) {

                BST tree = new BST();
                int[] values = new int[n];

                for (int i = 0; i < n; i++) {
                    int value = 1 + rand.nextInt(K);
                    values[i] = value;
                    tree.insert(value);
                }

                long sumNodesVisited = 0;
                for (int v : values) {
                    sumNodesVisited += tree.findWithCount(v);
                }
                double avgNodesVisited = sumNodesVisited / (double) n;

                int height = tree.height();

                totalHeight += height;
                totalAvgNodesPerFind += avgNodesVisited;
            }

            double avgHeight = totalHeight / NUM_TRIALS;
            double avgNodesPerFind = totalAvgNodesPerFind / NUM_TRIALS;

            System.out.printf(
                    "N = %d, average height = %.2f, average nodes per find = %.2f%n",
                    n, avgHeight, avgNodesPerFind
            );
        }
    }
}
