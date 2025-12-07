package laba3;

import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите количество чисел в последовательности: ");
        int size = in.nextInt(); //количество последований (размер массива)
        //создание массива, который будет числа
        int[] array = new int[size+2];
        array[0] = 1;
        array[1] = 1;
        System.out.print(array[0] + " " + array[1] + " ");
        //Первые два числа в этой последовательности равны 1
        for (int i=2; i<array.length;i++){
            array[i]=array[i-1]+array[i-2]; //каждое следующее число равно сумме двух предыдущих
            System.out.print(array[i] + " ");
        }
        in.close();
    }
}
