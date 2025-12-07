package laba3;

import java.util.Scanner;

public class Example4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите первое число: ");
        int value1 = in.nextInt();
        System.out.print("Введите второе число: ");
        int value2 = in.nextInt();
        int[] array = new int[2];
        array[0] = Math.min(value1,value2);
        array[1] = Math.max(value1,value2);

        for (int i=0; i< array.length; i++){
            System.out.print(array[i] + " ");
        }
        in.close();
    }
}
