package laba6.Example9;

public class ModifiedArray {
    public static int[] getModifiedArray(int[] array){
        int[] newArray = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[array.length-1-i];
        }
        return newArray;
    }
}
