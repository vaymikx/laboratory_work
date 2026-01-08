package laba6.Example1;

public class SymbolText {
    private char symbol;
    private String text;

    public void setPoint(char _symbol){
        this.symbol = _symbol;
        System.out.println("Символ: " +this.symbol);
    }
    public void setPoint(String _text){
        this.text = _text;
        System.out.println("Текст: " +this.text);
    }
    public void setPoint(char[] _symbolArray){
        if (_symbolArray.length == 1) {
            this.symbol = _symbolArray[0];
            System.out.println("Символ: " +this.symbol);
        } else {
            this.text = new String(_symbolArray);
            System.out.println("Текст из символов: " + this.text);
        }
    }
}
