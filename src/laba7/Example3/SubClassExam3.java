package laba7.Example3;

public class SubClassExam3 extends SupperClassExam3{
    public char ch1;
    public SubClassExam3(int _value, char _ch){
        super(_value);
        this.ch1 = _ch;
    }
    public void getMethod(int _value, char _ch){
        super.getMethod(_value);
        this.ch1 = _ch;
    }

    @Override
    public String toString() {
        super.toString();
        return "SubClassExam3{" +
                "ch1=" + ch1 +
                '}'+"\n"+ super.toString();

    }
}
