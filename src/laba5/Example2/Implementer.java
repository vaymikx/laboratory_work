package laba5.Example2;

public class Implementer {
    private char ch1;
    private char ch2;
    private char symbol;

    public void setOutput (char _ch1, char _ch2){
        this.ch1 = _ch1;
        this.ch2 = _ch2;
        this.symbol=ch1;
        int step = (int) Math.signum(ch2 - ch1);

        while (symbol <= ch2){
            System.out.print(symbol + " ");
            symbol +=step;
        }
    }
}
