import java.util.ArrayList;

public class AVLTree {

    private AVLNode root;

    // Constructor
    public AVLTree() {
        root = null;
    }

    //================ HEIGHT =================//

    private int height(AVLNode node) {

        if (node == null)
            return 0;

        return node.height;
    }

    //================ BALANCE FACTOR =================//

    private int getBalance(AVLNode node) {

        if (node == null)
            return 0;

        return height(node.left) - height(node.right);
    }

    //================ RIGHT ROTATION =================//

    private AVLNode rightRotate(AVLNode y) {

        AVLNode x = y.left;
        AVLNode T2 = x.right;

        // Rotation
        x.right = y;
        y.left = T2;

        // Update Heights
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    //================ LEFT ROTATION =================//

    private AVLNode leftRotate(AVLNode x) {

        AVLNode y = x.right;
        AVLNode T2 = y.left;

        // Rotation
        y.left = x;
        x.right = T2;

        // Update Heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    //================ INSERT =================//

    private AVLNode insert(AVLNode node, Athlete athlete) {

        // Normal BST Insert
        if (node == null)
            return new AVLNode(athlete);

        if (athlete.getAthleteId() < node.getAthlete().getAthleteId()) {

            node.left = insert(node.left, athlete);

        } else if (athlete.getAthleteId() > node.getAthlete().getAthleteId()) {

            node.right = insert(node.right, athlete);

        } else {

            System.out.println("Duplicate Athlete ID is not allowed.");
            return node;
        }

        // Update Height
        node.height = 1 + Math.max(height(node.left),
                                   height(node.right));

        int balance = getBalance(node);

        // Left Left
        if (balance > 1 &&
                athlete.getAthleteId() <
                node.left.getAthlete().getAthleteId())
            return rightRotate(node);

        // Right Right
        if (balance < -1 &&
                athlete.getAthleteId() >
                node.right.getAthlete().getAthleteId())
            return leftRotate(node);

        // Left Right
        if (balance > 1 &&
                athlete.getAthleteId() >
                node.left.getAthlete().getAthleteId()) {

            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left
        if (balance < -1 &&
                athlete.getAthleteId() <
                node.right.getAthlete().getAthleteId()) {

            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Public Insert Method
    public void addAthlete(int athleteId,
                           String name,
                           int age,
                           String gender,
                           String sport,
                           String team,
                           int matchesPlayed,
                           int score) {

        Athlete athlete = new Athlete(
                athleteId,
                name,
                age,
                gender,
                sport,
                team,
                matchesPlayed,
                score
        );

        root = insert(root, athlete);

        System.out.println("\nAthlete Added Successfully.");
    }

    //================ SEARCH =================//

    private AVLNode search(AVLNode node, int athleteId) {

        if (node == null)
            return null;

        if (athleteId == node.getAthlete().getAthleteId())
            return node;

        if (athleteId < node.getAthlete().getAthleteId())
            return search(node.left, athleteId);

        return search(node.right, athleteId);
    }

    public Athlete searchAthlete(int athleteId) {

        AVLNode node = search(root, athleteId);

        if (node == null)
            return null;

        return node.getAthlete();
    }    //================ MINIMUM VALUE NODE =================//

    private AVLNode minValueNode(AVLNode node) {

        AVLNode current = node;

        while (current.left != null)
            current = current.left;

        return current;
    }

    //================ DELETE =================//

    private AVLNode delete(AVLNode node, int athleteId) {

        if (node == null)
            return null;

        if (athleteId < node.getAthlete().getAthleteId()) {

            node.left = delete(node.left, athleteId);

        } else if (athleteId > node.getAthlete().getAthleteId()) {

            node.right = delete(node.right, athleteId);

        } else {

            // Node with one child or no child
            if (node.left == null || node.right == null) {

                AVLNode temp;

                if (node.left != null)
                    temp = node.left;
                else
                    temp = node.right;

                if (temp == null) {

                    node = null;

                } else {

                    node = temp;
                }

            } else {

                AVLNode temp = minValueNode(node.right);

                node.setAthlete(temp.getAthlete());

                node.right = delete(
                        node.right,
                        temp.getAthlete().getAthleteId()
                );
            }
        }

        if (node == null)
            return null;

        node.height = Math.max(
                height(node.left),
                height(node.right)
        ) + 1;

        int balance = getBalance(node);

        // Left Left
        if (balance > 1 &&
                getBalance(node.left) >= 0)
            return rightRotate(node);

        // Left Right
        if (balance > 1 &&
                getBalance(node.left) < 0) {

            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Right
        if (balance < -1 &&
                getBalance(node.right) <= 0)
            return leftRotate(node);

        // Right Left
        if (balance < -1 &&
                getBalance(node.right) > 0) {

            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Public Delete Method

    public void deleteAthlete(int athleteId) {

        if (searchAthlete(athleteId) == null) {

            System.out.println("\nAthlete Not Found.");
            return;
        }

        root = delete(root, athleteId);

        System.out.println("\nAthlete Deleted Successfully.");
    }

    //================ UPDATE ATHLETE =================//

    public void updateAthlete(int athleteId,
                              String team,
                              int matchesPlayed,
                              int score) {

        Athlete athlete = searchAthlete(athleteId);

        if (athlete == null) {

            System.out.println("\nAthlete Not Found.");
            return;
        }

        athlete.setTeam(team);
        athlete.setMatchesPlayed(matchesPlayed);
        athlete.setScore(score);

        System.out.println("\nAthlete Updated Successfully.");
    }

    //================ DISPLAY =================//

    private void inorder(AVLNode node) {

        if (node == null)
            return;

        inorder(node.left);

        node.getAthlete().display();

        inorder(node.right);
    }

    public void displayAthletes() {

        if (root == null) {

            System.out.println("\nNo Athlete Records Found.");
            return;
        }

        System.out.println("\n========== ATHLETE RECORDS ==========");

        inorder(root);
    }    //================ STORE ATHLETES =================//

    private void storeAthletes(AVLNode node,
                               ArrayList<Athlete> athleteList) {

        if (node == null)
            return;

        storeAthletes(node.left, athleteList);

        athleteList.add(node.getAthlete());

        storeAthletes(node.right, athleteList);
    }

    public ArrayList<Athlete> getAthletes() {

        ArrayList<Athlete> athleteList = new ArrayList<>();

        storeAthletes(root, athleteList);

        return athleteList;
    }

    //================ STORE SCORES =================//

    private void storeScores(AVLNode node,
                             ArrayList<Integer> scoreList) {

        if (node == null)
            return;

        storeScores(node.left, scoreList);

        scoreList.add(node.getAthlete().getScore());

        storeScores(node.right, scoreList);
    }

    public ArrayList<Integer> getScores() {

        ArrayList<Integer> scoreList = new ArrayList<>();

        storeScores(root, scoreList);

        return scoreList;
    }

    //================ LEVEL ORDER DISPLAY =================//

    public void levelOrder() {

        if (root == null) {

            System.out.println("\nNo Athlete Records.");
            return;
        }

        java.util.Queue<AVLNode> queue =
                new java.util.LinkedList<>();

        queue.offer(root);

        System.out.println("\n========== LEVEL ORDER ==========");

        while (!queue.isEmpty()) {

            AVLNode current = queue.poll();

            current.getAthlete().display();

            if (current.left != null)
                queue.offer(current.left);

            if (current.right != null)
                queue.offer(current.right);
        }
    }

    //================ TOTAL ATHLETES =================//

    private int countNodes(AVLNode node) {

        if (node == null)
            return 0;

        return 1 +
                countNodes(node.left) +
                countNodes(node.right);
    }

    public int totalAthletes() {

        return countNodes(root);
    }

    //================ TREE HEIGHT =================//

    public int treeHeight() {

        return height(root);
    }

    //================ GET ROOT =================//

    public AVLNode getRoot() {

        return root;
    }

}