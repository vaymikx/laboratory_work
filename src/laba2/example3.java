package laba2;

import java.util.Scanner;

public class example3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner (System.in);
		int a;
		System.out.print("Введите число: ");
		a= in.nextInt();
		if (a % 4 == 0 & a > 10) {
            System.out.println("Число " + a + " удовлетворяет критериям");
        } else {
            System.out.println("Число " + a + " не подходит");
        }
		
		in.close();
	}

}
