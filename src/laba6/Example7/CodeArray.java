package laba6.Example7;

public class CodeArray {
    public static int[] getCodeArray(char[] array){
        int[] newArray = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[i];
        }
        return newArray;
    }
}
