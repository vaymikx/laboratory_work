package laba6.Example10;

public class StatisticsArray {
    public static int[] getFindValue(int... value){
        int max = value[0];
        int min = value[0];
        for (int i = 0; i < value.length; i++) {
            if (value[i]>max){
                max = value[i];
            }
            if (value[i]<min){
                min = value[i];
            }
        }
        return new int[]{max,min};
    }
}
