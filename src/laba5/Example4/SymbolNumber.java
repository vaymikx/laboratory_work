package laba5.Example4;

public class SymbolNumber {
    private char symbol;
    private int number;

    public SymbolNumber(char _ch, int _num){
        this.symbol = _ch;
        this.number = _num;
        System.out.print("Символ: " + symbol+ "  Номер: " + number);
        System.out.println();
    }

    public SymbolNumber (double _value){
        int intValue = (int) _value;
        this.symbol = (char) intValue;

        double doubValue = _value - intValue;
        int fractionNum = (int) (doubValue * 100);
        this.number = fractionNum;
        System.out.print("Символ: " + symbol+ "  Номер: " + number);
    }
}
