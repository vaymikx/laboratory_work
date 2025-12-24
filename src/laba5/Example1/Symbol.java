package laba5.Example1;

public class Symbol {
    private char ch;

    public void setCh (char _ch){
        this.ch = _ch;
    }

    public int getCodeSymbol (){
        return ch;
    }

    public void ShowMessege(){
        System.out.println("Символ: "+ch);
        System.out.println("Код символа: "+getCodeSymbol());
    }
}
