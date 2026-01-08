package laba6.Example2;

import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Increment obj = new Increment();
        obj.increment();
        while (true){
            System.out.println("Продолжить? \n y-да/n-нет (введите консоль букву)");
            char ch = in.next().charAt(0);
            if (ch == 'y'){
                obj.increment();
            }
            if (ch == 'n'){
                break;
            }
        }
    }
}
