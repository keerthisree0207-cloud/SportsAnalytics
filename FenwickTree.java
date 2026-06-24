public class FenwickTree {

    private int[] tree;
    private int size;

    public FenwickTree(int size) {
        this.size = size;
        tree = new int[size + 1];
    }

    public void build(int[] scores) {
        for (int i = 0; i < scores.length; i++) {
            update(i + 1, scores[i]);
        }
    }

    public void update(int index, int value) {
        while (index <= size) {
            tree[index] += value;
            index += index & (-index);
        }
    }

    public int prefixSum(int index) {
        int sum = 0;
        while (index > 0) {
            sum += tree[index];
            index -= index & (-index);
        }
        return sum;
    }

    public int rangeSum(int left, int right) {
        return prefixSum(right) - prefixSum(left - 1);
    }

    public int totalScore() {
        return prefixSum(size);
    }

    public void displayTree() {
        System.out.println("\n========== FENWICK TREE ==========");
        for (int i = 1; i <= size; i++) {
            System.out.print(tree[i] + " ");
        }
        System.out.println();
    }
}
