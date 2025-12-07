package laba3;

public class Example8 {
    public static void main(String[] args) {
        char[] array = new char[10];
        char _char = 'B';
        int i = 0;
        while (i < array.length) {
            if (_char !='A' && _char !='E' && _char !='I' && _char !='O' && _char !='U' && _char !='Y') {
                array[i] = _char;
                i++;
            }
            _char ++;

        }
        for (int j=0; j<array.length;j++){
            System.out.print(array[j] + " ");
        }
    }
}
