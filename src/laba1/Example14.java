package laba1;

import java.util.Scanner;

public class Example14 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите число: ");
        int pol = in.nextInt();
        int minus = pol -1;
        int plus = pol+1;
        int cvadrat = (int) Math.pow(pol+minus+plus,2);

        System.out.println(minus);
        System.out.println(pol);
        System.out.println(plus);
        System.out.println(cvadrat);

        in.close();
    }
}
