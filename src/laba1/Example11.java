package laba1;

import java.time.LocalDate;
import java.util.Scanner;

public class Example11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите имя:");
        String name = in.nextLine();

        System.out.println("Введите год рождения");
        int year = in.nextInt();

        int now_year = LocalDate.now().getYear();
        int age = now_year - year;

        System.out.println(name + " - "+ age + " лет");
        in.close();
    }
}
