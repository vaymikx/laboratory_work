package timus.task_2056;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int count_exams = in.nextInt();
        int sum = 0;
        boolean none = false;
        boolean named = true;

        for (int i = 0; i < count_exams; i++) {
            int estimation = in.nextInt();
            sum += estimation;
            if (estimation == 3) {
                none = true;
            }
            if (estimation != 5) {
                named = false;
            }
        }
        if (none) {
            System.out.println("None");
        } else if (named) {
            System.out.println("Named");
        } else {
            double average = (double) sum / count_exams;
            if (average >= 4.5) {
                System.out.println("High");
            } else {
                System.out.println("Common");
            }
        }
        in.close();
    }
}
