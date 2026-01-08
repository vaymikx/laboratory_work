package laba6.Example8;

import java.util.Arrays;

public class Example8 {
    public static void main(String[] args) {
        int[] intArray = {106, 50, 52, 84, 76, 48, 53};
        System.out.println("Кодовый массив: " + Arrays.toString(intArray));
        System.out.println("Символьный массив: " + Arrays.toString(SymbleArray.getSymbleArray(intArray)));
    }
}
