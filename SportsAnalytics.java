import java.util.Scanner;

public class SportsAnalytics {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AVLTree avlTree = new AVLTree();
        PerformanceAnalytics analytics = new PerformanceAnalytics(avlTree);
        TournamentManager tournament = new TournamentManager(avlTree);
        ShortestPath shortestPath = new ShortestPath(tournament);
        SortingAlgorithms sorting = new SortingAlgorithms(avlTree);
        GreedyDP greedyDP = new GreedyDP(avlTree);

        int choice;

        do {

            System.out.println("\n========== SPORTS ANALYTICS SYSTEM ==========");
            System.out.println("1. Add Athlete");
            System.out.println("2. Search Athlete");
            System.out.println("3. Delete Athlete");
            System.out.println("4. Display Athletes");
            System.out.println("5. Performance Analytics");
            System.out.println("6. Tournament Management");
            System.out.println("7. Match Scheduling");
            System.out.println("8. Athlete Ranking");
            System.out.println("9. Team Optimization");
            System.out.println("10. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                     System.out.print("Athlete ID : ");
                     int id = sc.nextInt();
                     sc.nextLine();
                     System.out.print("Name : ");
                     String name = sc.nextLine();
                     System.out.print("Age : ");
                     int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Gender : ");
                    String gender = sc.nextLine();
                    System.out.print("Sport : ");
                    String sport = sc.nextLine();
                    System.out.print("Team : ");
                    String team = sc.nextLine();
                    System.out.print("Matches Played : ");
                    int matchesPlayed = sc.nextInt();
                    System.out.print("Performance Score : ");
                    int score = sc.nextInt();
                    avlTree.addAthlete(
                        id,
                        name,
                        age,
                        gender,
                        sport,
                        team,
                        matchesPlayed,
                        score
                        );
                    
                    break;

                case 2:

                    System.out.print("Enter Athlete ID : ");
                    Athlete athlete = avlTree.searchAthlete(sc.nextInt());

                    if (athlete == null)
                        System.out.println("Athlete Not Found.");
                    else
                        athlete.display();

                    break;

                case 3:

                    System.out.print("Enter Athlete ID : ");
                    avlTree.deleteAthlete(sc.nextInt());
                    break;

                case 4:

                    avlTree.displayAthletes();
                    break;

                case 5:

                    analytics.showAnalytics();
                    break;

                case 6:

                    tournament.buildTournament();

                    int tChoice;

                    do {

                        System.out.println("\n1.Display Graph");
                        System.out.println("2.BFS");
                        System.out.println("3.DFS");
                        System.out.println("4.Minimum Spanning Tree");
                        System.out.println("5.Back");

                        tChoice = sc.nextInt();

                        switch (tChoice) {

                            case 1:
                                tournament.displayTournament();
                                break;

                            case 2:
                                tournament.performBFS();
                                break;

                            case 3:
                                tournament.performDFS();
                                break;

                            case 4:
                                tournament.performMST();
                                break;
                        }

                    } while (tChoice != 5);

                    break;

                case 7:

                    int spChoice;

                    do {

                        System.out.println("\n1.Dijkstra");
                        System.out.println("2.Bellman Ford");
                        System.out.println("3.Floyd Warshall");
                        System.out.println("4.Topological Sort");
                        System.out.println("5.Back");

                        spChoice = sc.nextInt();

                        switch (spChoice) {

                            case 1:
                                shortestPath.dijkstra();
                                break;

                            case 2:
                                shortestPath.bellmanFord();
                                break;

                            case 3:
                                shortestPath.floydWarshall();
                                break;

                            case 4:
                                shortestPath.topologicalSort();
                                break;
                        }

                    } while (spChoice != 5);

                    break;

                case 8:

                    int sChoice;

                    do {

                        System.out.println("\n1.Merge Sort");
                        System.out.println("2.Quick Sort");
                        System.out.println("3.Heap Sort");
                        System.out.println("4.Radix Sort");
                        System.out.println("5.Back");

                        sChoice = sc.nextInt();

                        switch (sChoice) {

                            case 1:
                                sorting.mergeSort();
                                break;

                            case 2:
                                sorting.quickSort();
                                break;

                            case 3:
                                sorting.heapSort();
                                break;

                            case 4:
                                sorting.radixSort();
                                break;
                        }

                    } while (sChoice != 5);

                    break;

                case 9:

                    int gChoice;

                    do {

                        System.out.println("\n1.Activity Selection");
                        System.out.println("2.Fractional Knapsack");
                        System.out.println("3.0/1 Knapsack");
                        System.out.println("4.Longest Increasing Subsequence");
                        System.out.println("5.Back");

                        gChoice = sc.nextInt();

                        switch (gChoice) {

                            case 1:
                                greedyDP.activitySelection();
                                break;

                            case 2:
                                greedyDP.fractionalKnapsack();
                                break;

                            case 3:
                                greedyDP.zeroOneKnapsack();
                                break;

                            case 4:
                                greedyDP.longestIncreasingSubsequence();
                                break;
                        }

                    } while (gChoice != 5);

                    break;

                case 10:
                    System.out.println("Thank you for using SportsAnalytics.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 10);

        sc.close();
    }
}
