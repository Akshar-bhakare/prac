import java.util.*;

public class OPTIMAL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pageHit = 0, pageFault = 0;

        System.out.println("Enter number of pages:");
        int m = sc.nextInt();
        System.out.println("Enter all pages:");
        int[] refString = new int[m];
        for (int i = 0; i < m; i++) {
            refString[i] = sc.nextInt();
        }

        System.out.println("Enter number of frames:");
        int n = sc.nextInt();

        int[] buffer = new int[n];             
        int[][] memoryLayout = new int[m][n];  
        Arrays.fill(buffer, -1);

        for (int i = 0; i < m; i++) {
            int currentPage = refString[i];
            boolean hit = false;
            for (int j = 0; j < n; j++) {
                if (buffer[j] == currentPage) {
                    hit = true;
                    pageHit++;
                    break;
                }
            }

            if (!hit) {
                pageFault++;

                boolean placed = false;
                for (int j = 0; j < n; j++) {
                    if (buffer[j] == -1) {
                        buffer[j] = currentPage;
                        placed = true;
                        break;
                    }
                }

                if (!placed) {
                    int[] nextUse = new int[n];
                    Arrays.fill(nextUse, Integer.MAX_VALUE);

                    for (int j = 0; j < n; j++) {
                        for (int k = i + 1; k < m; k++) {
                            if (buffer[j] == refString[k]) {
                                nextUse[j] = k;
                                break;
                            }
                        }
                    }

                    int replaceIndex = 0;
                    int farthest = -1;
                    for (int j = 0; j < n; j++) {
                        if (nextUse[j] > farthest) {
                            farthest = nextUse[j];
                            replaceIndex = j;
                        }
                    }

                    buffer[replaceIndex] = currentPage;
                }
            }
            for (int j = 0; j < n; j++) {
                memoryLayout[i][j] = buffer[j];
            }
        }
        System.out.println("\nMemory Layout :");
        for (int j = 0; j < n; j++) {
            System.out.print("Frame " + (j+1) + ": ");
            for (int i = 0; i < m; i++) {
                if (memoryLayout[i][j] != -1)
                    System.out.print(memoryLayout[i][j] + " ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }

        // Print results
        System.out.println("\nTotal Page Faults = " + pageFault);
        System.out.println("Total Page Hits   = " + pageHit);

        sc.close();
    }
}
