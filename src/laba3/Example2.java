package laba3;

import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите название недели: ");
        String inputDay = in.nextLine();
        char firstChar = Character.toUpperCase(inputDay.charAt(0));
        String day = firstChar + inputDay.substring(1);
        switch (day){
            case "Понедельник":
                System.out.print(1);
                break;
            case "Вторник":
                System.out.print(2);
                break;
            case "Среда":
                System.out.print(3);
                break;
            case "Четверг":
                System.out.print(4);
                break;
            case "Пятница":
                System.out.print(5);
                break;
            case "Суббота":
                System.out.print(6);
                break;
            case "Воскресенье":
                System.out.print(7);
                break;
            default:
                System.out.print("Введено некорректное название");
                break;
        }
        in.close();
    }
}
