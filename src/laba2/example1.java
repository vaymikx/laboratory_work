package laba2;

import java.util.Scanner;

public class example1 {

	public static void main(String[] args) {
		Scanner in = new Scanner (System.in);
		int a;
		
		System.out.print("Введите число: ");
		a= in.nextInt();
		
		if (a % 3 == 0) {
            System.out.println("Число " + a + " делится на 3 без остатка.");
        } else {
            System.out.println("Число " + a + " не делится на 3 без остатка.");
        }
		
		in.close();
	}

}
