package laba2;

import java.util.Scanner;

public class example5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner (System.in);
		int value,count;
		count=0;
		System.out.print("Введите число: ");
		value= in.nextInt();

		while (value >= 1000 ) {
			value = value/1000;
			count++;
		}
		
		System.out.println("Количество тысяч в числе: " + count);
		
		in.close();
	}

}
