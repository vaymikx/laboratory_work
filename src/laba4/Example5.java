package laba4;

import java.util.Random;

public class Example5 {
    public static void main(String[] args) {
        int column = 5, line = 8;
        int [][] old_array = new int[column][line];
        int [][] new_array = new int[line][column];

        Random random = new Random();
        System.out.println("Старый массив");
        for (int i=0; i<column; i++){
            for (int j=0; j<line; j++){
                old_array [i][j] = random.nextInt(50);
            }
        }

        for (int i=0; i<old_array.length; i++){
            for (int j=0; j<old_array[i].length; j++){
                System.out.print(old_array[i][j] + " ");
            }
            System.out.print("\n");
        }

        System.out.println("Новый массив");
        for (int i=0; i<column; i++){
            for (int j=0; j<line; j++){
                new_array [j][i] = old_array[i][j];
            }
        }
        for (int i=0; i<new_array.length; i++){
            for (int j=0; j<new_array[i].length; j++){
                System.out.print(new_array[i][j] + " ");
            }
            System.out.print("\n");
        }
    }
}
