package timus.task_1068;

import java.io.PrintWriter;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        int value = in.nextInt();
        long res;
        if (value >= 1) {
            res = (long)(1 + value) * value / 2;
        } else {
            res = (long)(value + 1) * (2 - value) / 2;
        }
        System.out.println(res);
        out.flush();
    }
}
