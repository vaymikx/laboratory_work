package laba2;

import java.util.Scanner;

public class example4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner (System.in);
		int a;
		System.out.print("Введите число: ");
		a= in.nextInt();
		if (a >= 5 & a <= 10) {
            System.out.println("Число " + a + " попадает в диапазон от 5 до 10 включительно");
        } else {
            System.out.println("Число " + a + " не попадает в диапазон от 5 до 10 включительно");
        }
		
		in.close();
	}

}
