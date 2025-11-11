import java.util.*;

public class banker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no of processes");
        int n = sc.nextInt();

        System.out.println("Enter no of resources");
        int m = sc.nextInt();

        int[][] max = new int[n][m];
        int[][] allocation = new int[n][m];
        int[][] need = new int[n][m];
        int[] available = new int[m];

        System.out.println("Enter max matrix");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                max[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter allocation matrix");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                allocation[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter available resources");
        for (int i = 0; i < m; i++) {
            available[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                need[i][j] = max[i][j] - allocation[i][j];
            }
        }

        int count = 0;
        boolean[] finish = new boolean[n];
        int[] safeseq = new int[n];

        while (count < n) {
            boolean allocated = false;
            for (int i = 0; i < n; i++) {   
                if (!finish[i]) {
                    int j;
                    for (j = 0; j < m; j++) {
                        if (need[i][j] > available[j]) {
                            break;
                        }
                    }
                    if (j == m) {
                        for (int k = 0; k < m; k++) {
                            available[k] += allocation[i][k];
                        }
                        safeseq[count++] = i;
                        finish[i] = true;
                        allocated = true;
                    }
                }
            }
            if (!allocated) { 
                break;
            }
        }

        System.out.println("Need matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(need[i][j] + " ");
            }
            System.out.println();
        }

        if (count == n) {
            System.out.println("System is in a SAFE state.");
            System.out.print("Safe sequence: ");
            for (int i = 0; i < n; i++) {
                System.out.print(safeseq[i] + " ");
            }
        } else {
            System.out.println("System is in an UNSAFE state.");
        }
    }
}

