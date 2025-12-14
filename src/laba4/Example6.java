package laba4;

import java.util.Random;

public class Example6 {
    public static void main(String[] args) {
        int [][] old_array = {
                {11,12,13,14,15},
                {21,22,23,24,25},
                {31,32,33,34,35},
                {41,42,43,44,45},
                {51,52,53,54,55}
        };
        System.out.println("Старый массив");
        for (int i = 0; i < old_array.length; i++) {
            for (int j = 0; j < old_array[i].length; j++) {
                System.out.print(old_array[i][j] + " ");
            }
            System.out.println();
        }

        Random random = new Random();
        int delite_column = random.nextInt(old_array[0].length);
        int delite_line = random.nextInt(old_array.length);
        int [][] new_array = new int[old_array.length-1][old_array[0].length-1];
        int new_i=0, new_j=0;
        System.out.println("Удалена строка: "+ (delite_line+1)+ "\nУдален столбец: "+(delite_column+1));
        System.out.println("Новый массив");
        for (int i = 0; i < old_array.length; i++) {
            if (i!=delite_line) {
                for (int j = 0; j < old_array[i].length; j++) {
                    if (j != delite_column) {
                        new_array[new_i][new_j] = old_array[i][j];
                        System.out.print(new_array[new_i][new_j] + " ");
                        if (new_j >= new_array[0].length-1){
                            new_j = 0;
                        } else {
                            new_j++;
                        }
                    }
                }
                System.out.println();
                if (new_i >= new_array.length-1){
                    new_i = 0;
                } else {
                    new_i++;
                }
            }
        }
    }
}
