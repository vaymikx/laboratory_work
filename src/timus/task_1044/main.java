package timus.task_1044;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        in.close();
        System.out.println(countLuckyTicket(N));
    }
    private static long countLuckyTicket(int N) {
        int half = N / 2;
        int[] sumCount = new int[9 * half + 1];
        countSumCount(half, 0, 0, sumCount);

        int total = 0;
        for (int i = 0; i < sumCount.length; i++) {
            int count = sumCount[i];
            total = total + (count * count);
        }
        return total;
    }
    private static void countSumCount(int length, int pos, int currentSum, int[] sumCount) {
        if (pos == length) {
            sumCount[currentSum]++;
            return;
        }

        for (int digit = 0; digit <= 9; digit++) {
            countSumCount(length, pos + 1, currentSum + digit, sumCount);
        }
    }

}
