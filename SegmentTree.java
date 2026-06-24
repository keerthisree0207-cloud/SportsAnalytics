public class SegmentTree {

    private int[] tree;
    private int n;

    // Constructor
    public SegmentTree(int[] data) {
        n = data.length;
        tree = new int[2 * n];
        build(data);
    }

    // Build Tree
    private void build(int[] data) {

        for (int i = 0; i < n; i++) {
            tree[n + i] = data[i];
        }

        for (int i = n - 1; i > 0; i--) {
            tree[i] = tree[i * 2] + tree[i * 2 + 1];
        }
    }

    // Range Sum Query [left, right)
    public int rangeQuery(int left, int right) {

        int sum = 0;

        left += n;
        right += n;

        while (left < right) {

            if ((left & 1) == 1)
                sum += tree[left++];

            if ((right & 1) == 1)
                sum += tree[--right];

            left /= 2;
            right /= 2;
        }

        return sum;
    }

    // Update an index
    public void update(int index, int value) {

        index += n;
        tree[index] = value;

        while (index > 1) {
            index /= 2;
            tree[index] = tree[index * 2] + tree[index * 2 + 1];
        }
    }

    public void displayTree() {

        System.out.println("\\nSegment Tree:");

        for (int value : tree) {
            System.out.print(value + " ");
        }

        System.out.println();
    }
}
