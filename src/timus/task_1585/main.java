package timus.task_1585;

import java.io.PrintWriter;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner in  = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        int emperor = 0;
        int little = 0;
        int macaroni = 0;

        int size = in.nextInt();
        in.nextLine();

        for (int i = 0; i<size; i++){
            String write = in.nextLine();

            switch (write){
                case "Emperor Penguin":
                emperor++;
            break;
                case "Little Penguin":
                little++;
            break;
                case "Macaroni Penguin":
                macaroni++;
                break;
            }
        }
        String result = "";
        if (emperor > little && emperor > macaroni){
            result = "Emperor Penguin";
        }
        if (little > emperor && little > macaroni){
            result = "Little Penguin";
        }
        if (macaroni > emperor && macaroni > little){
            result = "Macaroni Penguin";
        }
        System.out.println(result);
        out.flush();
    }
}
