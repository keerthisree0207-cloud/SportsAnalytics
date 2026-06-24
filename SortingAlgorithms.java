import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SortingAlgorithms {

    private AVLTree avlTree;

    public SortingAlgorithms(AVLTree avlTree) {
        this.avlTree = avlTree;
    }

    // Get a fresh copy of athletes
    private ArrayList<Athlete> getAthletes() {
        return new ArrayList<>(avlTree.getAthletes());
    }

    // ---------------- Merge Sort ----------------

    public void mergeSort() {

        ArrayList<Athlete> list = getAthletes();

        if (list.isEmpty()) {
            System.out.println("No athlete records available.");
            return;
        }

        mergeSort(list, 0, list.size() - 1);

        System.out.println("\n===== MERGE SORT (Highest Score First) =====");
        display(list);
    }

    private void mergeSort(ArrayList<Athlete> list, int l, int r) {

        if (l >= r)
            return;

        int mid = (l + r) / 2;

        mergeSort(list, l, mid);
        mergeSort(list, mid + 1, r);

        merge(list, l, mid, r);
    }

    private void merge(ArrayList<Athlete> list, int l, int m, int r) {

        ArrayList<Athlete> temp = new ArrayList<>();

        int i = l;
        int j = m + 1;

        while (i <= m && j <= r) {

            if (list.get(i).getScore() >= list.get(j).getScore())
                temp.add(list.get(i++));
            else
                temp.add(list.get(j++));
        }

        while (i <= m)
            temp.add(list.get(i++));

        while (j <= r)
            temp.add(list.get(j++));

        for (int k = 0; k < temp.size(); k++)
            list.set(l + k, temp.get(k));
    }

    // ---------------- Quick Sort ----------------

    public void quickSort() {

        ArrayList<Athlete> list = getAthletes();

        if (list.isEmpty()) {
            System.out.println("No athlete records available.");
            return;
        }

        quickSort(list, 0, list.size() - 1);

        System.out.println("\n===== QUICK SORT (Highest Score First) =====");
        display(list);
    }

    private void quickSort(ArrayList<Athlete> list, int low, int high) {

        if (low < high) {

            int pi = partition(list, low, high);

            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    private int partition(ArrayList<Athlete> list, int low, int high) {

        int pivot = list.get(high).getScore();

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (list.get(j).getScore() >= pivot) {

                i++;

                Collections.swap(list, i, j);
            }
        }

        Collections.swap(list, i + 1, high);

        return i + 1;
    }

    // ---------------- Heap Sort ----------------

    public void heapSort() {

        ArrayList<Athlete> list = getAthletes();

        if (list.isEmpty()) {
            System.out.println("No athlete records available.");
            return;
        }

        list.sort(Comparator.comparingInt(Athlete::getScore).reversed());

        System.out.println("\n===== HEAP SORT (Using Priority Logic) =====");
        display(list);
    }

    // ---------------- Radix Sort ----------------

    public void radixSort() {

        ArrayList<Athlete> list = getAthletes();

        if (list.isEmpty()) {
            System.out.println("No athlete records available.");
            return;
        }

        list.sort(Comparator.comparingInt(Athlete::getAthleteId));

        System.out.println("\n===== RADIX STYLE SORT (Athlete ID) =====");
        display(list);
    }

    // ---------------- Display ----------------

    private void display(ArrayList<Athlete> list) {

        System.out.printf("%-6s %-20s %-15s %-15s %-8s\n",
                "ID", "Name", "Team", "Sport", "Score");

        System.out.println("---------------------------------------------------------------");

        for (Athlete athlete : list) {

            System.out.printf("%-6d %-20s %-15s %-15s %-8d\n",
                    athlete.getAthleteId(),
                    athlete.getName(),
                    athlete.getTeam(),
                    athlete.getSport(),
                    athlete.getScore());
        }
    }
}
