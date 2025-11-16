package laba1;

import java.time.LocalDate;
import java.util.Scanner;

public class Example10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите год рождения:");
        int year = in.nextInt();
        int now_year = LocalDate.now().getYear();

        int age = now_year - year;

        System.out.println("Вам: " + age + " лет");

        in.close();
    }
}
