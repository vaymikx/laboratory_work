package laba6.Example8;

public class SymbleArray {
    public static char[] getSymbleArray(int[] array){
        char[] newArray = new char[array.length];
        for (int i = 0; i < array.length; i++) {
            newArray[i] = (char) array[i];
        }
        return newArray;
    }
}
