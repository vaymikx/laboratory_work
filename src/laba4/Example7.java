package laba4;

public class Example7 {
    public static void main(String[] args) {
        int value=10;
        boolean left = true;
        int [][] array = new int[8][9];
        for (int i = 0; i < array.length; i++) {
            if (left ==true) {
                for (int j = 0; j < array[0].length; j++) {
                    array[i][j] = value;
                    value++;
                }
                left = false;
            } else {
                for (int j = array[0].length-1; j >= 0; j--) {
                    array[i][j] = value;

                    value++;
                }
                left = true;
            }
        }
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}
