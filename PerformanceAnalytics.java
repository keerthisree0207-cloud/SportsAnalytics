import java.util.ArrayList;

public class PerformanceAnalytics {

    private AVLTree avlTree;

    // Constructor
    public PerformanceAnalytics(AVLTree avlTree) {
        this.avlTree = avlTree;
    }

    // Display complete analytics
    public void showAnalytics() {

        ArrayList<Integer> scoreList = avlTree.getScores();

        if (scoreList.isEmpty()) {
            System.out.println("\nNo athlete records available.");
            return;
        }

        int[] scores = new int[scoreList.size()];

        for (int i = 0; i < scoreList.size(); i++) {
            scores[i] = scoreList.get(i);
        }

        // Fenwick Tree
        FenwickTree fenwick = new FenwickTree(scores.length);

        for (int i = 0; i < scores.length; i++) {
            fenwick.update(i + 1, scores[i]);
        }

        // Segment Tree
        SegmentTree segment = new SegmentTree(scores);

        System.out.println("\n========== PERFORMANCE ANALYTICS ==========");

        int total = 0;
        int highest = scores[0];
        int lowest = scores[0];

        for (int i = 0; i < scores.length; i++) {

            System.out.println("Athlete " + (i + 1) +
                               " Score : " + scores[i]);

            total += scores[i];

            if (scores[i] > highest)
                highest = scores[i];

            if (scores[i] < lowest)
                lowest = scores[i];
        }

        double average = (double) total / scores.length;

        System.out.println("\nTotal Score (Fenwick Tree) : "
                + fenwick.totalScore());

        System.out.println("Range Sum (Segment Tree) : "
                + segment.rangeQuery(0, scores.length));

        System.out.printf("Average Score : %.2f\n", average);

        System.out.println("Highest Score : " + highest);

        System.out.println("Lowest Score : " + lowest);

        System.out.println("Number of Athletes : "
                + scores.length);

        System.out.println("\nFenwick Tree Structure");
        fenwick.displayTree();

        System.out.println("\nSegment Tree Structure");
        segment.displayTree();
    }

    // Range analysis using Segment Tree
    public void rangeAnalysis(int startIndex, int endIndex) {

        ArrayList<Integer> scoreList = avlTree.getScores();

        if (scoreList.isEmpty()) {
            System.out.println("\nNo athlete records available.");
            return;
        }

        int[] scores = new int[scoreList.size()];

        for (int i = 0; i < scoreList.size(); i++) {
            scores[i] = scoreList.get(i);
        }

        SegmentTree segment = new SegmentTree(scores);

        if (startIndex < 0 || endIndex > scores.length
                || startIndex >= endIndex) {

            System.out.println("\nInvalid Range.");
            return;
        }

        System.out.println("\nRange Sum = "
                + segment.rangeQuery(startIndex, endIndex));
    }
}
