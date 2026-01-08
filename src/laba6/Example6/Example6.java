package laba6.Example6;

import java.util.Arrays;
import java.util.Random;

public class Example6 {
    public static void main(String[] args) {
        Random random = new Random();
        int arraySize = random.nextInt(1, 25);
        int[] oldArray = new int[arraySize];
        for (int i = 0; i < oldArray.length; i++) {
            oldArray[i] = random.nextInt(101);
        }
        System.out.println("Старый массив: " +Arrays.toString(oldArray));
        int size = random.nextInt(25);
        System.out.println("Количество элементов для копирования: "+size);
        System.out.println("Копия массива: "+Arrays.toString(CopyArray.getCopyArray(size,oldArray)));
    }

}
