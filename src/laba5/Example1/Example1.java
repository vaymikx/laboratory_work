package laba5.Example1;

import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Symbol task1 = new Symbol();
        System.out.print("Введите символ: ");
        task1.setCh(in.next().charAt(0));
        task1.ShowMessege();
        in.close();
    }
}
