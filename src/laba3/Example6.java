package laba3;

import java.util.Random;
import java.util.Scanner;

public class Example6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int size;
        while (true) {
            try {
                System.out.print("Укажите размер массива: ");
                size = in.nextInt();
                if (size > 0) {
                    break;
                }
                if (size < 0) {
                    System.out.println("Число должно быть положительное!");
                }
                if (size == 0) {
                    System.out.println("Число должно быть больше 0!");
                }
            }
            catch (java.util.InputMismatchException e){
                System.out.println("Число должно быть целое");
                in.nextLine();
            }
        }


        int[] array = new int[size];
        Random random = new Random();
        int value = random.nextInt(500);
        for (int i = 0; i < array.length; i++) {
            while (true) {
                if (value % 5 == 2 ) {
                    break;
                }
                value = random.nextInt(500);
            }
            array[i] = value;
            System.out.print(array[i] + " ");
            value = random.nextInt(500);
        }
        in.close();
    }
}
