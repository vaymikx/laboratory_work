package laba6.Example4;

public class Factorial {
    public static long doubleFactorial(int n) {
        long result=1;
        for (int i=n; i>0; i-=2){
            result *=i;
        }
        return result;
    }
}
