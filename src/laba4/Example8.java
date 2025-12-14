package laba4;

import java.util.Scanner;

public class Example8 {

    public static String cipher(String _text, int _key){
        StringBuilder result = new StringBuilder();
        for (int i=0; i<_text.length(); i++) {
            char ch = _text.charAt(i);
            if (Character.isLetter(ch)){
                char encryption = (char) (ch + _key);
                result.append(encryption);

            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите текст для шифрования: ");
        String text = in.nextLine();

        System.out.print("Введите ключ: ");
        int key = in.nextInt();
        in.nextLine();

        String result_encryption = cipher(text,key);

        System.out.println("Текст после преобразования: "+result_encryption);

        char answer;
        while (true) {
            System.out.print("Выполнить обратное преобразование? (y/n): ");
            answer = in.next().charAt(0);
            if (answer == 'y' || answer == 'n'){
                if (answer == 'y') {
                    String result_decryption = cipher(result_encryption,-key);
                    System.out.println("Обратное преобразование: "  + result_decryption);
                } else {
                    System.out.println("До свидания!");
                }
                break;
            } else {
                System.out.println("Введите корректный ответ!");
            }
        }
        in.close();
    }
}
