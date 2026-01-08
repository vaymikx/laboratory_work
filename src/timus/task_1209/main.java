package timus.task_1209;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int count = in.nextInt();

        for (int i=0; i<count; i++){
            long index = in.nextLong()-1;

            long result = (long) Math.sqrt(8*index+1);
            if (result*result == (8*index+1)){
                System.out.println("1 ");
            } else {
                System.out.println("0 ");
            }
        }
    }
}
