package laba7.Example5;

public class SubClass2 extends SupperClassExam5{
    private char ch;

    public SubClass2(String _str, char _ch){
        super(_str);
        this.ch = _ch;
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "SubClass2{" +
                "ch=" + this.ch +
                '}' + " "+super.toString();
    }
}
