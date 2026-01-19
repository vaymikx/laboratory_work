package laba7.Example5;

public class SubClass1 extends SupperClassExam5 {
    private int value;

    public SubClass1(String _str, int _value){
        super(_str);
        this.value = _value;
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "SubClass1{" +
                "value=" + this.value +
                '}'+" "+ super.toString();
    }
}
