package laba1;

import java.util.Scanner;

public class Example8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите название дня недели: ");
        String week = in.nextLine();

        System.out.println("Введите название месяца: ");
        String month = in.nextLine();

        System.out.println("Введите число (день месяца): ");
        int day = in.nextInt();

        System.out.println("Сегодня: " + week + ", " + day + " " + month);
        in.close();
    }
}
