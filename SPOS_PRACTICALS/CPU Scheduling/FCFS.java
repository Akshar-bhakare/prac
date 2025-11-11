import java.util.*;

class Process {
    int pid, at, bt, ct, tat, wt;

    Process(int pid, int at, int bt) {
        this.pid = pid;
        this.at = at;
        this.bt = bt;
    }
}

public class FCFS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of processes: ");
        int n = sc.nextInt();

        Process[] processes = new Process[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter Arrival Time and Burst Time for Process P" + (i + 1) + ": ");
            int at = sc.nextInt();
            int bt = sc.nextInt();
            processes[i] = new Process(i + 1, at, bt);
        }

        // Sort processes by Arrival Time
        Arrays.sort(processes, Comparator.comparingInt(p -> p.at));

        // Calculate Completion, Turnaround, and Waiting Times
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                processes[i].ct = processes[i].at + processes[i].bt;
            } else {
                if (processes[i].at <= processes[i - 1].ct) {
                    processes[i].ct = processes[i - 1].ct + processes[i].bt;
                } else {
                    processes[i].ct = processes[i].at + processes[i].bt;
                }
            }

            processes[i].tat = processes[i].ct - processes[i].at;  // Turnaround Time
            processes[i].wt = processes[i].tat - processes[i].bt;  // Waiting Time
        }

        // Print Table
        System.out.println("\nPID\tAT\tBT\tCT\tTAT\tWT");
        int totalTAT = 0, totalWT = 0;
        for (Process p : processes) {
            System.out.println("P" + p.pid + "\t" + p.at + "\t" + p.bt + "\t" +
                               p.ct + "\t" + p.tat + "\t" + p.wt);
            totalTAT += p.tat;
            totalWT += p.wt;
        }

        // Calculate averages
        float avgTAT = (float) totalTAT / n;
        float avgWT = (float) totalWT / n;

        System.out.printf("\nAverage TAT = %.2f\n", avgTAT);
        System.out.printf("Average WT  = %.2f\n", avgWT);

        sc.close();
    }
}
