package laba4;

public class Example4 {
    public static void main(String[] args) {
        int weight = 0;
        int [][] array  = new int[8][8];

        for (int i=0; i< array.length; i++){
            for (int j = 0;  j<array[i].length ; j++) {
                array [i][j]=7;;
            }
        }
        for (int i=0; i< array.length; i++){
            for (int j = 0;  j<array[i].length-weight ; j++) {
                System.out.print(array [i][j]+ " ");
            }
            weight++;
            System.out.print("\n");
        }
    }
}
