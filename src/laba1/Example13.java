package laba1;

import java.util.Scanner;

public class Example13 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите целое число: ");
        int a = in.nextInt();

        System.out.print("Введите второе целое число: ");
        int b = in.nextInt();

        int sum = a+b;

        System.out.println(sum);

        in.close();
    }
}
