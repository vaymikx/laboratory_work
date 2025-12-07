package laba3;

import java.util.Random;
import java.util.Scanner;

public class Example5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Сколько чисел в сумме ");
        int countSum = in.nextInt();
        int[] array = new int[countSum];
        Random random = new Random();
        int value = random.nextInt(200);
        int sum =0;
        for (int i=0; i< array.length; i++){
            while (true) {
                if (value % 5 == 2 && value % 3 == 1){
                    break;
                }
               value = random.nextInt(200);
            }
            array[i] = value;
            System.out.print(array[i] + " ");
            value = random.nextInt(200);
            sum +=array[i];
        }
        System.out.print( "\nСумма: " + sum);
        in.close();
    }
}
