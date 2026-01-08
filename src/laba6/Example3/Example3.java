package laba6.Example3;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Example3 {
    public static void main(String[] args) {
        Indicator indicator = new Indicator();
        Random random = new Random();
        int size = ThreadLocalRandom.current().nextInt(2,11);
        int[] array = new int[size];
        for (int i = 0 ; i< array.length;i++){
            array[i] = random.nextInt(100);
        }
        System.out.println("Массив: " + java.util.Arrays.toString(array));
        System.out.println("Максимальное значение: " + indicator.ArrayMax(array));
        System.out.println("Минимальное значение: " + indicator.ArrayMin(array));
        System.out.println("Среднее значение: " + indicator.ArrayAverage(array));
        System.out.println();
        System.out.println("Аргументы: 56,44,2,7,4,99");
        System.out.println("Максимальное значение: " + indicator.Max(56,44,2,7,4,99));
        System.out.println("Минимальное значение: " + indicator.Min(56,44,2,7,4,99));
        System.out.println("Среднее значение: " + indicator.Average(56,44,2,7,4,99));
    }
}
