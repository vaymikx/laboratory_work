package laba1;

import java.util.Scanner;

public class Example15 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double ras, valou1, valou2;

        System.out.print("Введите первое число: ");
        valou1 = in.nextInt();
        System.out.print("Введите второе число: ");
        valou2 = in.nextInt();

        int sum = (int) Math.round(valou1+valou2);
        ras =  valou1/valou2;

        System.out.println(sum);
        System.out.println(ras);

        in.close();
    }
}
