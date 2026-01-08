package laba6.Example4;

import java.util.Random;

public class Example4 {
    public static void main(String[] args) {
        Random random = new Random();
        int n = random.nextInt(11);
        System.out.println("Двойной факториал: "+n+"!!");
        System.out.println(Factorial.doubleFactorial(n));
    }
}
