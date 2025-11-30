package laba2;

import java.util.Scanner;

public class example2 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner (System.in);
		int a;
		System.out.print("Введите число: ");
		a= in.nextInt();
		if (a % 5 == 2 & a % 7 == 1) {
            System.out.println("Число " + a + " удовлетворяет критериям");
        } else {
            System.out.println("Число " + a + " не подходит");
        }
		
		in.close();
	}

}
