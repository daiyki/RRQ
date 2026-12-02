
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {

    // Global variables
    int process;
    int[][] table;
    int qSlash;

    int[] remainingBT;
    int[] completionTime;
    int[] turnaroundTime;
    int[] waitingTime;

    // GANTT CHART VARIABLES
    int[] ganttProcess;
    int[] ganttStart;
    int[] ganttEnd;
    int ganttCount = 0;

    // USER INPUT
    public void UserInput() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Number of Process: ");
        process = scanner.nextInt();

        table = new int[process][2];

        System.out.println("Enter AT and BT:");

        for (int a = 0; a < process; a++) {

            System.out.println("P" + (a + 1) + ":");

            for (int b = 0; b < 2; b++) {
                table[a][b] = scanner.nextInt();
            }
        }

        System.out.print("Enter Quantum Slash: ");
        qSlash = scanner.nextInt();

        // Initialize arrays
        remainingBT = new int[process];
        completionTime = new int[process];
        turnaroundTime = new int[process];
        waitingTime = new int[process];

        // Maximum possible execution segments is bounded
        // by total burst time when quantum is positive.
        int totalBT = 0;

        for (int i = 0; i < process; i++) {
            remainingBT[i] = table[i][1];
            totalBT += table[i][1];
        }

        int maxSegments = totalBT / qSlash + process + 1;

        ganttProcess = new int[maxSegments];
        ganttStart = new int[maxSegments];
        ganttEnd = new int[maxSegments];

        // DISPLAY INITIAL TABLE
        System.out.println("\nINITIAL PROCESS TABLE");
        System.out.println("Process\tAT\tBT");

        for (int i = 0; i < process; i++) {

            System.out.println(
                "P" + (i + 1) + "\t" +
                table[i][0] + "\t" +
                table[i][1]
            );
        }

        // COMPUTATION AND RESULTS
        Computation();

        DisplayGanttChart();

        DisplayResults();

        scanner.close();
    }

    // ROUND ROBIN COMPUTATION
    public void Computation() {

        Queue<Integer> queue = new LinkedList<>();

        boolean[] added = new boolean[process];

        int currentTime = 0;
        int completed = 0;

        while (completed < process) {

            // STEP 1: Add arrived processes
            for (int i = 0; i < process; i++) {

                if (table[i][0] <= currentTime && !added[i]) {

                    queue.add(i);
                    added[i] = true;
                }
            }

            // STEP 2: If queue is empty, advance time
            if (queue.isEmpty()) {

                currentTime++;
                continue;
            }

            // STEP 3: Get first process
            int current = queue.poll();

            // STEP 4: Record starting time
            int startTime = currentTime;

            // STEP 5: Determine execution time
            int execution = Math.min(
                qSlash,
                remainingBT[current]
            );

            // STEP 6: Execute process
            currentTime += execution;

            // STEP 7: Update remaining BT
            remainingBT[current] -= execution;

            // STEP 8: Record Gantt Chart data
            ganttProcess[ganttCount] = current;
            ganttStart[ganttCount] = startTime;
            ganttEnd[ganttCount] = currentTime;

            ganttCount++;

            // STEP 9: Add newly arrived processes
            for (int i = 0; i < process; i++) {

                if (table[i][0] <= currentTime && !added[i]) {

                    queue.add(i);
                    added[i] = true;
                }
            }

            // STEP 10: Check if process is finished
            if (remainingBT[current] == 0) {

                completionTime[current] = currentTime;
                completed++;

            } else {

                // Return unfinished process to queue
                queue.add(current);
            }
        }

        // STEP 11: Calculate TAT and WT
        for (int i = 0; i < process; i++) {

            turnaroundTime[i] =
                completionTime[i] - table[i][0];

            waitingTime[i] =
                turnaroundTime[i] - table[i][1];
        }
    }

    // DISPLAY GANTT CHART
    public void DisplayGanttChart() {

        System.out.println("\nGANTT CHART");

        // Print process labels
        for (int i = 0; i < ganttCount; i++) {

            System.out.print("--------");
        }

        System.out.println("-");

        for (int i = 0; i < ganttCount; i++) {

            System.out.printf("|  P%-4d", ganttProcess[i] + 1);
        }

        System.out.println("|");

        for (int i = 0; i < ganttCount; i++) {

            System.out.print("--------");
        }

        System.out.println("-");

        // Print time labels
        System.out.print(ganttStart[0]);

        for (int i = 0; i < ganttCount; i++) {

            System.out.printf("%8d", ganttEnd[i]);
        }

        System.out.println();
    }

    // DISPLAY FINAL RESULTS
    public void DisplayResults() {

        double totalWT = 0;
        double totalTAT = 0;

        System.out.println("\nFINAL PROCESS TABLE");

        System.out.println(
            "Process\tAT\tBT\tCT\tTAT\tWT"
        );

        for (int i = 0; i < process; i++) {

            System.out.println(
                "P" + (i + 1) + "\t" +
                table[i][0] + "\t" +
                table[i][1] + "\t" +
                completionTime[i] + "\t" +
                turnaroundTime[i] + "\t" +
                waitingTime[i]
            );

            totalWT += waitingTime[i];
            totalTAT += turnaroundTime[i];
        }

        System.out.println("\nAverage Waiting Time: "
            + totalWT / process);

        System.out.println("Average Turnaround Time: "
            + totalTAT / process);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Main UserInput = new Main();

        UserInput.UserInput();
    }
}
