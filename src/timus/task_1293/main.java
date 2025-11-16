package timus.task_1293;

import java.io.PrintWriter;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner in  = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int N,A,B,res;

        N = in.nextInt();
        A = in.nextInt();
        B = in.nextInt();
        res = (N*(A*B))*2;

        out.println(res);
        out.flush();
    }

}
