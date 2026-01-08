package laba6.Example5;

import java.util.Random;

public class Example5 {
    public static void main(String[] args) {
        Random random = new Random();
        int n = random.nextInt(11);
        System.out.println("Число: "+n);
        System.out.println(Sumsquares.sumQuares(n));
    }
}
