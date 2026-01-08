package laba6.Example5;

public class Sumsquares {
    public static long sumQuares (int n){
        long result=0;
        for (int i = 1; i <=n ; i++) {
            result += (long) i*i;
        }
        return result;
    }
}
