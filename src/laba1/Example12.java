package laba1;

import java.time.LocalDate;
import java.util.Scanner;

public class Example12 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите ваш возрраст: ");
        int age = in.nextInt();
        int now_year = LocalDate.now().getYear();
        int year = now_year-age;
        System.out.println("Вы родились в " + year + " году");
        in.close();
    }
}
