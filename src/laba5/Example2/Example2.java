package laba5.Example2;

import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        Implementer task2 = new Implementer();
        Scanner in = new Scanner(System.in);
        System.out.print("Введите первый символ: ");
        char ch1 = in.next().charAt(0);
        System.out.print("Введите второй символ: ");
        char ch2 = in.next().charAt(0);
        task2.setOutput(ch1, ch2);
        in.close();
    }
}
