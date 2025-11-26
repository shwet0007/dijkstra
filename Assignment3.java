import java.util.*;

class Assignment3 {
    static final int MAXVAL = Integer.MAX_VALUE;
    static final int SIZE = 7;
    static String[] LABELS = {"H", "I", "J", "K", "L", "M", "N"};

    public static void dijkstra(int[][] matrix, int start) {
        int[] distance = new int[SIZE];
        boolean[] seen = new boolean[SIZE];
        String[] route = new String[SIZE];

        Arrays.fill(distance, MAXVAL);
        Arrays.fill(seen, false);

        for (int i = 0; i < SIZE; i++) {
            route[i] = LABELS[start];
        }

        System.out.println("Initial Values");
        System.out.println("Visited: " + Arrays.toString(seen));
        System.out.println("Distances: " + Arrays.toString(distance));
        System.out.println("Path: " + Arrays.toString(route) + "\n");

        distance[start] = 0;

        for (int step = 0; step < SIZE - 1; step++) {
            int curr = minDistance(distance, seen);
            seen[curr] = true;

            System.out.println("Step " + (step + 1) + ":");
            System.out.println("Visited: " + Arrays.toString(seen));
            System.out.println("Distances: " + Arrays.toString(distance));

            for (int nxt = 0; nxt < SIZE; nxt++) {
                if (!seen[nxt] && matrix[curr][nxt] != 0 &&
                    distance[curr] != MAXVAL &&
                    distance[curr] + matrix[curr][nxt] < distance[nxt]) {

                    distance[nxt] = distance[curr] + matrix[curr][nxt];
                    route[nxt] = route[curr] + " -> " + LABELS[nxt];
                }
            }

            System.out.println("Update distance and path for neighboring vertices");
            System.out.println("Distances: " + Arrays.toString(distance));
            System.out.println("Path: " + Arrays.toString(route) + "\n");
        }

        System.out.println("\nVertex\tDistance\tPath");
        for (int i = 0; i < SIZE; i++) {
            if (i != start) {
                System.out.println(
                    LABELS[start] + " -> " + LABELS[i] + "\t" +
                    distance[i] + "\t\t" + route[i]
                );
            }
        }
    }

    public static int minDistance(int[] distance, boolean[] seen) {
        int best = MAXVAL, idx = -1;

        for (int i = 0; i < SIZE; i++) {
            if (!seen[i] && distance[i] <= best) {
                best = distance[i];
                idx = i;
            }
        }

        return idx;
    }

    public static void main(String[] args) {
        int[][] matrix = {
            { 0, 3, 6, 0, 0, 0, 0 },
            { 3, 0, 2, 5, 6, 0, 0 },
            { 6, 2, 0, 0, 4, 8, 0 },
            { 0, 5, 0, 0, 2, 7, 0 },
            { 0, 6, 4, 2, 0, 0, 3 },
            { 0, 0, 8, 7, 0, 0, 1 },
            { 0, 0, 0, 0, 3, 1, 0 }
        };

        dijkstra(matrix, 0);
    }
}
