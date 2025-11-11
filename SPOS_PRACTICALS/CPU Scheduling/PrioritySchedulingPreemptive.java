import java.util.Scanner;

public class PrioritySchedulingPreemptive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] at = new int[n];   // Arrival Time
        int[] bt = new int[n];   // Burst Time (will be reduced)
        int[] tempBt = new int[n]; // To keep original BT for WT/TAT
        int[] pr = new int[n];   // Priority
        int[] ct = new int[n];   // Completion Time
        int[] tat = new int[n];  // Turnaround Time
        int[] wt = new int[n];   // Waiting Time
        int[] flag = new int[n]; // Completion flag

        for (int i = 0; i < n; i++) {
            System.out.print("Enter AT, BT, PR for P" + (i + 1) + ": ");
            at[i] = sc.nextInt();
            bt[i] = sc.nextInt();
            pr[i] = sc.nextInt();
            tempBt[i] = bt[i];
            flag[i] = 0;
        }

        int st = 0, completed = 0;

        while (true) {
            if (completed == n) break;

            int c = n;
            int min = Integer.MAX_VALUE;

            // Find process with highest priority (lowest value = highest priority)
            for (int i = 0; i < n; i++) {
                if (at[i] <= st && flag[i] == 0 && pr[i] < min) {
                    min = pr[i];
                    c = i;
                }
            }

            if (c == n) {
                st++;  // No process available, idle time
            } else {
                bt[c] = bt[c] - 1;
                st++;

                if (bt[c] == 0) {
                    ct[c] = st;
                    tat[c] = ct[c] - at[c];
                    wt[c] = tat[c] - tempBt[c];
                    flag[c] = 1;
                    completed++;
                }
            }
        }

        System.out.println("\nP\tAT\tBT\tPR\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            System.out.println("P" + (i + 1) + "\t" + at[i] + "\t" + tempBt[i] + "\t" + pr[i] +
                               "\t" + ct[i] + "\t" + tat[i] + "\t" + wt[i]);
        }

        sc.close();
    }
}
