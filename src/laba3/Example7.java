package laba3;

public class Example7 {
    public static void main(String[] args) {
        int size = 10;
        char[] array = new char[size];
        char _char = 'а';
        for (int i = 0; i < array.length; i++) {
            array[i] = _char;
            _char ++;
        }

        System.out.println("Прямой порядок: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        System.out.println("\nОбратный порядок: ");
        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }
    }
}
