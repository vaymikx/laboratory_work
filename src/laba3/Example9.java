package laba3;

import java.util.Random;

public class Example9 {
    public static void main(String[] args) {

        int[] array = new int[10];
        Random random = new Random();
        int verge = 5;
        int value = random.nextInt(verge);
        for (int i=0; i< array.length; i++){
            array[i] = value;
            System.out.print(array[i] + " ");
            value = random.nextInt(verge);
        }

        int minValue = array[0];
        for (int i=0; i< array.length; i++){
            if (minValue > array[i]){
                minValue = array[i];
            }
        }
        System.out.print("\nМин знач: " + minValue + " Индекс: ");
        for (int i=0; i< array.length; i++){
            if (minValue == array[i]){
                System.out.print(i + ", ");
            }
        }

    }
}
