package laba7.Example4;

public class SubSubClassExam4 extends SubClassExam4{
    public int value;
    public SubSubClassExam4(char _ch, String _str, int _value){
        super(_ch, _str);
        this.value = _value;
    }
    public SubSubClassExam4(SubSubClassExam4 other){
        super(other);
        this.value = other.value;
    }

    @Override
    public String toString() {
        return "SubSubClassExam4{" +
                "value=" + value +
                '}'+ "\n"+ super.toString();
    }
}
