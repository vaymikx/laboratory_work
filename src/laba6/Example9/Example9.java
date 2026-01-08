package laba6.Example9;

import java.util.Arrays;
import java.util.Random;

public class Example9 {
    public static void main(String[] args) {
        Random random = new Random();
        int[] array = new int[10];
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(101);
        }
        System.out.println("Старый массив: " + Arrays.toString(array));
        System.out.println("Новый массив: " + Arrays.toString(ModifiedArray.getModifiedArray(array)));
    }
}
