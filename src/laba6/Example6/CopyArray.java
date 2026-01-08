package laba6.Example6;

import java.util.Arrays;

public class CopyArray {
    public static int[] getCopyArray(int size, int[] array){
        if (size> array.length){
            int[] newArray = new int[array.length];
            for (int i = 0; i < newArray.length; i++) {
                newArray = Arrays.copyOf(array, array.length);
            }
            return newArray;
        } else {
            int[] newArray = new int[size];
            for (int i = 0; i < newArray.length; i++) {
                newArray = Arrays.copyOf(array, size);
            }
            return newArray;
        }
    }
}
