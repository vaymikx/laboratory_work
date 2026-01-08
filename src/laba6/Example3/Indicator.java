package laba6.Example3;

public class Indicator {
    public int ArrayMax(int[] array) {
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }
    public int ArrayMin(int[] array) {
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }
    public double ArrayAverage(int[] array) {
        int sum = 0;
        for (int i=0; i<array.length; i++) {
            sum += array[i];
        }
        return (double) sum / array.length;
    }
    public int Max(int... _numbers) {
        return ArrayMax(_numbers);
    }
    public int Min(int... _numbers) {
        return ArrayMin(_numbers);
    }
    public double Average(int... _numbers) {
        return ArrayAverage(_numbers);
    }
}
