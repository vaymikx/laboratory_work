package laba6.Example7;

import java.util.Arrays;

public class Example7 {
    public static void main(String[] args) {
        char[] charArray = {'j','2','4','T','L','0','5'};
        System.out.println("Символьный массив: " + Arrays.toString(charArray));
        System.out.println("Код массива: "+Arrays.toString(CodeArray.getCodeArray(charArray)));
    }
}
