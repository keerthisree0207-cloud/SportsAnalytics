import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GreedyDP {

    private AVLTree avlTree;

    public GreedyDP(AVLTree avlTree) {
        this.avlTree = avlTree;
    }

    // ---------------- Activity Selection ----------------
    public void activitySelection() {

        ArrayList<Athlete> athletes = new ArrayList<>(avlTree.getAthletes());

        if (athletes.isEmpty()) {
            System.out.println("No athlete records available.");
            return;
        }

        athletes.sort(Comparator.comparingInt(Athlete::getScore).reversed());

        System.out.println("\n===== ACTIVITY SELECTION =====");
        System.out.println("Selected athletes for tournament:");

        int limit = Math.min(5, athletes.size());

        for (int i = 0; i < limit; i++) {
            Athlete a = athletes.get(i);
            System.out.println((i + 1) + ". " + a.getName()
                    + " (" + a.getScore() + ")");
        }
    }

    // ---------------- Fractional Knapsack ----------------
    public void fractionalKnapsack() {

        ArrayList<Athlete> athletes = new ArrayList<>(avlTree.getAthletes());

        if (athletes.isEmpty()) {
            System.out.println("No athlete records available.");
            return;
        }

        athletes.sort(Comparator.comparingInt(Athlete::getScore).reversed());

        int capacity = 300;
        double total = 0;

        System.out.println("\n===== FRACTIONAL KNAPSACK =====");

        for (Athlete athlete : athletes) {

            int weight = 50;
            int value = athlete.getScore();

            if (capacity >= weight) {

                capacity -= weight;
                total += value;

                System.out.println("Selected : " + athlete.getName());

            } else {

                total += value * (capacity / (double) weight);

                System.out.println("Partially Selected : "
                        + athlete.getName());

                break;
            }
        }

        System.out.printf("Maximum Value = %.2f\n", total);
    }

    // ---------------- 0/1 Knapsack ----------------
    public void zeroOneKnapsack() {

        ArrayList<Athlete> athletes = new ArrayList<>(avlTree.getAthletes());

        if (athletes.isEmpty()) {
            System.out.println("No athlete records available.");
            return;
        }

        int n = athletes.size();
        int capacity = 300;

        int[] weight = new int[n];
        int[] value = new int[n];

        for (int i = 0; i < n; i++) {
            weight[i] = 50;
            value[i] = athletes.get(i).getScore();
        }

        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {

            for (int w = 1; w <= capacity; w++) {

                if (weight[i - 1] <= w) {

                    dp[i][w] = Math.max(
                            value[i - 1] + dp[i - 1][w - weight[i - 1]],
                            dp[i - 1][w]);

                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        System.out.println("\n===== 0/1 KNAPSACK =====");
        System.out.println("Maximum Team Score : "
                + dp[n][capacity]);
    }

    // ---------------- Longest Increasing Subsequence ----------------
    public void longestIncreasingSubsequence() {

        ArrayList<Athlete> athletes = new ArrayList<>(avlTree.getAthletes());

        if (athletes.isEmpty()) {
            System.out.println("No athlete records available.");
            return;
        }

        int n = athletes.size();

        int[] score = new int[n];

        for (int i = 0; i < n; i++)
            score[i] = athletes.get(i).getScore();

        int[] lis = new int[n];

        for (int i = 0; i < n; i++)
            lis[i] = 1;

        for (int i = 1; i < n; i++) {

            for (int j = 0; j < i; j++) {

                if (score[i] > score[j]
                        && lis[i] < lis[j] + 1) {

                    lis[i] = lis[j] + 1;
                }
            }
        }

        int answer = 0;

        for (int x : lis)
            answer = Math.max(answer, x);

        System.out.println("\n===== LONGEST INCREASING SUBSEQUENCE =====");
        System.out.println("LIS Length : " + answer);
    }
}
