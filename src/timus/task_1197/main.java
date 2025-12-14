package timus.task_1197;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[][] step = {
                {2, 1},
                {2, -1},
                {-2, 1},
                {-2, -1},
                {1, 2},
                {1, -2},
                {-1, 2},
                {-1, -2}
        };

        int test = in.nextInt();
        in.nextLine();

        for (int i = 0; i < test; i++) {
            String position = in.nextLine().trim();
            int x = position.charAt(0) - 'a';
            int y = position.charAt(1) - '1';
            int count = 0;
            for (int j=0; j<step.length;j++) {
                int newX = x + step[j][0];
                int newY = y + step[j][1];
                if (newX >= 0 && newX < 8 && newY >= 0 && newY < 8) {
                    count++;
                }
            }
           System.out.println(count);
        }

        in.close();
    }
}
