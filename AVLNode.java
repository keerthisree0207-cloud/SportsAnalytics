public class AVLNode {

    private Athlete athlete;

    // Package-private so AVLTree can access them directly
    AVLNode left;
    AVLNode right;
    int height;

    public AVLNode(Athlete athlete) {
        this.athlete = athlete;
        this.left = null;
        this.right = null;
        this.height = 1;
    }

    public Athlete getAthlete() {
        return athlete;
    }

    public void setAthlete(Athlete athlete) {
        this.athlete = athlete;
    }
}