package timus.task_1409;

import java.io.PrintWriter;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner in  = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int hitGarry, hitLarry;

        hitLarry = in.nextInt();
        hitGarry = in.nextInt();

        int countJar = hitLarry + hitGarry;

        int missedGary = countJar - hitLarry -1;
        int missedLary = countJar - hitGarry -1;

        out.print(missedGary + " " + missedLary);
        out.flush();
    }
}
